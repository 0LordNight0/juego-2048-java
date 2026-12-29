package controller;

import db.PartidaDAO;
import model.Partida;
import model.Tablero;
import view.VentanaPrincipal;

/**
 *
 * 
 */

// este controller practicamente controla todo el flow del juego
// conecta la vista con el modelo y tambien con la base de datos
public class JuegoController {
    
    private Partida partida;
    private VentanaPrincipal vista;
    private PartidaDAO dao;
    private CronometroHilo cronometro;
    
    public JuegoController(VentanaPrincipal vista) {
    this.vista = vista;
    this.dao = new PartidaDAO();
}
    
    // inicia una nueva partida
    public void iniciarPartida(String nombre) {
        
        // por si habia otra partida antes
        if (cronometro != null) 
            cronometro.detener();
        
        // saca el puntaje mas alto guardado en la db
        int maxHistorico = dao.getPuntajeMaximo();
        
        // crea la nueva partida
        partida = new Partida(nombre, maxHistorico);
        
        // inicia el cronometro
        cronometro = new CronometroHilo(vista);
        cronometro.start();
        
        // actualiza la interfaz apenas empieza
        vista.actualizarTablero(partida.getTablero().getCeldas());
        vista.actualizarScore(partida.getPuntaje(), partida.getPuntajeMaxHistorico());
    }
    
    // este metodo procesa las flechas del jugador
    public void procesarMovimiento(String direccion) {
        
        // si no hay partida activa no hace nada
        if (partida == null || !partida.isActiva()) 
            return;
        
        Tablero tablero = partida.getTablero();
        
        // hago una copia antes de mover para comparar despues
        int[][] antes = tablero.copiarCeldas();
        
        int puntos = 0;
        
        // dependiendo de la direccion mueve el tablero
        switch (direccion) {
            
            case "LEFT":  
                puntos = tablero.moverIzquierda(); 
                break;
                
            case "RIGHT": 
                puntos = tablero.moverDerecha();   
                break;
                
            case "UP":    
                puntos = tablero.moverArriba();    
                break;
                
            case "DOWN":  
                puntos = tablero.moverAbajo();     
                break;
        }
        
        // si el tablero no cambio entonces el move no era valido
        if (!tablero.tablerosCambiaron(antes)) 
            return;
        
        // suma puntos
        partida.sumarPuntos(puntos);
        
        // agrega una nueva ficha random
        tablero.agregarFichaRandom();
        
        // refresca la vista con los nuevos datos
        vista.actualizarTablero(tablero.getCeldas());
        vista.actualizarScore(partida.getPuntaje(), partida.getPuntajeMaxHistorico());
        
        // revisa si gano o si ya perdio
        if (tablero.hayVictoria()) {
            
            manejarVictoria();
            
        } else if (tablero.estaTrancado()) {
            
            manejarGameOver();
        }
    }
    
    // cuando el jugador llega a 2048
    private void manejarVictoria() {
        
        cronometro.detener();
        
        partida.terminar();
        partida.setGano(true);
        
        guardarEnDB();
        
        vista.mostrarMensaje("Llegaste a 2048 Ganaste", true);
    }
    
    // cuando ya no hay movimientos posibles
    private void manejarGameOver() {
        
        cronometro.detener();
        
        partida.terminar();
        
        guardarEnDB();
        
        vista.mostrarMensaje("Game Over Perdiste", false);
    }
    
    // guarda los datos de la partida en la base
    private void guardarEnDB() {
        
        dao.guardarPartida(
            partida.getNombreJugador(),
            partida.getPuntaje(),
            cronometro.getSegundos()
        );
    }
    
    // pausa o reanuda el cronometro
    public void pausarReanudar() {
        
        if (cronometro == null) 
            return;
        
        if (cronometro.isPausado()) {
            
            cronometro.reanudar();
            
        } else {
            
            cronometro.pausar();
        }
    }
    
    // manda el ranking top 10 a la ventana
    public void mostrarRanking() {
        
        vista.mostrarRanking(dao.getTopDiez());
    }
}