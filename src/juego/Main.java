package juego;
import view.VentanaPrincipal;
/**
 *
 * 
 */
public class Main {
    
    public static void main(String[] args) {
        // Arrancamos la app en el hilo de Swing como se debe
        javax.swing.SwingUtilities.invokeLater(() -> {
            new VentanaPrincipal().setVisible(true);
        });
    }
}
