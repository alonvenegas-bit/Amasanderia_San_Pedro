package cl.duoc.amasanderia_san_pedro.DAO;

import cl.duoc.amasanderia_san_pedro.database.DatabaseAmasanderia;
import cl.duoc.amasanderia_san_pedro.model.Masas_Congeladas;
import cl.duoc.amasanderia_san_pedro.model.Panes;
import cl.duoc.amasanderia_san_pedro.model.Producto;
import cl.duoc.amasanderia_san_pedro.model.Reposteria;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class implementacionDAO implements AmasanderiaDAO {

    @Override
    public List<Producto> obtenerTodos() throws PersistenciaException {
        List<Producto> listarProductos = new ArrayList<>();
        String sql = "SELECT * FROM producto ORDER BY id";

        try (Connection con = DatabaseAmasanderia.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int tipo = rs.getInt("id_tipo");
                Producto P = null;

                if (tipo == 1) {
                    P = new Panes( rs.getString("nombre"),
                            rs.getDouble("peso"),
                            rs.getDouble("precio"),
                            rs.getInt("stock"),
                            rs.getBoolean("celiacos"),
                            rs.getBoolean("chicharrones"),
                            rs.getBoolean("integral")
                    );
                } else if (tipo == 2) {
                    P = new Reposteria(
                            rs.getString("nombre"),
                            rs.getDouble("peso"),
                            rs.getDouble("precio"),
                            rs.getInt("stock"),
                            rs.getBoolean("celiacos"),
                            rs.getString("endulzante"),
                            rs.getString("ingredientes"),
                            rs.getString("descripcion")
                    );
                } else if (tipo == 3) {
                    P = new Masas_Congeladas(
                            rs.getString("nombre"),
                            rs.getDouble("peso"),
                            rs.getDouble("precio"),
                            rs.getInt("stock"),
                            rs.getBoolean("celiacos"),
                            rs.getString("preparacion"),
                            rs.getDouble("temperatura")
                    );
                }

                if (P != null) {
                    P.setId(rs.getInt("id"));
                    listarProductos.add(P);
                }
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al listar los productos desde la base de datos.", e);
        }
        return listarProductos;
    }

    @Override
    public void insertar(Producto producto) throws PersistenciaException {
        if (producto instanceof Panes pan) {
            String sql = "INSERT INTO producto (id_tipo, nombre, peso, precio, stock, celiacos, chicharrones, integral) VALUES (?,?,?,?,?,?,?,?)";
            try (Connection con = DatabaseAmasanderia.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, 1);
                ps.setString(2, pan.getNombre());
                ps.setDouble(3, pan.getPeso());
                ps.setDouble(4, pan.getPrecio());
                ps.setInt(5, pan.getStock());
                ps.setBoolean(6, pan.isCeliacos());
                ps.setBoolean(7, pan.isChicharrones());
                ps.setBoolean(8, pan.isIntegral());
                ps.executeUpdate();
            } catch (SQLException e) {
                throw new PersistenciaException("Error al insertar el Pan", e);
            }
        } else if (producto instanceof Reposteria rep) {
            String sql = "INSERT INTO producto (id_tipo, nombre, peso, precio, stock, celiacos, endulzante , ingredientes, descripcion ) VALUES (?,?,?,?,?,?,?,?,?)";
            try (Connection con = DatabaseAmasanderia.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, 2);
                ps.setString(2, rep.getNombre());
                ps.setDouble(3, rep.getPeso());
                ps.setDouble(4, rep.getPrecio());
                ps.setInt(5, rep.getStock());
                ps.setBoolean(6, rep.isCeliacos());
                ps.setString(7, rep.getEndulzante());
                ps.setString(8, rep.getIngredientes());
                ps.setString(9, rep.getDescripcion());
                ps.executeUpdate();
            } catch (SQLException e) {
                throw new PersistenciaException("Error al insertar el Producto de Reposteria", e);
            }

        } else if (producto instanceof Masas_Congeladas mac) {
            String sql = "INSERT INTO producto (id_tipo, nombre, peso, precio, stock, celiacos, preparacion, temperatura) VALUES (?,?,?,?,?,?,?,?)";
            try (Connection con = DatabaseAmasanderia.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, 3);
                ps.setString(2, mac.getNombre());
                ps.setDouble(3, mac.getPeso());
                ps.setDouble(4, mac.getPrecio());
                ps.setInt(5, mac.getStock());
                ps.setBoolean(6, mac.isCeliacos());
                ps.setString(7, mac.getPreparacion());
                ps.setDouble(8, mac.getTempGuardado());
                ps.executeUpdate();
            } catch (SQLException e) {
                throw new PersistenciaException("Error al insertar la Masa congelada", e);
            }
        }
    }


    @Override
    public void actualizar(Producto producto) throws PersistenciaException {
        if (producto instanceof Panes pan) {
            String sql = "UPDATE producto SET id_tipo=?, nombre=?, peso=?, precio=?, stock=?, celiacos=?, chicharrones=?, integral=?, endulzante= null, ingredientes = null, descripcion = null, preparacion = null, temperatura = null WHERE id=?";
            try (Connection con = DatabaseAmasanderia.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, 1);
                ps.setString(2, pan.getNombre());
                ps.setDouble(3, pan.getPeso());
                ps.setDouble(4, pan.getPrecio());
                ps.setInt(5, pan.getStock());
                ps.setBoolean(6, pan.isCeliacos());
                ps.setBoolean(7, pan.isChicharrones());
                ps.setBoolean(8, pan.isIntegral());
                ps.setInt(9,pan.getId());
                ps.executeUpdate();
            } catch (SQLException e) {
                throw new PersistenciaException("Error al actualizar el Pan", e);
            }
        } else if (producto instanceof Reposteria rep) {
            String sql = "UPDATE producto SET id_tipo=?, nombre=?, peso=?, precio=?, stock=?, celiacos=?, chicharrones = null, integral = null, endulzante=?, ingredientes=?, descripcion=?, preparacion = null, temperatura = null WHERE id=?";
            try (Connection con = DatabaseAmasanderia.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, 2);
                ps.setString(2, rep.getNombre());
                ps.setDouble(3, rep.getPeso());
                ps.setDouble(4, rep.getPrecio());
                ps.setInt(5, rep.getStock());
                ps.setBoolean(6, rep.isCeliacos());
                ps.setString(7, rep.getEndulzante());
                ps.setString(8, rep.getIngredientes());
                ps.setString(9, rep.getDescripcion());
                ps.setInt(10,rep.getId());
                ps.executeUpdate();
            } catch (SQLException e) {
                throw new PersistenciaException("Error al insertar el Producto de Reposteria", e);
            }

        } else if (producto instanceof Masas_Congeladas maco) {
            String sql = "UPDATE producto SET id_tipo=?, nombre=?, peso=?, precio=?, stock=?, celiacos=?, chicharrones = null, integral = null, endulzante= null, ingredientes = null, descripcion = null, preparacion=?, temperatura=? WHERE id=?";
            try (Connection con = DatabaseAmasanderia.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, 3);
                ps.setString(2, maco.getNombre());
                ps.setDouble(3, maco.getPeso());
                ps.setDouble(4, maco.getPrecio());
                ps.setInt(5, maco.getStock());
                ps.setBoolean(6, maco.isCeliacos());
                ps.setString(7, maco.getPreparacion());
                ps.setDouble(8, maco.getTempGuardado());
                ps.setInt(9,maco.getId());
                ps.executeUpdate();
            } catch (SQLException e) {
                throw new PersistenciaException("Error al insertar la Masa congelada", e);
            }
        }

    }

    @Override
    public void eliminar(int id) throws PersistenciaException {
        String sql = "DELETE FROM producto WHERE id=?";
        try (Connection con = DatabaseAmasanderia.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar el producto", e);
        }

    }

}
