import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Tienda implements Searchable{
    private List<Venta> ventas;

    public Tienda() {
        ventas = new ArrayList<>();
    }

    public void agregar (Venta venta){
        ventas.add(venta);
    }

    public List<Venta> obtenerVentas(){
        return ventas;
    }

    @Override
    public void ordenarPorId() {
        Venta aux;
        for(int i=0; i<ventas.size(); i++){
            for(int j=i+1; j<ventas.size(); j++){
                if(ventas.get(i).getId() > ventas.get(j).getId()){
                    aux = ventas.get(i);
                    ventas.set(i, ventas.get(j));
                    ventas.set(j, aux);
                }
            }
        }
    }

    @Override
    public void ordenarAlfabeto() {
        ventas.sort(Comparator.comparing(Venta::getNombreProducto));
    }

    @Override
    public boolean buscarEditarPorId(int id, Venta venta) {
        int inferior = 0;
        int superior = ventas.size();
        int centro;
        while (inferior<=superior){
            centro = (inferior + superior) / 2;
            if(id == ventas.get(centro).getId()){
                ventas.set(centro, venta);
                return true;
            } else if (id < ventas.get(centro).getId()) {
                superior = centro - 1;
            } else {
                inferior = centro + 1;
            }
        }
        return false;
    }

    @Override
    public boolean buscarEditarPorNombre(String nombre, Venta venta) {
        int inferior = 0;
        int superior = ventas.size();
        int centro;
        while (inferior<=superior){
            centro = (inferior + superior) / 2;
            String nombreCentro = ventas.get(centro).getNombreProducto();
            int comparacion = nombre.compareTo(nombreCentro);
            if(comparacion==0){
                ventas.set(centro, venta);
                return true;
            } else if (comparacion < 0) {
                superior = centro - 1;
            } else {
                inferior = centro + 1;
            }
        }
        return false;
    }
}

