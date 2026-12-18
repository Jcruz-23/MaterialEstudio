---
tags:
  - probabilidad_estadistica
  - tipo/concepto
  - materia/probabilidad
  - unidad/2
date: 2026-08-12
status: activo
tipo: concepto
aliases:
  - "Técnicas de Conteo"
  - "Permutaciones"
  - "Combinaciones"
---

# Técnicas de Conteo

> [!info] Fuentes
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=44|Walpole p.46-53]] — Sección 2.3: Conteo de puntos muestrales
> - [[90-Recursos-Generales/Walpole-Referencias|Referencias Walpole]]

---

## Regla del Producto

> [!theorem] Regla del Producto
> Si un experimento se realiza en **k etapas**, con $n_1, n_2, ..., n_k$ opciones en cada etapa, el total de resultados es:
> $$n_1 \times n_2 \times ... \times n_k$$

**¿Cuándo usarla?** Cuando tenés **etapas sucesivas** y querés contar todas las combinaciones posibles.

**Ejemplo 1:** Lanzar dado y moneda: 6 × 2 = 12 resultados.

**Ejemplo 2:** Un menú tiene 3 entradas, 5 platos principales y 4 postres. ¿Cuántas combinaciones de menú completo hay?
3 × 5 × 4 = **60 menús posibles**

**Ejemplo 3:** Una contraseña tiene 4 caracteres, cada uno puede ser letra (26) o dígito (10).
36 × 36 × 36 × 36 = 36⁴ = **1,679,616 contraseñas**

---

## Permutaciones

> [!info] Permutación
> Ordenar **r** elementos de un conjunto de **n** elementos (sin repetición).
> El **orden importa**: ABC es diferente de BCA.

$$P(n, r) = \frac{n!}{(n-r)!}$$

**¿Por qué se divide por (n-r)!?** Porque "borramos" los elementos que no elegimos del factorial de n.

### Ejemplo 1
¿Cuántas formas de ordenar 3 libros de 5?
P(5,3) = 5!/(5-3)! = 120/2 = **60**

### Ejemplo 2
¿Cuántos números de 3 dígitos se pueden formar con {1,2,3,4,5} sin repetición?
P(5,3) = 5!/(5-3)! = **60**

### Ejemplo 3
¿De cuántas formas se sientan 5 personas en 5 sillas?
P(5,5) = 5!/0! = 120/1 = **120**

---

## Combinaciones

> [!info] Combinación
> Seleccionar **r** elementos de **n** (sin importar el orden).
> ABC = BCA = CAB (es el mismo grupo).

$$C(n, r) = \binom{n}{r} = \frac{n!}{r!(n-r)!}$$

**¿Por qué se divide por r! también?** Porque no nos importa el orden: si elegimos A,B,C es lo mismo que C,B,A. Dividimos por r! para eliminar las repeticiones por orden.

### Ejemplo 1
¿Cuántos equipos de 3 personas de 5?
C(5,3) = 5!/(3!·2!) = **10**

### Ejemplo 2
¿Cuántos subcomités de 4 personas se pueden formar de un grupo de 10?
C(10,4) = 10!/(4!·6!) = **210**

### Ejemplo 3
¿Cuántas formas de elegir 2 Kartes de 5?
C(5,2) = 5!/(2!·3!) = **10**

---

## ¿Cuándo usar Permutación vs Combinación?

| Pregunta clave | Respuesta | Fórmula |
|----------------|-----------|---------|
| ¿El **orden importa**? (ABC ≠ BCA) | Permutación | P(n,r) |
| ¿El **orden NO importa**? (ABC = BCA) | Combinación | C(n,r) |

> [!tip] Truco
> Si podés "reordenar" los elementos elegidos y el resultado sigue siendo el mismo, es **combinación**. Si cambiar el orden cambia el resultado, es **permutación**.

---

## Resumen Rápido

| Caso | Fórmula | Orden | Ejemplo |
|------|---------|-------|---------|
| Repetición permitida | $n^r$ | Sí importa | Contraseñas de r letras con n opciones |
| Sin repetición, orden importa | $n!/(n-r)!$ | Sí | Combinar PINs sin repetir dígitos |
| Sin repetición, orden no importa | $n!/[r!(n-r)!]$ | No | Equipos de trabajo |
| Permutación con repetición | $n!/(n_1! \cdot n_2! \cdot \dots \cdot n_k!)$ | Sí | Anagramas de palabras |
| Combinación con repetición | $\binom{n+r-1}{r}$ | No | Elegir caramelos con repuestos |

### Permutación con Repetición

Cuando se ordenan **n** elementos de los cuales hay $n_1$ iguales de un tipo, $n_2$ de otro, etc.:

$$P_{rep}(n; n_1, n_2, \dots, n_k) = \frac{n!}{n_1! \cdot n_2! \cdot \dots \cdot n_k!}$$

**¿Por qué?** Porque si hay elementos iguales, intercambiarlos no genera un orden nuevo. Dividimos po r los factoriales de cada tipo para eliminar esas repeticiones.

**Ejemplo:** ¿De cuántas formas se puede ordenar la palabra "MISSISSIPPI"?
M=1, I=4, S=4, P=2 → 11!/(1!·4!·4!·2!) = **34,650**

### Combinación con Repetición

Cuando se eligen **r** elementos de **n** tipos, permitiendo repetición:

$$C_{rep}(n, r) = \binom{n+r-1}{r} = \frac{(n+r-1)!}{r!(n-1)!}$$

**Ejemplo:** ¿Cuántas formas de elegir 3 caramelos de 5 sabores (repetición permitida)?
C(5+3-1, 3) = C(7,3) = **35**

---

## Ejemplo Resuelto: Aplicación

> [!example] Formación de un comité
> De 8 ingenieros y 4 químicos, se debe formar un comité de 5 personas.
>
> **a) ¿Cuántos comités son posibles?**
> C(12,5) = 12!/(5!·7!) = **792**
>
> **b) ¿Cuántos comités con exactamente 3 ingenieros?**
> C(8,3) × C(4,2) = 56 × 6 = **336**
>
> **c) ¿Cuántos comités con al menos 1 químico?**
> Total - (solo ingenieros) = C(12,5) - C(8,5) = 792 - 56 = **736**

---

## Ejemplo Resuelto 2

> [!example] Números de 4 dígitos
> ¿Cuántos números de 4 dígitos se pueden formar con {0,1,2,3,4,5} sin repetición?
>
> **Nota:** El primer dígito no puede ser 0.
>
> **Paso 1:** Primer dígito: 5 opciones (1,2,3,4,5)
> **Paso 2:** Segundo dígito: 5 opciones (0 y los 4 restantes)
> **Paso 3:** Tercer dígito: 4 opciones
> **Paso 4:** Cuarto dígito: 3 opciones
>
> Total = 5 × 5 × 4 × 3 = **300**

---

## Enlaces Relacionados

- [[02-Probabilidad-y-Variables-Aleatorias/01-Espacio-Muestral-y-Eventos]] - Espacio muestral
- [[02-Probabilidad-y-Variables-Aleatorias/02-Probabilidad]] - Probabilidad
- [[00-MOC-Probabilidad-y-Estadistica]] - Volver al MOC