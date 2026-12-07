package patrones.composite;

public class ComboConDescuento extends Combo {
    private final double descuento;

    public ComboConDescuento (String nombre, double descuento){
        super(nombre);
        this.descuento = descuento;
    }

    @Override 
    public double getPrecio(){
        return super.getPrecio() * (1-descuento);
    }
}
