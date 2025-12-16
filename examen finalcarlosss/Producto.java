public class Producto {

    protected int id;
    protected String nombre;
    protected double precio;
    protected int stock;

    public Producto(int id, String nombre, double precio, int stock) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    public int getId() {
        return id;
    }

    public void mostrar() {
        System.out.println(id + " - " + nombre + " - $" + precio + " - " + stock);
    }
}