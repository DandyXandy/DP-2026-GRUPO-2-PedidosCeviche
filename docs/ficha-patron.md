# Ficha del patrón: Composite

## Datos generales
- **Patrón:** Composite (GoF)
- **Categoría:** Estructural
- **Intención:** componer objetos en estructuras de árbol para representar
  jerarquías "parte-todo", y permitir que el cliente trate de la misma forma a
  los objetos individuales y a los grupos de objetos.

## Problema en nuestro proyecto
En la cevichería, un pedido contiene platos, bebidas, postres y combos. Un combo
puede contener otros combos (por ejemplo, el Combo Familiar incluye el Combo
Personal). Si cada tipo se trata distinto, `Pedido` necesita `if` / `instanceof`
para calcular el total y mostrar el detalle, y cada tipo nuevo obliga a modificar
`Pedido`.

## Solución: roles del patrón y sus clases

| Rol | Clase | Responsabilidad |
|---|---|---|
| Component | `ItemMenu` | Interfaz común: `getNombre()`, `getPrecio()`, `mostrar(String sangria)` |
| Leaf | `Plato`, `Bebida`, `Postre`, `Entrada` | Elemento simple, sin hijos. Devuelve su propio precio |
| Composite | `Combo`, `ComboConDescuento` | Guarda una lista de `ItemMenu` (hojas u otros combos). Su precio es la suma de los precios de sus hijos |
| Client | `Pedido`, `Main` | Trabaja solo con `ItemMenu`; no sabe si es hoja o combo |

## Cómo funciona la recursión
`Combo.getPrecio()` recorre sus hijos y llama `getPrecio()` en cada uno. Si un
hijo es otro `Combo`, ese a su vez suma los suyos. La recursión termina cuando
llega a las hojas, que devuelven su precio directamente.

```
Pedido.total()                                   → total = 121 + 18 + 57,6 = 196,60
 ├─ Combo Familiar.getPrecio()   = 64 + 32 + 15 + 10 = 121
 │   ├─ Combo Personal.getPrecio() = 28 + 22 + 14     = 64
 │   │   ├─ Ceviche Clásico  28
 │   │   ├─ Chicharrón       22
 │   │   └─ Causa limeña     14
 │   ├─ Arroz con Mariscos 32
 │   ├─ Jarra de Chicha    15
 │   └─ Mazamorra Morada   10
 ├─ Leche de Tigre 18
 └─ Promo (ComboConDescuento 10 %) = 64 × 0,90 = 57,6
     └─ Combo Personal  64
```

## Ventajas
- `Pedido` no cambia cuando se agrega un tipo nuevo de ítem o de combo (principio
  abierto/cerrado, OCP).
- El código cliente es simple: un solo `for` y una sola llamada por ítem.
- Permite anidar combos a cualquier profundidad.

## Costos / desventajas
- Todos los elementos comparten la misma interfaz, aunque algunas operaciones
  (`agregar`, `quitar`) solo tienen sentido en `Combo`. En nuestro diseño
  `agregar` y `quitar` están solo en `Combo` (versión "segura"), por eso el
  cliente no puede llamarlas sobre una hoja, pero tiene que conocer el `Combo`
  cuando arma el árbol.
- Puede hacer el diseño demasiado general: cualquier cosa se puede meter en
  cualquier combo, y si hace falta restringirlo (p. ej. "un combo no puede
  contener postres") hay que validarlo aparte.
- `Bebida`, `Postre` y `Plato` hoy son casi idénticas; se mantienen separadas
  para poder darles comportamiento propio más adelante.

## Cuándo usarlo y cuándo no
- **Usarlo:** hay una estructura de árbol y se quiere tratar igual a hojas y
  ramas (menús, carpetas/archivos, componentes gráficos).
- **No usarlo:** no hay jerarquía parte-todo, o los elementos son tan distintos
  que no comparten una interfaz razonable.

## Relación con SOLID
- **OCP:** nuevos tipos de ítem sin modificar `Pedido`.
- **Liskov (LSP):** una `Bebida` o un `Combo` pueden usarse donde se espera un
  `ItemMenu` sin romper el programa.
- **DIP:** `Pedido` depende de la abstracción `ItemMenu`, no de clases concretas.
