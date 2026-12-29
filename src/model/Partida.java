package model;

/**
 *
 * 
 */

// esta clase guarda toda la info de la partida actual
// tipo score, nombre del player, tablero y si gano o no
public class Partida {
    
    private String nombreJugador;
    private int puntaje;
    private int puntajeMaxHistorico;
    private boolean activa;
    private boolean gano;
    private Tablero tablero;
    
    public Partida(String nombreJugador, int puntajeMaxHistorico) {
        
        this.nombreJugador = nombreJugador;
        this.puntajeMaxHistorico = puntajeMaxHistorico;
        
        // la partida empieza en 0 puntos obvio
        this.puntaje = 0;
        
        // cuando inicia la partida esta activa
        this.activa = true;
        
        // al inicio claramente no ha ganado xd
        this.gano = false;
        
        // crea el tablero nuevo
        this.tablero = new Tablero();
        
        // inicializa las primeras fichas random
        this.tablero.iniciar();
    }
    
    // suma los puntos que gana el jugador
    // normalmente cuando se combinan bloques
    public void sumarPuntos(int puntos) {
        
        puntaje += puntos;
        
        // update del high score si lo supera
        if (puntaje > puntajeMaxHistorico)
            puntajeMaxHistorico = puntaje;
    }
    
    // termina la partida
    public void terminar() { 
        activa = false; 
    }
    
    // cambia si gano o no
    public void setGano(boolean gano) { 
        this.gano = gano; 
    }
    
    // getters normales
    
    public String getNombreJugador() { 
        return nombreJugador; 
    }
    
    public int getPuntaje() { 
        return puntaje; 
    }
    
    public int getPuntajeMaxHistorico() { 
        return puntajeMaxHistorico; 
    }
    
    public boolean isActiva() { 
        return activa; 
    }
    
    public boolean isGano() { 
        return gano; 
    }
    
    public Tablero getTablero() { 
        return tablero; 
    }
}