# Resumen de Probabilidad y Estadística

Basado en tus notas (JNotes). Cronograma detectado: UN1 Descriptiva (4/8), UN2 Probabilidad (11/8), UN2-3 Variable Aleatoria (18/8), Modelos (25/8 y 1/9), Parcial 1 (15/9).

---

## 1. Estadística Descriptiva: conceptos base

**Qué es:** antes de calcular cualquier cosa hay que definir sobre qué se trabaja.

- **Unidad de análisis:** el elemento que se va a analizar (depende del problema).
- **Población:** el conjunto total de elementos.
- **Variable:** define el elemento de interés — el "qué" se mide y en qué unidad.
- **Muestra aleatoria:** subconjunto de la población. Debe ser:
  - *Homogénea:* comparte una característica común a toda la población.
  - *Representativa:* contiene todos los tipos de elementos de la población.
  - *Independiente:* la medición de una observación no afecta a las demás.

**Por qué importa:** de esto depende qué tipo de gráfico y qué fórmulas se usan más adelante.

### Tipos de variable
```
Variables
├── Cualitativas (presencia/ausencia, color, categorías)
└── Cuantitativas
    ├── Discretas (susceptibles al conteo, no tienen comas)
    └── Continuas (no susceptibles al conteo: tiempo, longitud)
```

---

## 2. Tablas de frecuencia y gráficos

**Para qué se usan:** resumir visualmente cómo se distribuyen los datos.

| Símbolo | Significado | Fórmula |
|---|---|---|
| $f_i$ | Frecuencia absoluta | conteo de casos |
| $f_r$ | Frecuencia relativa | $f_r = f_i / n$ |
| $F_i$ | Frecuencia absoluta acumulada | suma acumulada de $f_i$ |
| $F_r$ | Frecuencia relativa acumulada | suma acumulada de $f_r$ |

**Cómo usarlas:** se arma una tabla con las categorías (cualitativas) o valores (cuantitativas discretas) en filas, y se calcula cada columna en orden ($f_i \to f_r \to F_i \to F_r$).

**Gráficos asociados:**
- **Diagrama de barras:** para variables cualitativas o cuantitativas discretas.
- **Gráfico de pastel (torta):** proporciones sobre 360°, para cualitativas.
- **Diagrama de Pareto:** barras ordenadas de mayor a menor frecuencia — regla del 80-20 (el 20% de las categorías explica el 80% del total).
- **Serie simple vs. datos agrupados** (cuantitativas continuas): si $n \le 30$ se usa serie simple, si $n > 30$ se agrupan en intervalos.

---

## 3. Cuartiles y diagrama de caja

**Por qué se usan:** los cuartiles son medidas de posición (no centrales) que dividen los datos ordenados en 4 partes iguales, cada una con el 25% de las observaciones. Sirven para ver dispersión y detectar asimetría sin depender solo del promedio.

| Cuartil | % acumulado | Significado |
|---|---|---|
| $Q_1$ | 25% | 25% de los datos está por debajo |
| $Q_2$ | 50% | coincide con la mediana |
| $Q_3$ | 75% | 75% de los datos está por debajo |

**Cómo calcularlos (pasos):**
1. Ordenar los datos de menor a mayor.
2. Marcar $x_{min}$ y $x_{max}$.
3. Calcular $Q_2$: si $n$ es impar, es el valor central; si es par, es el promedio de los dos valores centrales.
4. Calcular $Q_1$ y $Q_3$ de la misma forma pero usando cada mitad de datos que no se usó para $Q_2$.
5. Dibujar una recta numérica que cubra el rango de los datos.
6. Marcar los cuartiles y extender los "brazos" (bigotes) hasta $x_{min}$ y $x_{max}$.

**Diagrama de caja:**
```
x_min ├──[  Q1 | Q2 | Q3  ]──┤ x_max
```
La caja va de $Q_1$ a $Q_3$, con una línea interna en $Q_2$ (la mediana).

---

## 4. Probabilidad: conceptos base

- **Experimento aleatorio:** tiene 2+ resultados posibles, no se sabe cuál va a ocurrir, y se puede repetir indefinidamente.
- **Espacio muestral ($\Omega$):** conjunto de todos los resultados posibles.
- **Evento o suceso ($A$, $E$, $S$):** el resultado (o conjunto de resultados) que interesa obtener; es un subconjunto de $\Omega$.
- **Operaciones de conjuntos:**
  - Complemento: $A^c$ o $A'$ (todo lo que no es $A$).
  - Unión "o": $A \cup B$ (disyunción).
  - Intersección "y": $A \cap B$ (conjunción).

**Formas de asignar probabilidad:**
1. **Regla clásica de Laplace** (eventos equiprobables):
$$P(S) = \frac{N^{\circ}\ de\ casos\ favorables}{N^{\circ}\ total\ de\ casos\ posibles}$$
Se usa cuando todos los resultados tienen la misma chance (ej. lanzar una moneda).

2. **Enfoque frecuencial:**
$$P(S) = \lim_{n \to \infty} f_{r_S}$$
Se usa cuando se estima la probabilidad a partir de la frecuencia relativa observada en muchos ensayos.

3. **Enfoque subjetivo:** basado en el conocimiento/experiencia de un experto (no hay fórmula, es una estimación cualitativa).

---

## 5. Reglas para operar con probabilidades

**Regla del complemento** — se usa porque $P(\Omega)=1$:
$$P(A^c) = 1 - P(A)$$

**Regla de la suma** — para la probabilidad de que ocurra $A$ o $B$:
$$P(A \cup B) = P(A) + P(B) - P(A \cap B)$$
Se resta $P(A\cap B)$ para no contar dos veces la intersección.

**Regla del producto** — para la probabilidad de que ocurran $A$ y $B$ (probabilidad conjunta), usando probabilidad condicional:
$$P(A \cap B) = P(A|B)\cdot P(B) = P(B|A)\cdot P(A)$$
$P(B|A)$ se lee "probabilidad de B dado que A ya sucedió".

**Tipos de probabilidad (aparecen juntas en las tablas conjuntas):**
- Conjunta: $P(A \cap B)$
- Condicional: $P(A|B)$
- Incondicional o marginal: $P(A)$ (los totales de fila/columna en una tabla)

**Cómo usar una tabla de probabilidades conjuntas:** se arma una tabla de doble entrada con los eventos de una variable en filas y los de otra en columnas; cada celda es $P(A \cap B)$, y los totales de los márgenes son las probabilidades marginales (deben sumar 1).

**Árbol de probabilidad:** en cada "ramita" se aplica la regla del producto; sirve para calcular todas las intersecciones posibles paso a paso quando hay eventos secuenciales.

**Tabla condicionada por fila o por columna:** se obtiene dividiendo cada celda por el total de su fila (o columna) — cada fila (o columna) debe sumar 1.

---

## 6. Independencia de eventos

**Por qué importa:** determina si se puede simplificar la regla del producto.

$$P(A|B) = P(A) \quad \Rightarrow \quad P(A \cap B) = P(A)\cdot P(B)$$

**Cómo verificarlo:** si en una tabla de probabilidades conjuntas basta con que **un solo casillero** sea distinto del producto de sus marginales, los eventos son **dependientes**. Si todos coinciden, son **independientes**.

---

## 7. Teorema de la probabilidad total

**Para qué se usa:** calcular $P(B)$ cuando $B$ puede ocurrir junto a distintas "causas" o particiones $A_1, A_2, ..., A_n$ del espacio muestral.

$$P(B) = \sum_{i=1}^{n} P(B|A_i)\cdot P(A_i)$$

**Cómo usarlo:** se identifican todas las particiones $A_i$ que cubren todo el espacio muestral, se multiplica cada una por la probabilidad condicional de $B$ dado esa partición, y se suma todo.

---

## 8. Teorema de Bayes

**Para qué se usa:** "invertir" una probabilidad condicional — calcular $P(A_i|B)$ (la causa dado el efecto) cuando lo que se conoce es $P(B|A_i)$.

$$P(A_i|B) = \frac{P(A_i \cap B)}{P(B)} = \frac{P(B|A_i)\cdot P(A_i)}{\sum_{i=1}^{n} P(B|A_i)\cdot P(A_i)}$$

**Cómo usarlo:** el numerador es la probabilidad conjunta específica ($A_i$ y $B$); el denominador es el teorema de probabilidad total (todas las formas posibles de llegar a $B$).

---

## 9. Variable aleatoria

**Qué es:** una regla de correspondencia entre los eventos del espacio muestral y un número.

- **Discreta:** población finita o infinita numerable (ej. cantidad de caras al tirar una moneda 2 veces).
- **Continua:** población infinita no numerable (ej. tiempo, longitud).

**Función de distribución acumulada (discreta):**
$$F(x) = P(X \le x_i)$$
Es una función escalonada creciente que va acumulando probabilidad.

**Función de densidad (continua):**
$$P(X < x_i) = \int_{-\infty}^{x_i} f(x)\,dx = F(x)$$
$f(x)$ es la función de densidad; el área bajo toda la curva vale 1, y el área hasta $x_i$ da la probabilidad acumulada.

### Esperanza matemática (media poblacional, $\mu$)
**Para qué se usa:** es el valor promedio esperado de la variable.
$$E(X) = \sum_i x_i \cdot P(x_i) = \mu \quad \text{(discreta)}$$
$$E(X) = \int_R x \cdot f(x)\,dx = \mu \quad \text{(continua)}$$

### Varianza poblacional ($\sigma^2$)
**Para qué se usa:** mide la dispersión de los datos respecto de la media.
$$V(X) = \sum_i (x_i - \mu)^2 \cdot P(x_i) \quad \text{(discreta)}$$
$$V(X) = \int_R (x_i - \mu)^2 f(x)\,dx \quad \text{(continua)}$$

### Propiedades (con $a,b \in \mathbb{R}$ constantes, $X,Y$ variables aleatorias)
| Esperanza | Varianza |
|---|---|
| $E(a) = a$ | $V(a) = 0$ |
| $E(aX+b) = aE(X)+b$ | $V(aX+b) = a^2 V(X)$ |
| $E(X+Y) = E(X)+E(Y)$ | $V(X+Y) = V(X)+V(Y)$ *(si X, Y independientes)* |

**Por qué se usan:** estas propiedades permiten calcular esperanza/varianza de combinaciones lineales de variables sin tener que recalcular todo desde cero.

---

## 10. Modelos de probabilidad

```
V. Aleatoria Discreta  → 1) Binomial   2) Poisson
V. Aleatoria Continua  → 3) Exponencial   4) Normal
```
*(En tus notas hasta la página 18 solo están desarrollados Binomial y Poisson; Exponencial y Normal figuran en el cronograma para más adelante.)*

### Modelo Binomial
**Cuándo se usa:** cuando se cumplen 3 condiciones (tipo Bernoulli):
1. El experimento tiene 2 resultados posibles (éxito/fracaso).
2. La probabilidad de éxito se mantiene fija en cada ensayo.
3. El experimento se repite en $n$ ensayos independientes.

$$X \sim Bin(n,p)$$
$$P(X=x_i) = \frac{n!}{x_i!(n-x_i)!}\, p^{x_i}(1-p)^{n-x_i}$$
$$E(X) = n\cdot p \qquad V(X) = n\cdot p\cdot(1-p)$$

Donde: $n$ = número de ensayos independientes, $p$ = probabilidad de éxito, $x$ = número de éxitos buscado.

**Nota de tus apuntes:** la probabilidad de éxito ($p$) determina si el gráfico de la distribución es simétrico ($p=0.5$) o asimétrico.

### Modelo de Poisson
**Cuándo se usa:** para contar el número de éxitos en un continuo de tiempo o espacio (se subdivide en subregiones/subintervalos, con $n$ muy grande), cuando se cumple que:
1. La probabilidad de más de una ocurrencia en una subregión es prácticamente cero.
2. La probabilidad de éxito permanece fija.
3. El experimento se realiza en $n$ subregiones independientes.

Es un **caso particular de la Binomial** cuando $n \to \infty$ y $p = \lambda/n$:

$$P(X=x_i) = \frac{1}{x_i!}e^{-\lambda}\lambda^{x_i} \qquad E(X)=\lambda \qquad V(X)=\lambda$$

Donde $\lambda$ = número promedio de éxitos (el parámetro reemplaza a $n\cdot p$).

---

## Notas rápidas / pendientes en tus apuntes
- Pág. 16: quedó una pregunta abierta ("¿Criterio de Esperanza o Varianza? → No entendí") — vale la pena consultarlo antes del parcial.
- Modelos Exponencial y Normal (continuas) todavía no aparecen desarrollados — probablemente se ven en la clase del 25/08 o después según tu cronograma.
