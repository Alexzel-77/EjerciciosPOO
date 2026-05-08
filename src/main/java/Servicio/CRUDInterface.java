package Servicio;

public interface CRUDInterface<T> {
    public void guardar(T objeto);
        public List<T> obtenerTodos();
        public void actualizar(long id, T objeto);
        public void eliminar(long id);
        public T obtenerPorId(long id);
}
