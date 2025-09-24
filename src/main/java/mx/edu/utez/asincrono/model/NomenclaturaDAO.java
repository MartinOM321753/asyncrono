package mx.edu.utez.asincrono.model;


import mx.edu.utez.asincrono.util.ConexionBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NomenclaturaDAO {

    public List<Nomenclatura> listar() {
        List<Nomenclatura> lista = new ArrayList<>();
        String sql = "SELECT * FROM nomenclatura";
        try (Connection con = ConexionBD.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Nomenclatura n = new Nomenclatura(
                        rs.getInt("id"),
                        rs.getInt("Id_generacion"),
                        rs.getInt("valor"),
                        rs.getString("nomenclatura")
                );
                lista.add(n);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    public void insertar(Nomenclatura n) {
        String sql = "INSERT INTO nomenclatura(Id_generacion, valor, nomenclatura) VALUES(?, ?, ?)";
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, n.getId_generacion());
            ps.setInt(2, n.getValor());
            ps.setString(3, n.getNomenclatura());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Nomenclatura obtenerPorId(int id) {
        Nomenclatura n = null;
        String sql = "SELECT * FROM nomenclatura WHERE id=?";
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                n = new Nomenclatura(
                        rs.getInt("id"),
                        rs.getInt("Id_generacion"),
                        rs.getInt("valor"),
                        rs.getString("nomenclatura")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return n;
    }

    public void actualizar(Nomenclatura n) {
        String sql = "UPDATE nomenclatura SET Id_generacion=?, valor=?, nomenclatura=? WHERE id=?";
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, n.getId_generacion());
            ps.setInt(2, n.getValor());
            ps.setString(3, n.getNomenclatura());
            ps.setInt(4, n.getId()); // 👈 importante
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void eliminar(int id) {
        String sql = "DELETE FROM nomenclatura WHERE id=?";
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
