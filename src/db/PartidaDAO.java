package db;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.RankingEntry;
/**
 *
 * 
 */

public class PartidaDAO {
    
  
    public void guardarPartida(String nombre, int puntaje, int tiempoSegundos) {
        String sql = "INSERT INTO partidas (nombre_jugador, puntaje, tiempo_segundos) VALUES (?, ?, ?)";
        try (Connection con = ConexionDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, nombre);
            ps.setInt(2, puntaje);
            ps.setInt(3, tiempoSegundos);
            ps.executeUpdate();
            
        } catch (Exception e) {
            System.out.println("Error guardando partida: " + e.getMessage());
        }
    }
    
    
    public List<RankingEntry> getTopDiez() {
        List<RankingEntry> lista = new ArrayList<>();
        String sql = "SELECT nombre_jugador, puntaje, tiempo_segundos, fecha " +
                     "FROM partidas ORDER BY puntaje DESC LIMIT 10";
        
        try (Connection con = ConexionDB.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            
            while (rs.next()) {
                lista.add(new RankingEntry(
                    rs.getString("nombre_jugador"),
                    rs.getInt("puntaje"),
                    rs.getInt("tiempo_segundos"),
                    rs.getString("fecha")
                ));
            }
        } catch (Exception e) {
            System.out.println("Error leyendo ranking: " + e.getMessage());
        }
        return lista;
    }
    
  
    public int getPuntajeMaximo() {
        String sql = "SELECT MAX(puntaje) FROM partidas";
        try (Connection con = ConexionDB.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            
            if (rs.next()) return rs.getInt(1);
            
        } catch (Exception e) {
            System.out.println("Error obteniendo max: " + e.getMessage());
        }
        return 0;
    }
}
