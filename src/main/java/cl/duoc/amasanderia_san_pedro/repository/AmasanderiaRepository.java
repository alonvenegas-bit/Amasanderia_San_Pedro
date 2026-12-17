package cl.duoc.amasanderia_san_pedro.repository;

import cl.duoc.amasanderia_san_pedro.DAO.*;
import cl.duoc.amasanderia_san_pedro.model.Producto;

import java.util.List;

public class AmasanderiaRepository {

    private final AmasanderiaDAO dao;

    public AmasanderiaRepository() {this.dao = new implementacionDAO();}

    public List<Producto> listarProductos() throws PersistenciaException {
        return dao.obtenerTodos();
    }

    public void registrarProducto(Producto producto) throws PersistenciaException {
        dao.insertar(producto);
    }

    public void actualizarProducto(Producto producto) throws PersistenciaException {
        dao.actualizar(producto);
    }

    public void eliminarProducto(int id) throws PersistenciaException {
        dao.eliminar(id);
    }
}