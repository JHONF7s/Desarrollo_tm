package store;
import java.util.ArrayList;

public class Inventario {
    private ArrayList<Producto> productos;

    public Inventario() {
        productos = new ArrayList<>();
    }

    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    public Producto buscarProducto(String codigo) {
        for (Producto p : productos) {
            if (p.getCodigo().equals(codigo)) {
                return p;
            }
        }
        return null;
    }

    public void actualizarPrecios(double porcentaje){
        for (Producto producto: productos){
            double nuevoPrecio = producto.getPrecio() + (producto.getPrecio() * porcentaje);
            producto.setPrecio(nuevoPrecio);
        }
    }

    public void decirHola(){
        System.out.println("hola");

    }

    public void mostrarProductos() {
        for (Producto p : productos) {
            p.mostrarInfo();
            System.out.println("----------------------");
        }
    }
}
