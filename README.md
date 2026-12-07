# DP-2026-Grupo2-PedidosCeviche

Proyecto final de **Diseño de Patrones** (UTP, 2026-2) — Patrón aplicado: **Composite**.
Sistema de pedidos de una cevichería donde un pedido puede contener platos,
bebidas, postres y combos (y combos dentro de otros combos).

## Integrantes
| Nombre | Código UTP | Usuario GitHub | Rol |
|---|---|---|---|
| Dandy Alexandre Abadie Atoche | U23217843 | @DandyXandy | Coordinación y documentación |
| Axel Samir Ojeda Paredes | U24252010 | @SamirOFL | Pedido, Main y UML |
| Any Yanela Raymundo Ancajima | U24252130 | @AnyRaymundo | ItemMenu y hojas (Plato, Bebida, Postre) |
| Diego Armando Prieto Chavez | U24232045 | @DiegoAPCh | Combo (Composite) |

**Grupo:** 2

## Problema que resuelve
Una cevichería vende platos sueltos y combos. Los combos pueden contener platos
y también otros combos. Sin un diseño adecuado, calcular el total o mostrar el
pedido obliga a revisar el tipo de cada ítem (`instanceof`) y el código se rompe
cada vez que aparece un nuevo tipo de combo.

## Patrón aplicado
- **Nombre:** Composite
- **Tipo:** Estructural
- **Problema que resuelve:** tratar de forma uniforme objetos individuales y
  agrupaciones de objetos (estructura de árbol).
- **Clases que participan:**

| Rol del patrón | Clase |
|---|---|
| Component | `ItemMenu` (interfaz) |
| Leaf | `Plato`, `Bebida`, `Postre`, `Entrada` |
| Composite | `Combo`, `ComboConDescuento` |
| Client | `Pedido` / `Main` |

Más detalle en [`docs/ficha-patron.md`](docs/ficha-patron.md) y en la
comparación [`docs/antes-despues.md`](docs/antes-despues.md).

## Diagrama de clases
![Diagrama de clases](docs/diagrama-clases.png)

## Estructura del repositorio
```
src/
├── Main.java                      # demo: Combo Personal dentro de Combo Familiar
├── modelo/Pedido.java             # Client
└── patrones/composite/
    ├── ItemMenu.java              # Component
    ├── Plato.java                 # Leaf
    ├── Bebida.java                # Leaf
    ├── Postre.java                # Leaf
    ├── Entrada.java               # Leaf
    ├── Combo.java                 # Composite
    └── ComboConDescuento.java     # Composite con descuento (extiende Combo)
docs/                              # diagrama, ficha del patrón, antes/después, capturas y presentaciones
```

## Cómo compilar y ejecutar
Requiere Java (JDK) instalado. Desde la raíz del repositorio:

```
javac -encoding UTF-8 -d out src/Main.java src/modelo/*.java src/patrones/composite/*.java
java -Dfile.encoding=UTF-8 -cp out Main
```
(En PowerShell escribir `"-Dfile.encoding=UTF-8"` entre comillas.)

## Resultado de la ejecución
```
=== DETALLE DEL PEDIDO ===
  + Combo Familiar - S/ 121.0
    + Combo Personal - S/ 64.0
      Ceviche Clásico - S/ 28.0
      Chicharrón de Pescado - S/ 22.0
      Causa limeña - S/ 14.0
    Arroz con Mariscos - S/ 32.0
    Jarra de Chicha Morada - S/ 15.0
    Mazamorra Morada - S/ 10.0
  Leche de Tigre - S/ 18.0
  + Promo - S/ 57.6
    + Combo Personal - S/ 64.0
      Ceviche Clásico - S/ 28.0
      Chicharrón de Pescado - S/ 22.0
      Causa limeña - S/ 14.0
Total del pedido: S/ 196,60
Total obtenido con pedido.total(): S/ 196,60
```
Las líneas con `+` son combos y muestran su **subtotal**, que ya incluye lo que
tienen dentro. El Combo Personal (S/ 64) está dentro del Combo Familiar (S/ 121) y
también dentro de la Promo, que es un `ComboConDescuento` (10 %): 64 × 0,90 = 57,6.
El total (121 + 18 + 57,6 = S/ 196,60) se calcula sin que `Pedido` pregunte el tipo
de cada ítem ni conozca el descuento.

## Capturas de pantalla
![Ejecución del programa](docs/captura-ejecucion.png)

## Estado (versión final)
- [x] Repositorio y estructura inicial
- [x] Diagrama de clases actualizado con los roles del patrón
- [x] `ItemMenu` (Component) y hojas `Plato`, `Bebida`, `Postre`, `Entrada`
- [x] `Combo` (Composite) con `getPrecio()` y `mostrar()` recursivos
- [x] `Pedido` (Client) con `total()` y `mostrar()` sin `instanceof`
- [x] `Main` con combo anidado
- [x] Documentación: ficha del patrón y comparación antes/después
- [x] Extensión: `ComboConDescuento` (nuevo tipo de combo sin modificar `Pedido`)
- [x] Programa probado: compila y se ejecuta sin errores
- [x] Versión final etiquetada `v1.0`
