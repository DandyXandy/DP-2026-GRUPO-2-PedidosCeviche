import modelo.Pedido;
import patrones.composite.*;

public class Main {
    public static void main(String[] args) {
        // 1. Creamos ítems individuales (hojas del patrón Composite: Plato, Bebida y
        // Postre)
        Plato ceviche = new Plato("Ceviche Clásico", 28.00);
        Plato chicharron = new Plato("Chicharrón de Pescado", 22.00);
        Plato arrozMariscos = new Plato("Arroz con Mariscos", 32.00);
        Bebida jarraChicha = new Bebida("Jarra de Chicha Morada", 15.00);
        Postre mazamorra = new Postre("Mazamorra Morada", 10.00);
        Plato lecheTigre = new Plato("Leche de Tigre", 18.00);
        Entrada causa = new Entrada("Causa limeña", 14.00);

        // 2. Construimos el Combo Personal con platos
        Combo comboPersonal = new Combo("Combo Personal");
        comboPersonal.agregar(ceviche);
        comboPersonal.agregar(chicharron);
        comboPersonal.agregar(causa);

        // 3. Construimos el Combo Familiar e incluimos el Combo Personal, un plato, una
        // bebida y un postre
        Combo comboFamiliar = new Combo("Combo Familiar");
        comboFamiliar.agregar(comboPersonal); // Combo anidado dentro de otro Combo
        comboFamiliar.agregar(arrozMariscos);
        comboFamiliar.agregar(jarraChicha);
        comboFamiliar.agregar(mazamorra);

        // 4. Creamos el Pedido y agregamos el Combo Familiar (y un plato suelto
        // opcional)
        Pedido pedido = new Pedido();
        pedido.agregar(comboFamiliar);
        pedido.agregar(lecheTigre);

        // ComboConDescuento
        ComboConDescuento promo = new ComboConDescuento("Promo", 0.10);
        promo.agregar(comboPersonal);
        pedido.agregar(promo);

        // 5. Mostramos el contenido del pedido y comprobamos su total
        pedido.mostrar();
        System.out.printf("Total obtenido con pedido.total(): S/ %.2f%n", pedido.total());
    }
}
