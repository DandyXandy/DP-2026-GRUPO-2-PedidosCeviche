package patrones.composite;

/**
 * PATRÓN COMPOSITE - rol: LEAF (hoja).
 * Postre individual, no tiene hijos.
 */
public class Postre implements ItemMenu {
    private final String nombre;
    private final double precio;

    public Postre(String nombre, double precio) {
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
