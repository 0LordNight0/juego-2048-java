package model;

import java.util.Random;

/**
 *
 * 
 */

// esta clase maneja toda la logica del tablero del 2048
// aqui se hacen los moves, fusiones y checks del juego
public class Tablero {
    
    // si algun dia quiero cambiar el size del board
    // solo cambio este numero y ya
    public static final int SIZE = 4;
    
    private int[][] celdas;
    private Random random;
    
    public Tablero() {
        
        celdas = new int[SIZE][SIZE];
        
        // random para generar las fichas nuevas
        random = new Random();
    }
    
    // inicia el tablero con 2 fichas random
    public void iniciar() {
        
        limpiar();
        
        agregarFichaRandom();
        agregarFichaRandom();
    }
    
    // limpia todo el tablero y lo pone en 0
    private void limpiar() {
        
        for (int i = 0; i < SIZE; i++)
            for (int j = 0; j < SIZE; j++)
                celdas[i][j] = 0;
    }
    
    // agrega una ficha random en un espacio vacio
    public void agregarFichaRandom() {
        
        int vacias = 0;
        
        // cuenta cuantos espacios libres hay
        for (int i = 0; i < SIZE; i++)
            for (int j = 0; j < SIZE; j++)
                if (celdas[i][j] == 0) 
                    vacias++;
        
        // si no hay espacios libres no hace nada
        if (vacias == 0) 
            return;
        
        int pos = random.nextInt(vacias);
        int cuenta = 0;
        
        for (int i = 0; i < SIZE; i++) {
            
            for (int j = 0; j < SIZE; j++) {
                
                if (celdas[i][j] == 0) {
                    
                    if (cuenta == pos) {
                        
                        // casi siempre sale 2 y aveces un 4
                        celdas[i][j] = (random.nextInt(10) < 9) ? 2 : 4;
                        
                        return;
                    }
                    
                    cuenta++;
                }
            }
        }
    }
    
    // mueve todo a la izquierda
    // y devuelve los puntos que gano el player
    public int moverIzquierda() {
        
        int puntos = 0;
        
        for (int i = 0; i < SIZE; i++) {
            
            int[] fila = celdas[i];
            
            int[] resultado = comprimirYFusionar(fila);
            
            // el ultimo espacio guarda los puntos
            puntos += (int) resultado[SIZE];
            
            celdas[i] = java.util.Arrays.copyOf(resultado, SIZE);
        }
        
        return puntos;
    }
    
    // para mover derecha basicamente invierto y reutilizo left
    public int moverDerecha() {
        
        invertirFilas();
        
        int puntos = moverIzquierda();
        
        invertirFilas();
        
        return puntos;
    }
    
    // mismo concepto pero vertical
    public int moverArriba() {
        
        transponerTablero();
        
        int puntos = moverIzquierda();
        
        transponerTablero();
        
        return puntos;
    }
    
    public int moverAbajo() {
        
        transponerTablero();
        
        int puntos = moverDerecha();
        
        transponerTablero();
        
        return puntos;
    }
    
    // esta parte es como el cerebro del juego
    // junta numeros iguales y mueve todo
    private int[] comprimirYFusionar(int[] fila) {
        
        // primero quita los 0
        int[] sinCeros = new int[SIZE];
        
        int idx = 0;
        
        for (int val : fila)
            if (val != 0) 
                sinCeros[idx++] = val;
        
        int puntos = 0;
        
        // fusiona numeros iguales
        for (int i = 0; i < SIZE - 1; i++) {
            
            if (sinCeros[i] != 0 && sinCeros[i] == sinCeros[i + 1]) {
                
                sinCeros[i] *= 2;
                
                // suma los puntos al score
                puntos += sinCeros[i];
                
                sinCeros[i + 1] = 0;
                
                // salta el siguiente porque ya se fusiono
                i++;
            }
        }
        
        // vuelve a compactar por si quedaron huecos
        int[] resultado = new int[SIZE + 1];
        
        idx = 0;
        
        for (int val : sinCeros)
            if (val != 0) 
                resultado[idx++] = val;
        
        // guarda puntos en la ultima posicion
        resultado[SIZE] = puntos;
        
        return resultado;
    }
    
    // invierte cada fila
    // esto ayuda para mover a la derecha
    private void invertirFilas() {
        
        for (int i = 0; i < SIZE; i++) {
            
            for (int j = 0; j < SIZE / 2; j++) {
                
                int temp = celdas[i][j];
                
                celdas[i][j] = celdas[i][SIZE - 1 - j];
                
                celdas[i][SIZE - 1 - j] = temp;
            }
        }
    }
    
    // cambia filas por columnas
    // sirve para los movimientos verticales
    private void transponerTablero() {
        
        for (int i = 0; i < SIZE; i++) {
            
            for (int j = i + 1; j < SIZE; j++) {
                
                int temp = celdas[i][j];
                
                celdas[i][j] = celdas[j][i];
                
                celdas[j][i] = temp;
            }
        }
    }
    
    // revisa si alguien llego al 2048
    public boolean hayVictoria() {
        
        for (int i = 0; i < SIZE; i++)
            for (int j = 0; j < SIZE; j++)
                if (celdas[i][j] == 2048) 
                    return true;
        
        return false;
    }
    
    // revisa si ya no hay mas movimientos
    public boolean estaTrancado() {
        
        // si hay espacios vacios aun se puede jugar
        for (int i = 0; i < SIZE; i++)
            for (int j = 0; j < SIZE; j++)
                if (celdas[i][j] == 0) 
                    return false;
        
        // revisa horizontal
        for (int i = 0; i < SIZE; i++)
            for (int j = 0; j < SIZE - 1; j++)
                if (celdas[i][j] == celdas[i][j + 1]) 
                    return false;
        
        // revisa vertical
        for (int i = 0; i < SIZE - 1; i++)
            for (int j = 0; j < SIZE; j++)
                if (celdas[i][j] == celdas[i + 1][j]) 
                    return false;
        
        // si llego aqui ya valio xd
        return true;
    }
    
    // compara si el tablero cambio despues del move
    public boolean tablerosCambiaron(int[][] antes) {
        
        for (int i = 0; i < SIZE; i++)
            for (int j = 0; j < SIZE; j++)
                if (celdas[i][j] != antes[i][j]) 
                    return true;
        
        return false;
    }
    
    // hace una copia del tablero actual
    public int[][] copiarCeldas() {
        
        int[][] copia = new int[SIZE][SIZE];
        
        for (int i = 0; i < SIZE; i++)
            copia[i] = celdas[i].clone();
        
        return copia;
    }
    
    // devuelve las celdas actuales
    public int[][] getCeldas() { 
        return celdas; 
    }
}