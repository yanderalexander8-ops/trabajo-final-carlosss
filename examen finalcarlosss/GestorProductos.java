import java.util.ArrayList;

public class GestorProductos {

    private ArrayList<Producto> lista = new ArrayList<>();

    public void agregarProducto(Producto p) {
        lista.add(p);
    }

    public void listarProductos() {
        for (Producto p : lista) {
            p.mostrar(); 
        }
    }

    public Producto buscarProducto(int id) {
        for (Producto p : lista) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    public void eliminarProducto(int id) {
        Producto p = buscarProducto(id);
        if (p != null) {
            lista.remove(p);
        }
    }
}
