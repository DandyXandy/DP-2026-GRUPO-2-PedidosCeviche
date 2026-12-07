package patrones.composite;

import java.util.ArrayList;
import java.util.List;

/**
 * PATRÓN COMPOSITE - rol: COMPOSITE (compuesto).
 * Contiene ItemMenu (platos u otros combos) y delega en ellos.
 */
public class Combo implements ItemMenu {
    private final String nombre;
    private final List<ItemMenu> hijos = new ArrayList<>();

    public Combo(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Agrega un ítem al combo validando que no sea nulo ni el propio combo,
     * evitando recursión infinita en getPrecio() y mostrar().
     *
     * @throws IllegalArgumentException si item es null o es este mismo combo
     */
    public void agregar(ItemMenu item) {
        if (item == null) {
            throw new IllegalArgumentException("El ítem no puede ser nulo.");
        }
        if (item == this) {
            throw new IllegalArgumentException("Un combo no puede agregarse a sí mismo.");
        }
        hijos.add(item);
    }

    public void quitar(ItemMenu item) {
        hijos.remove(item);
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public double getPrecio() {
        double total = 0;
        for (ItemMenu hijo : hijos) {
            total += hijo.getPrecio();
        }
        return total;
    }

    @Override
    public void mostrar(String sangria) {
        System.out.println(sangria + "+ " + nombre + " - S/ " + getPrecio());
        for (ItemMenu hijo : hijos) {
            hijo.mostrar(sangria + "  ");
        }
    }
}