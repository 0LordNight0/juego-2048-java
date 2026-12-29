package view;
import controller.JuegoController;
import model.RankingEntry;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
public class VentanaPrincipal extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaPrincipal.class.getName());
    
    // componentes principales que voy a ocupar en toda la ventana
    private JLabel lblScore, lblMaxScore, lblTiempo, lblNombre;
    private JButton btnNueva, btnPausa, btnRanking;
    private JPanel panelTablero;
    
    // matriz de labels para representar el board 4x4
    private JLabel[][] celdas;
    
    private JuegoController controller;

    public VentanaPrincipal() {
        
        initComponents();
        
        // construye toda la interfaz
        construirUI();
        
        // activa controles del teclado
        configurarTeclado();
    }

    // aqui arme toda la interfaz manualmente
    // porque el profe queria que fuera programatico
    private void construirUI() {
        
        VentanaPrincipal ventana = this;
        
        setTitle("2048 - IF0006");
        setSize(520, 650);
        setLocationRelativeTo(null);
        setResizable(false);

        // panel principal
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBackground(new Color(0xFAF8EF));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // ---------------- TOP --------------------
        
        JPanel panelTop = new JPanel(new BorderLayout());
        panelTop.setBackground(new Color(0xFAF8EF));

        JLabel lblTitulo = new JLabel("2048");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 48));
        lblTitulo.setForeground(new Color(0x776E65));

        // panel para score y best
        JPanel panelScores = new JPanel(new GridLayout(2, 1, 5, 5));
        panelScores.setBackground(new Color(0xFAF8EF));

        lblScore = crearLabelScore("SCORE: 0");
        lblMaxScore = crearLabelScore("BEST: 0");

        panelScores.add(lblScore);
        panelScores.add(lblMaxScore);

        panelTop.add(lblTitulo, BorderLayout.WEST);
        panelTop.add(panelScores, BorderLayout.EAST);

        // ---------------- INFO PLAYER ------------------
        
        JPanel panelInfo = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        panelInfo.setBackground(new Color(0xFAF8EF));

        lblNombre = new JLabel("Jugador: -");
        lblNombre.setFont(new Font("Arial", Font.PLAIN, 14));
        lblNombre.setForeground(new Color(0x776E65));

        // cronometro
        lblTiempo = new JLabel("Tiempo:00:00");
        lblTiempo.setFont(new Font("Arial", Font.BOLD, 14));
        lblTiempo.setForeground(new Color(0x776E65));

        panelInfo.add(lblNombre);
        panelInfo.add(Box.createHorizontalStrut(20));
        panelInfo.add(lblTiempo);

        // ---------------- TABLERO ------------------
        
        panelTablero = new JPanel(new GridLayout(4, 4, 8, 8));
        panelTablero.setBackground(new Color(0xBBADA0));
        panelTablero.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        panelTablero.setPreferredSize(new Dimension(460, 460));

        celdas = new JLabel[4][4];

        // crea cada cuadrito del tablero
        for (int i = 0; i < 4; i++) {
            
            for (int j = 0; j < 4; j++) {
                
                celdas[i][j] = new JLabel("", SwingConstants.CENTER);
                
                celdas[i][j].setFont(new Font("Arial", Font.BOLD, 28));
                celdas[i][j].setOpaque(true);
                
                // color vacio
                celdas[i][j].setBackground(new Color(0xCDC1B4));
                
                panelTablero.add(celdas[i][j]);
            }
        }

        // ---------------- BOTONES ------------------
        
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        panelBotones.setBackground(new Color(0xFAF8EF));

        btnNueva   = crearBoton("Nueva Partida");
        btnPausa   = crearBoton("Pausar");
        btnRanking = crearBoton("Ranking");

        // eventos de botones
        btnNueva.addActionListener(e -> pedirNombreYArrancar());

        btnPausa.addActionListener(e -> controller.pausarReanudar());

        btnRanking.addActionListener(e -> controller.mostrarRanking());

        panelBotones.add(btnNueva);
        panelBotones.add(btnPausa);
        panelBotones.add(btnRanking);

        // ---------------- JUNTAR TODO ------------------
        
        JPanel panelCentro = new JPanel(new BorderLayout(5, 10));
        panelCentro.setBackground(new Color(0xFAF8EF));

        panelCentro.add(panelInfo, BorderLayout.NORTH);
        panelCentro.add(panelTablero, BorderLayout.CENTER);

        mainPanel.add(panelTop, BorderLayout.NORTH);
        mainPanel.add(panelCentro, BorderLayout.CENTER);
        mainPanel.add(panelBotones, BorderLayout.SOUTH);

        setContentPane(mainPanel);

        // creo el controller despues de tener lista la vista
        controller = new JuegoController(ventana);
    }

    // pide el nombre antes de iniciar
    private void pedirNombreYArrancar() {
        
        String nombre = JOptionPane.showInputDialog(
            this,
            "¿Cómo te llamás?",
            "Nueva Partida",
            JOptionPane.PLAIN_MESSAGE
        );

        // si cancela o no escribe nada no hace nada
        if (nombre == null || nombre.trim().isEmpty()) 
            return;

        lblNombre.setText("Jugador: " + nombre.trim());

        btnPausa.setText("Pausar");

        controller.iniciarPartida(nombre.trim());
    }

    // key bindings para mover con flechas
    // esto funciona mejor que keylistener
    private void configurarTeclado() {

        JPanel panel = (JPanel) getContentPane();

        InputMap im = panel.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);

        ActionMap am = panel.getActionMap();

        // relaciona cada tecla con un nombre
        im.put(KeyStroke.getKeyStroke("LEFT"),  "moverLeft");
        im.put(KeyStroke.getKeyStroke("RIGHT"), "moverRight");
        im.put(KeyStroke.getKeyStroke("UP"),    "moverUp");
        im.put(KeyStroke.getKeyStroke("DOWN"),  "moverDown");

        // acciones de movimiento
        am.put("moverLeft", new AbstractAction() {
            
            public void actionPerformed(ActionEvent e) {
                controller.procesarMovimiento("LEFT");
            }
        });

        am.put("moverRight", new AbstractAction() {
            
            public void actionPerformed(ActionEvent e) {
                controller.procesarMovimiento("RIGHT");
            }
        });

        am.put("moverUp", new AbstractAction() {
            
            public void actionPerformed(ActionEvent e) {
                controller.procesarMovimiento("UP");
            }
        });

        am.put("moverDown", new AbstractAction() {
            
            public void actionPerformed(ActionEvent e) {
                controller.procesarMovimiento("DOWN");
            }
        });
    }

    // actualiza los numeros y colores del tablero
    public void actualizarTablero(int[][] estado) {

        for (int i = 0; i < 4; i++) {

            for (int j = 0; j < 4; j++) {

                int val = estado[i][j];

                celdas[i][j].setText(val == 0 ? "" : String.valueOf(val));

                celdas[i][j].setBackground(getColorFicha(val));

                celdas[i][j].setForeground(
                    val <= 4 ? new Color(0x776E65) : Color.WHITE
                );

                // si el numero es muy grande baja el size del font
                celdas[i][j].setFont(
                    new Font("Arial", Font.BOLD, val >= 1024 ? 20 : 28)
                );
            }
        }
    }

    // update del score
    public void actualizarScore(int score, int maxScore) {

        lblScore.setText("SCORE: " + score);

        lblMaxScore.setText("BEST: " + maxScore);
    }

    // update del timer
    public void actualizarCronometro(int segundos) {

        int min = segundos / 60;

        int seg = segundos % 60;

        lblTiempo.setText(String.format("⏱ %02d:%02d", min, seg));
    }

    // mensaje de victoria o derrota
    public void mostrarMensaje(String mensaje, boolean gano) {

        String titulo = gano ? "Ganaste" : "Game Over";

        int opcion = JOptionPane.showConfirmDialog(
            this,
            mensaje + "\nQuieres jugar otra vez?",
            titulo,
            JOptionPane.YES_NO_OPTION
        );

        if (opcion == JOptionPane.YES_OPTION)
            pedirNombreYArrancar();
    }

    // muestra el top 10 guardado
    public void mostrarRanking(List<RankingEntry> lista) {

        if (lista.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "No hay partidas guardadas todavía."
            );

            return;
        }

        // columnas de la tabla
        String[] columnas = {
            "#",
            "Jugador",
            "Puntaje",
            "Tiempo",
            "Fecha"
        };

        Object[][] datos = new Object[lista.size()][5];

        // llena la tabla con los datos
        for (int i = 0; i < lista.size(); i++) {

            RankingEntry e = lista.get(i);

            datos[i][0] = i + 1;
            datos[i][1] = e.getNombreJugador();
            datos[i][2] = e.getPuntaje();
            datos[i][3] = e.getTiempoFormateado();
            datos[i][4] = e.getFecha();
        }

        JTable tabla = new JTable(datos, columnas);

        // para que no editen nada
        tabla.setEnabled(false);

        JScrollPane scroll = new JScrollPane(tabla);

        scroll.setPreferredSize(new Dimension(480, 200));

        JOptionPane.showMessageDialog(
            this,
            scroll,
            "Top 10",
            JOptionPane.PLAIN_MESSAGE
        );
    }

    // colores segun el numero de la ficha
    private Color getColorFicha(int val) {

        switch (val) {

            case 0:    
                return new Color(0xCDC1B4);

            case 2:    
                return new Color(0xEEE4DA);

            case 4:    
                return new Color(0xEDE0C8);

            case 8:    
                return new Color(0xF2B179);

            case 16:   
                return new Color(0xF59563);

            case 32:   
                return new Color(0xF67C5F);

            case 64:   
                return new Color(0xF65E3B);

            case 128:  
                return new Color(0xEDCF72);

            case 256:  
                return new Color(0xEDCC61);

            case 512:  
                return new Color(0xEDC850);

            case 1024: 
                return new Color(0xEDC53F);

            case 2048: 
                return new Color(0xEDC22E);

            // por si alguien llega mas alto que 2048
            default:   
                return new Color(0x3C3A32);
        }
    }

    // helper para crear labels de score rapido
    private JLabel crearLabelScore(String texto) {

        JLabel lbl = new JLabel(texto, SwingConstants.CENTER);

        lbl.setFont(new Font("Arial", Font.BOLD, 14));

        lbl.setForeground(Color.WHITE);

        lbl.setBackground(new Color(0xBBADA0));

        lbl.setOpaque(true);

        lbl.setBorder(
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        );

        return lbl;
    }

    // helper para que todos los botones tengan el mismo style
    private JButton crearBoton(String texto) {

        JButton btn = new JButton(texto);

        btn.setFont(new Font("Arial", Font.BOLD, 13));

        btn.setBackground(new Color(0x8F7A66));

        btn.setForeground(Color.WHITE);

        btn.setFocusPainted(false);

        btn.setBorderPainted(false);

        btn.setCursor(
            Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

        return btn;
    }

    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 504, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 439, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new VentanaPrincipal().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
