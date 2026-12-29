package controller;

import view.VentanaPrincipal;
import javax.swing.SwingUtilities;

/**
 *
 * 
 */

// este hilo se encarga del cronometro
// lo hice aparte para que la ventana no se quede pegada
public class CronometroHilo extends Thread {
    
    private VentanaPrincipal vista;
    private int segundos;
    private boolean corriendo;
    private boolean pausado;
    
    public CronometroHilo(VentanaPrincipal vista) {
        this.vista = vista;
        this.segundos = 0;
        this.corriendo = true;
        this.pausado = false;
        
        // para que cuando se cierre el programa tambien se cierre este hilo
        setDaemon(true);
    }
    
    @Override
    public void run() {
        
        // mientras el cronometro siga activo
        while (corriendo) {
            try {
                
                // espera 1 segundo
                Thread.sleep(1000);
                
            } catch (InterruptedException e) {
                
                // si se interrumpe el hilo sale del ciclo
                break;
            }
            
            // solo cuenta si no esta pausado
            if (!pausado) {
                
                segundos++;
                
                final int seg = segundos;
                
                // actualiza el label del cronometro en la ventana
                // use SwingUtilities porque asi evita errores en la interfaz
                SwingUtilities.invokeLater(() -> vista.actualizarCronometro(seg));
            }
        }
    }
    
    // detiene completamente el cronometro
    public void detener() {
        corriendo = false;
        
        // por si estaba dormido en el sleep
        interrupt();
    }
    
    // pausa el tiempo
    public void pausar() { 
        pausado = true; 
    }
    
    // vuelve a correr el tiempo
    public void reanudar() { 
        pausado = false; 
    }
    
    // retorna si esta pausado o no
    public boolean isPausado() { 
        return pausado; 
    }
    
    // devuelve los segundos actuales
    public int getSegundos() { 
        return segundos; 
    }
}