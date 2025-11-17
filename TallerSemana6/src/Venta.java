public class Venta {
    private int id;
    private String nombreProducto;
    private float precio;
    private int dia;
    private int mes;
    private int anio;

    public Venta(int id, String nombreProducto, float precio, int dia, int mes, int anio) {
        this.id = id;
        this.nombreProducto = nombreProducto;
        this.precio = precio;
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
    }

    public Venta() {
        this.id = id;
        this.nombreProducto = nombreProducto;
        this.precio = precio;
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    public float getPrecio() {
        return precio;
    }

    public void setPrecio(float precio) {
        this.precio = precio;
    }

    public int getDia() {
        return dia;
    }

    public void setDia(int dia) {
        this.dia = dia;
    }

    public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    @Override
    public String toString() {
        return "Venta: " +
                "id = " + id +
                ", nombre del producto = " + nombreProducto +
                ", precio = " + precio +
                ", fecha = " + dia +
                "/" + mes +
                "/" + anio;
    }
}
