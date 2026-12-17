package cl.duoc.amasanderia_san_pedro.DAO;

import cl.duoc.amasanderia_san_pedro.model.Producto;

import java.util.List;

public interface AmasanderiaDAO {

    List<Producto> obtenerTodos() throws PersistenciaException;

    void insertar (Producto producto) throws PersistenciaException;

    void  actualizar (Producto producto) throws PersistenciaException;

    void  eliminar (int id) throws PersistenciaException;
}
