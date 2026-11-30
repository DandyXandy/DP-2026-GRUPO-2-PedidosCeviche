# Comparación: antes y después de aplicar Composite

Mismo problema: calcular el total de un pedido con platos y combos (que pueden
contener otros combos).

## Antes (sin patrón) — ejemplo ilustrativo
```java
double total(List<Object> items) {
    double suma = 0;
    for (Object item : items) {
        if (item instanceof Plato) {
            suma += ((Plato) item).getPrecio();
        } else if (item instanceof Combo) {
            // hay que repetir la lógica para los hijos del combo,
            // y para los combos dentro de combos...
            for (Object hijo : ((Combo) item).getHijos()) {
                if (hijo instanceof Plato) {
                    suma += ((Plato) hijo).getPrecio();
                } else if (hijo instanceof Combo) {
                    // ¿y si hay otro nivel? ¿y otro tipo nuevo?
                }
            }
        }
    }
    return suma;
}
```
**Problemas:** profundidad fija (cada nivel de anidación exige más `if`),
`instanceof` repetido en cada operación (total, mostrar...), y agregar un tipo
nuevo obliga a modificar este código.

## Después (con Composite) — código real del proyecto
```java
// Pedido.java (Client)
public double total() {
    double suma = 0;
    for (ItemMenu item : items) {
        suma += item.getPrecio();
    }
    return suma;
}

// Combo.java (Composite)
public double getPrecio() {
    double total = 0;
    for (ItemMenu hijo : hijos) {
        total += hijo.getPrecio();
    }
    return total;
}
```

## Resumen

| Aspecto | Sin patrón | Con Composite |
|---|---|---|
| `instanceof` | Sí, en cada operación | No |
| Anidación de combos | Limitada por el código | Cualquier profundidad (recursión) |
| Agregar un tipo nuevo | Modificar `Pedido` | Implementar `ItemMenu`; `Pedido` no cambia |
| Código del cliente | Largo y repetitivo | Un `for` y una llamada |
