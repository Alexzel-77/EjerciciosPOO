package Controladores;

import Servicio.CRUDInterface;
import modelos.Producto;

import java.util.ArrayList;

public class ProductoControles implements CRUDInterface {
    private List<Producto> productos = new ArrayList<>()
    @Override
    public void guardar(Object objeto) {
        productos.add(Producto) objeto);

    }

    @Override
    public List<T> obtenerTodos() {
        return productos;
    }

    @Override
    public void actualizar(long id, Object objeto) {
        Producto producto = buscarId(id);

        if(producto != null){
            producto.setNombre(((Producto) objeto).getNombre());
            producto.setDescripcion(((Producto) objeto).getDescripcion());
            producto.setPrecioCompra(((Producto) objeto).getPrecioCompra());
            producto.setPrecioVenta(((Producto) objeto).getPrecioVenta());
            producto.setCantidad(((Producto) objeto).getCantidad());
        }

    }

    @Override
    public void eliminar(long id) {

    }

    @Override
    public Object obtenerPorId(long id) {
        return null;
    }
}
