package model;

/**
 *
 * 
 */

// esta clase guarda cada registro del ranking
// basicamente un player con score, tiempo y fecha
public class RankingEntry {
    
    private String nombreJugador;
    private int puntaje;
    private int tiempoSegundos;
    private String fecha;
    
    public RankingEntry(String nombreJugador, int puntaje, int tiempoSegundos, String fecha) {
        
        this.nombreJugador = nombreJugador;
        this.puntaje = puntaje;
        this.tiempoSegundos = tiempoSegundos;
        this.fecha = fecha;
    }
    
    // getters normales para sacar los datos
    
    public String getNombreJugador() { 
        return nombreJugador; 
    }
    
    public int getPuntaje() { 
        return puntaje; 
    }
    
    public int getTiempoSegundos() { 
        return tiempoSegundos; 
    }
    
    public String getFecha() { 
        return fecha; 
    }
    
    // convierte los segundos a formato bonito tipo 02:35
    public String getTiempoFormateado() {
        
        int min = tiempoSegundos / 60;
        int seg = tiempoSegundos % 60;
        
        // String.format ayuda a poner siempre 2 numeros
        return String.format("%02d:%02d", min, seg);
    }
}