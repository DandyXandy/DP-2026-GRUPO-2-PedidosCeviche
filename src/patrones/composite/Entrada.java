package patrones.composite;

/**
 * PATRÓN COMPOSITE - rol: LEAF (hoja).
 * Elemento simple: entrada individual, no tiene hijos.
 */
public class Entrada implements ItemMenu {
    private final String nombre;
    private final double precio;

    public Entrada(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    @Override public String getNombre() { return nombre; }
    @Override public double getPrecio() { return precio; }

    @Override
    public void mostrar(String sangria) {
        System.out.println(sangria + nombre + " - S/ " + precio);
    }
}
