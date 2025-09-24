package mx.edu.utez.asincrono.model;

import mx.edu.utez.asincrono.util.ConexionBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GeneracionDAO {

    public List<Generacion> listar() {
        List<Generacion> lista = new ArrayList<>();
        String sql = "SELECT * FROM generacion";
        try (Connection con = ConexionBD.getConnection()) {
            if (con == null) {
                System.err.println("La conexión a la base de datos no se pudo establecer (es null). Revisa la configuración de ConexionBD.");
                return lista;
            }
            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery(sql)) {
                while (rs.next()) {
                    Generacion g = new Generacion(
                            rs.getInt("id"),
                            rs.getInt("generacion"),
                            rs.getString("fecha_inicio"),
                            rs.getString("fecha_fin")
                    );
                    lista.add(g);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    public void insertar(Generacion g) {
        String sql = "INSERT INTO generacion(generacion, fecha_inicio, fecha_fin) VALUES(?, ?, ?)";
        try (Connection con = ConexionBD.getConnection()) {
            if (con == null) {
                System.err.println("La conexión a la base de datos no se pudo establecer (es null). Revisa la configuración de ConexionBD.");
                return;
            }
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, g.getGeneracion());
                ps.setString(2, g.getFecha_inicio());
                ps.setString(3, g.getFecha_fin());
                ps.executeUpdate();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Generacion obtenerPorId(int id) {
        Generacion g = null;
        String sql = "SELECT * FROM generacion WHERE id=?";
        try (Connection con = ConexionBD.getConnection()) {
            if (con == null) {
                System.err.println("La conexión a la base de datos no se pudo establecer (es null). Revisa la configuración de ConexionBD.");
                return null;
            }
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, id);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    g = new Generacion(
                            rs.getInt("id"),
                            rs.getInt("generacion"),
                            rs.getString("fecha_inicio"),
                            rs.getString("fecha_fin")
                    );
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return g;
    }

    public void actualizar(Generacion g) {
        String sql = "UPDATE generacion SET generacion=?, fecha_inicio=?, fecha_fin=? WHERE id=?";
        try (Connection con = ConexionBD.getConnection()) {
            if (con == null) {
                System.err.println("La conexión a la base de datos no se pudo establecer (es null). Revisa la configuración de ConexionBD.");
                return;
            }
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, g.getGeneracion());
                ps.setString(2, g.getFecha_inicio());
                ps.setString(3, g.getFecha_fin());
                ps.setInt(4, g.getId());
                ps.executeUpdate();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void eliminar(int id) {
        String sql = "DELETE FROM generacion WHERE id=?";
        try (Connection con = ConexionBD.getConnection()) {
            if (con == null) {
                System.err.println("La conexión a la base de datos no se pudo establecer (es null). Revisa la configuración de ConexionBD.");
                return;
            }
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, id);
                ps.executeUpdate();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}