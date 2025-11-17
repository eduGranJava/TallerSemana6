import java.util.List;

public interface Searchable {
    public void ordenarPorId();
    public void ordenarAlfabeto();
    public boolean buscarEditarPorId(int id, Venta venta);
    public boolean buscarEditarPorNombre(String nombre, Venta venta);
}
