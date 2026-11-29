package modelo;

import patrones.composite.ItemMenu;
import java.util.ArrayList;
import java.util.List;

/**
 * PATRÓN COMPOSITE - rol: CLIENT (cliente).
 * Trabaja únicamente con la interfaz ItemMenu, sin distinguir si es Plato o Combo.
 */
public class Pedido {
    private final List<ItemMenu> items = new ArrayList<>();

    public void agregar(ItemMenu item) {
        items.add(item);
    }

    /**
     * Calcula el total del pedido usando polimorfismo.
     * No usa instanceof porque tanto Plato como Combo implementan getPrecio().
     */
    public double total() {
        double suma = 0;
        for (ItemMenu item : items) {
            suma += item.getPrecio();
        }
        return suma;
    }

    /**
     * Muestra el contenido del pedido delegando la impresión a cada ItemMenu.
     */
    public void mostrar() {
        System.out.println("=== DETALLE DEL PEDIDO ===");
        for (ItemMenu item : items) {
            item.mostrar("  ");
        }
        System.out.printf("Total del pedido: S/ %.2f%n", total());
    }
}
