# Taller Intensivo 2026-20 — Cinemartín

## Contexto

Nicolás ama ir al cine, y Martín ama mucho a Nicolás. Decidido a ganarse su amor, Martín abrió **Cinemartín**: una cadena de cines en todas las ciudades donde Nicolás ha vivido o donde le gustaría vivir.

El problema es que cada cine funciona de manera distinta. Algunos son salas tradicionales de toda la vida, otros proyectan en 3D, otros tienen pantallas IMAX gigantes y otros son salas VIP con comida incluida. Cada uno calcula el precio de sus entradas a su manera y, para colmo, cada cliente paga de una forma diferente.

Martín se vio superado por la organización de tantos establecimientos a la vez, así que decidió acudir a sus pollitos de POO para que lo ayuden con una solución de primera.

Se te pide construir una aplicación en **Java** que administre los cines, sus carteleras y la venta de boletos de la cadena.

---

## Qué usaremos?

- Arquitectura
- Herencia
- Interfaces
- Patrones
- GUI

---

## Menú principal

```txt
==== Bienvenido a Cinemartín ====

¿Qué deseas hacer?
1) Ver cines
2) Ver cartelera
3) Ver ventas
4) Comprar boleto
5) Ver estadísticas
6) Salir
Ingrese opción:
```

Los submenús de cada opción se detallan en [Funcionalidades](#funcionalidades).

---

## Tipos de cine

Todos los cines tienen **nombre**, **ciudad** y **cantidad de salas**. Además, cada tipo tiene atributos propios que influyen en el precio de su boleto:

| Tipo | Nombre comercial | Atributos propios | Precio bruto por boleto |
|---|---|---|---|
| `CineA` | Tradicional | Estacionamiento (`si`/`no`) | $4.000 + $500 si tiene estacionamiento |
| `CineB` | 3D | Costo de lentes 3D (`int`) | $5.000 + costo de lentes |
| `CineC` | IMAX | Metros² de pantalla (`int`) | $6.000 + $10 por cada m² de pantalla |
| `CineD` | VIP | Asientos por sala (`int`), incluye comida (`si`/`no`) | $8.000 + $3.000 si incluye comida. Si tiene **20 asientos por sala o menos**, se aplica un recargo de exclusividad del **15%** sobre ese total |

## Métodos de pago

Al comprar boletos el cliente elige cómo pagar. Cada método aplica un descuento distinto sobre el total bruto:

| Método | Descuento |
|---|---|
| Efectivo | 0% |
| Débito | 10% |
| Crédito | 20% |

### ¿Cómo se calcula una venta?

```
total bruto  = precio bruto del cine (Visitor) × cantidad de boletos
total final  = total bruto con el descuento del método de pago (Strategy)
```

Todos los montos se manejan como enteros, redondeando al peso más cercano (`Math.round`).

---

## Archivos de texto

Los archivos están **sin tildes ni ñ** a propósito, para evitar problemas de codificación. Deben ubicarse en la **raíz del proyecto**.

### `cines.txt`

Cada ciudad tiene una cabecera `Ciudad;CantidadDeCines`, seguida de exactamente esa cantidad de líneas, una por cine. El **primer campo** de cada cine indica su tipo, y los campos que siguen dependen de él:

| Tipo | Formato de la línea |
|---|---|
| `CineA` | `CineA;Nombre;Salas;Estacionamiento` |
| `CineB` | `CineB;Nombre;Salas;CostoLentes` |
| `CineC` | `CineC;Nombre;Salas;MetrosPantalla` |
| `CineD` | `CineD;Nombre;Salas;AsientosPorSala;IncluyeComida` |

```txt
Rancagua;1
CineA;CineHuaso;6;si
La Serena;3
CineB;CineCostero;5;1000
CineA;CinePirata;4;no
CineB;CineFaro;3;1500
Vallenar;2
CineC;CineHuasquino;3;180
CineA;CineYork;5;si
Puerto Montt;3
CineC;CineLagoon;4;250
CineD;CineRain;2;18;si
CineD;CineVolcan;3;40;no
```

> Los nombres de los cines son **únicos** en toda la cadena.

### `cartelera.txt`

La cartelera es **por tipo de cine**: todos los cines del mismo tipo proyectan las mismas películas. Cada tipo tiene una cabecera `TipoCine;CantidadDePeliculas`, seguida de una línea por película con el formato `Titulo;DuracionMinutos;Clasificacion`.

```txt
CineA;4
Rapido y Compilado;120;TE
El Senor de los Objetos;178;7
Null Pointer: La Venganza;110;14
Toy Story-tegy;95;TE
CineB;3
Avatar: El Camino del Bytecode;190;7
Spider-Man: A traves del Stack;140;TE
Jurassic Main;125;7
CineC;3
Interestelar Heredado;169;7
Oppen-Singleton;180;14
Dune: Parte Polimorfica;166;14
CineD;2
El Padrino del Patron;175;18
Titanic: El Hundimiento del Deadline;195;14
```

### `ventas.txt`

Ventas ya realizadas antes de abrir el sistema. Formato: `NombreCine;TituloPelicula;CantidadBoletos;MetodoPago`.

```txt
CineHuaso;Rapido y Compilado;2;Efectivo
CineCostero;Jurassic Main;3;Debito
CineRain;El Padrino del Patron;1;Credito
CineLagoon;Oppen-Singleton;4;Debito
CineYork;Null Pointer: La Venganza;2;Credito
```

> Al cargar cada venta, su monto **se calcula** con el mismo Visitor y la misma Strategy que usa la opción *Comprar boleto*. Reutiliza ese código: no lo dupliques.

---

## Funcionalidades

### 1) Ver cines

```txt
--- Ver cines ---
1) Todos
2) Por ciudad
3) Cine específico
4) Volver
Ingrese opción:
```

- **Todos:** muestra todos los cines agrupados por ciudad, con su tipo, cantidad de salas, atributos propios y precio por boleto.
- **Por ciudad:** pide el nombre de una ciudad y muestra solo sus cines.
- **Cine específico:** pide el nombre de un cine y muestra su ficha completa.

Ejemplo de **Todos** (fragmento):

```txt
[Rancagua]
  - CineHuaso | Tradicional | 6 salas | Estacionamiento: si | $4.500 por boleto
[La Serena]
  - CineCostero | 3D | 5 salas | Lentes: $1.000 | $6.000 por boleto
  - CinePirata | Tradicional | 4 salas | Estacionamiento: no | $4.000 por boleto
  ...
```

Ejemplo de **Cine específico**:

```txt
Ingrese el nombre del cine: CineRain

Nombre: CineRain
Ciudad: Puerto Montt
Tipo: VIP (CineD)
Salas: 2
Asientos por sala: 18
Incluye comida: si
Precio por boleto: $12.650
```

> Recordar que cada subclase puede sobrescribir `toString()` reutilizando el del padre con `super.toString()`.

### 2) Ver cartelera

```txt
--- Ver cartelera ---
1) Cartelera completa
2) Cartelera de un cine
3) Volver
Ingrese opción:
```

- **Cartelera completa:** muestra las películas agrupadas por tipo de cine.
- **Cartelera de un cine:** pide el nombre de un cine y muestra las películas que proyecta (las de su tipo).

```txt
Ingrese el nombre del cine: CineCostero

Cartelera de CineCostero (3D):
1) Avatar: El Camino del Bytecode | 190 min | 7
2) Spider-Man: A traves del Stack | 140 min | TE
3) Jurassic Main | 125 min | 7
```

### 3) Ver ventas

Muestra todas las ventas registradas (las del archivo y las hechas durante la ejecución), con su desglose:

```txt
--- Ventas ---
#1 | CineHuaso (Rancagua) | Rapido y Compilado | 2 boletos | Efectivo | Bruto: $9.000 | Total: $9.000
#2 | CineCostero (La Serena) | Jurassic Main | 3 boletos | Debito | Bruto: $18.000 | Total: $16.200
...
```

### 4) Comprar boleto

El usuario elige, en orden: **ciudad → cine → película → cantidad de boletos → método de pago**. Antes de confirmar se muestra un resumen. Si confirma, la venta queda registrada.

```txt
--- Comprar boleto ---
Ciudades disponibles:
1) Rancagua
2) La Serena
3) Vallenar
4) Puerto Montt
Seleccione ciudad: 2

Cines en La Serena:
1) CineCostero (3D) - $6.000
2) CinePirata (Tradicional) - $4.000
3) CineFaro (3D) - $6.500
Seleccione cine: 1

Cartelera de CineCostero:
1) Avatar: El Camino del Bytecode (190 min, 7)
2) Spider-Man: A traves del Stack (140 min, TE)
3) Jurassic Main (125 min, 7)
Seleccione película: 3

Cantidad de boletos: 2

Métodos de pago:
1) Efectivo (0%)
2) Debito (10%)
3) Credito (20%)
Seleccione método de pago: 2

==== Resumen ====
Cine: CineCostero (La Serena)
Película: Jurassic Main
Boletos: 2 x $6.000 = $12.000
Descuento Debito (10%): -$1.200
Total a pagar: $10.800

¿Confirmar compra? (s/n): s
¡Compra realizada con éxito!
```

Validaciones mínimas: opciones fuera de rango, cantidad de boletos menor o igual a 0 y nombres que no existen. Ante un error, se informa y se vuelve a preguntar (el programa **no** debe caerse).

### 5) Ver estadísticas (GUI)

Esta opción abre una **ventana de Java Swing** con las estadísticas de la cadena. La ventana debe usar como mínimo `JFrame`, `JPanel`, `JLabel` y `JButton`, y mostrar:

- Total de boletos vendidos.
- Total recaudado.
- Cine con mayor recaudación.
- Película más vendida (por cantidad de boletos).
- Método de pago más usado (por cantidad de boletos).
- Recaudación por ciudad.

Además debe tener un botón **Cerrar** que cierre solo la ventana (el menú de consola sigue funcionando).

```txt
┌──────────── Estadísticas Cinemartín ────────────┐
│  Boletos vendidos:        12                    │
│  Total recaudado:         $73.120               │
│  Cine con mayor recaudación: CineLagoon         │
│  Película más vendida:    Oppen-Singleton       │
│  Método más usado:        Debito                │
│  ─────────── Recaudación por ciudad ─────────── │
│  Rancagua: $9.000        La Serena: $16.200     │
│  Vallenar: $7.200        Puerto Montt: $40.720  │
│                  [ Cerrar ]                     │
└─────────────────────────────────────────────────┘
```

> La ventana **no calcula nada**: le pide los datos al `Sistema` y los muestra.

### 6) Salir

Muestra un mensaje de despedida y termina el programa.

---

## Pistas

<details>
<summary> Diagrama de clases sugerido</summary>

```mermaid
classDiagram
    class Sistema {
        <<interface>>
        +agregarCiudad(String nombre)
        +agregarCine(String ciudad, String[] partes)
        +agregarPelicula(String tipoCine, String[] partes)
        +registrarVenta(String cine, String pelicula, int cantidad, String metodo)
    }
    class SistemaImpl {
        -SistemaImpl instancia$
        -ArrayList~Ciudad~ ciudades
        -ArrayList~Pelicula~ peliculas
        -ArrayList~Venta~ ventas
        -SistemaImpl()
        +getInstancia()$ SistemaImpl
    }
    class Ciudad {
        -String nombre
        -ArrayList~Cine~ cines
    }
    class Cine {
        <<abstract>>
        -String nombre
        -String ciudad
        -int salas
        +getTipo()* String
        +aceptar(Visitor v)* int
    }
    class CineA { -boolean estacionamiento }
    class CineB { -int costoLentes }
    class CineC { -int metrosPantalla }
    class CineD {
        -int asientosPorSala
        -boolean incluyeComida
    }
    class Pelicula {
        -String titulo
        -int duracion
        -String clasificacion
        -String tipoCine
    }
    class Venta {
        -Cine cine
        -Pelicula pelicula
        -int cantidad
        -MetodoPago metodoPago
        -int totalBruto
        -int totalFinal
    }
    class CineFactory {
        +crear(String[] partes, String ciudad)$ Cine
    }
    class Visitor {
        <<interface>>
        +visitar(CineA c) int
        +visitar(CineB c) int
        +visitar(CineC c) int
        +visitar(CineD c) int
    }
    class VisitorTarifa
    class MetodoPago {
        <<interface>>
        +aplicarDescuento(int monto) int
        +getNombre() String
    }
    class Efectivo
    class Debito
    class Credito
    class VentanaEstadisticas

    Sistema <|.. SistemaImpl
    SistemaImpl --> Ciudad
    SistemaImpl --> Pelicula
    SistemaImpl --> Venta
    SistemaImpl ..> CineFactory
    Ciudad --> Cine
    Cine <|-- CineA
    Cine <|-- CineB
    Cine <|-- CineC
    Cine <|-- CineD
    Visitor <|.. VisitorTarifa
    Cine ..> Visitor
    MetodoPago <|.. Efectivo
    MetodoPago <|.. Debito
    MetodoPago <|.. Credito
    Venta --> Cine
    Venta --> Pelicula
    Venta --> MetodoPago
    VentanaEstadisticas ..> Sistema
```

</details>

<details>
<summary> Cómo convierto "Debito" en un objeto <code>MetodoPago</code>?</summary>

Con un pequeño método (o una mini factory) dentro del Sistema:

```java
private MetodoPago crearMetodoPago(String nombre) {
    switch (nombre) {
        case "Efectivo": return new Efectivo();
        case "Debito":   return new Debito();
        case "Credito":  return new Credito();
        default:         return null;
    }
}
```

Fíjate que aquí sí se usa un `switch`: es para **crear** la estrategia (eso es responsabilidad de una factory). Lo que no debe haber es un `switch` para **calcular** el descuento.

</details>

<details>
<summary> Cómo sé qué películas proyecta un cine?</summary>

Cada `Pelicula` guarda el tipo de cine al que pertenece (`"CineA"`, `"CineB"`...) y cada subclase de `Cine` implementa `getTipo()`. Para obtener la cartelera de un cine, filtra las películas cuyo tipo coincide con `cine.getTipo()`.

Usar `getTipo()` para **filtrar** está bien; lo que está prohibido es usarlo para **calcular el precio** (eso es trabajo del Visitor).

</details>

<details>
<summary> Formatear montos como $12.650</summary>

```java
String monto = String.format(new java.util.Locale("es", "CL"), "$%,d", 12650);   // "$12.650"
```

Es opcional: `$12650` también es válido.

</details>

<details>
<summary> Valores esperados para revisar tu solución</summary>

**Precio bruto por boleto**

| Cine | Ciudad | Tipo | Precio |
|---|---|---|---|
| CineHuaso | Rancagua | A | $4.500 |
| CineCostero | La Serena | B | $6.000 |
| CinePirata | La Serena | A | $4.000 |
| CineFaro | La Serena | B | $6.500 |
| CineHuasquino | Vallenar | C | $7.800 |
| CineYork | Vallenar | A | $4.500 |
| CineLagoon | Puerto Montt | C | $8.500 |
| CineRain | Puerto Montt | D | $12.650 |
| CineVolcan | Puerto Montt | D | $8.000 |

**Ventas iniciales (`ventas.txt`)**

| # | Cine | Boletos | Método | Bruto | Total |
|---|---|---|---|---|---|
| 1 | CineHuaso | 2 | Efectivo | $9.000 | $9.000 |
| 2 | CineCostero | 3 | Debito | $18.000 | $16.200 |
| 3 | CineRain | 1 | Credito | $12.650 | $10.120 |
| 4 | CineLagoon | 4 | Debito | $34.000 | $30.600 |
| 5 | CineYork | 2 | Credito | $9.000 | $7.200 |

**Estadísticas con solo las ventas iniciales**

- Boletos vendidos: 12
- Total recaudado: $73.120
- Cine con mayor recaudación: CineLagoon ($30.600)
- Película más vendida: Oppen-Singleton (4 boletos)
- Método más usado: Debito (7 boletos)
- Recaudación por ciudad: Rancagua $9.000 · La Serena $16.200 · Vallenar $7.200 · Puerto Montt $40.720

</details>

---

## Desafío extra

1. **Compra desde la GUI:** una ventana con `JComboBox` para elegir cine, película y método de pago, y un botón **Comprar**.