---
tags:
  - probabilidad_estadistica
  - tipo/concepto
  - materia/probabilidad
  - unidad/6
date: 2026-08-12
status: activo
tipo: concepto
aliases:
  - "Bondad de Ajuste"
  - "Chi-cuadrado de bondad"
---
# Bondad de Ajuste

## Fuentes

- Walpole p. 375-382 — Sección 10.11: Prueba de la bondad de ajuste.
    
- Referencias Walpole.
    
- Clase IUA: Bondad de ajuste - IUAingeniería.pptx.pdf.
    

---

## Objetivo

Verificar si los datos observados en una muestra **se ajustan a una distribución de probabilidad teórica**.

La prueba permite determinar si las diferencias entre las frecuencias observadas y las esperadas son suficientemente grandes como para rechazar el modelo propuesto.

Por ejemplo, permite comprobar si una variable sigue una distribución:

- Normal.
    
- Poisson.
    
- Binomial.
    
- Exponencial.
    

**Importante:** Que no se rechace una distribución no significa que se haya demostrado que los datos siguen exactamente ese modelo, sino que no existe evidencia estadística suficiente para descartarlo.

---

## Hipótesis

Como en cualquier prueba de hipótesis, se plantean:

- **H₀:** Los datos siguen la distribución teórica propuesta.
    
- **H₁:** Los datos no siguen la distribución teórica propuesta.
    

Por ejemplo, para una distribución de Poisson:

$$  
H_0\sim Poi(\lambda)  
$$

$$  
H_1\not\sim Poi(\lambda)  
$$

Se establece un nivel de significación $\alpha$, generalmente 0,05 o 0,01.

---

# Prueba Chi-cuadrado de Bondad de Ajuste

## Estadístico Chi-cuadrado

$$  
\boxed{\chi^2=\sum_{i=1}^{k}\frac{(O_i-E_i)^2}{E_i}}  
$$

Donde:

- $O_i$ = frecuencia absoluta observada.
    
- $E_i$ = frecuencia absoluta esperada.
    
- $k$ = número de categorías o intervalos comparados.
    
- $\chi^2$ = estadístico que mide la discrepancia entre las frecuencias.
    

**Interpretación:**

- Si $\chi^2$ es pequeño, las frecuencias observadas y esperadas son similares.
    
- Si $\chi^2$ es grande, las diferencias son mayores y existe más evidencia contra H₀.
    

La prueba es **unilateral derecha**, porque los valores grandes de $\chi^2$ conducen al rechazo de H₀.

---

## Cálculo de frecuencias esperadas

Las frecuencias esperadas indican cuántas observaciones deberían aparecer en cada categoría si la distribución propuesta fuera verdadera.

Se calculan mediante:

$$  
\boxed{E_i=n\cdot P_i}  
$$

Donde:

- $n$ = tamaño total de la muestra.
    
- $P_i$ = probabilidad teórica correspondiente a la categoría.
    
- $E_i$ = frecuencia esperada.
    

### Ejemplo

Se tienen 100 observaciones y la probabilidad teórica de una categoría es 0,20.

$$  
E_i=100\cdot0,20=20  
$$

Se esperan 20 observaciones en esa categoría.

### Según el tipo de distribución

**Distribuciones discretas:**

Si cada categoría corresponde a un valor $x_i$:

$$  
E_i=n\cdot P(X=x_i)  
$$

Por ejemplo, para Poisson:

$$  
P(X=x)=\frac{e^{-\lambda}\lambda^x}{x!}  
$$

**Distribuciones continuas:**

Se agrupan los datos en intervalos y se calcula la probabilidad de cada intervalo.

$$  
E_i=n\cdot P(a<X\leq b)  
$$

Utilizando la función de distribución acumulada:

$$  
\boxed{E_i=n[F(b)-F(a)]}  
$$

Donde $a$ y $b$ son los límites del intervalo.

---

## Condiciones de aplicación

Para utilizar la aproximación Chi-cuadrado, las frecuencias esperadas deben ser suficientemente grandes.

En el material del IUA se utilizan los siguientes criterios prácticos:

- Generalmente se trabaja con más de 50 observaciones.
    
- Las frecuencias esperadas deben ser mayores que 5.
    
- Si alguna frecuencia esperada es demasiado pequeña, deben agruparse categorías vecinas.
    

Estas son reglas prácticas conservadoras, no condiciones matemáticas absolutas.

### Agrupación de categorías

Cuando una categoría presenta una frecuencia esperada pequeña, se puede unir con una categoría adyacente.

Por ejemplo:

|Categoría|O|E|
|---|---|---|
|4|7|6,91|
|5 o más|1|1,73|
|**4 o más (agrupada)**|**8**|**8,64**|

Se suman las frecuencias observadas y las esperadas.

**Importante:** Al agrupar categorías disminuye $k$, por lo que deben recalcularse los grados de libertad.

---

## Grados de Libertad

$$  
\boxed{gl=k-1-m}  
$$

Donde:

- $k$ = cantidad de categorías después de agrupar.
    
- $m$ = cantidad de parámetros estimados a partir de la muestra.
    
- $1$ = restricción correspondiente a que la suma de las frecuencias es igual al tamaño muestral.
    

### Parámetros estimados según la distribución

|Distribución|Parámetros estimados|m|
|---|---|---|
|Poisson|$\lambda=\bar{x}$|1|
|Normal|$\mu=\bar{x}$ y $\sigma^2=s^2$|2|
|Binomial con número de ensayos conocido|$p=\bar{x}/n_b$|1|
|Parámetros totalmente conocidos|Ninguno|0|

En la fila binomial, $n_b$ representa la cantidad de ensayos de cada observación, no el tamaño de la muestra.

### Ejemplo

Se tienen 5 categorías y se estimó un parámetro de Poisson:

$$  
gl=5-1-1=\boxed{3}  
$$

**Importante:** Solo se descuentan los parámetros estimados con los datos de la muestra.

---

## Región de rechazo

Se compara el estadístico calculado con el valor crítico de una distribución Chi-cuadrado.

El valor crítico depende de:

- El nivel de significación $\alpha$.
    
- Los grados de libertad $gl$.
    

### Regla de decisión

$$  
\boxed{\chi^2_{\text{calculado}}>\chi^2_{\text{crítico}}\Rightarrow\text{Rechazar }H_0}  
$$

Si:

$$  
\chi^2_{\text{calculado}}\leq\chi^2_{\text{crítico}}  
$$

**No se rechaza H₀.**

El valor crítico se obtiene de la tabla Chi-cuadrado, utilizando los grados de libertad y el nivel de significación establecido.

También puede utilizarse el valor-p:

- Si $p\leq\alpha$: rechazar H₀.
    
- Si $p>\alpha$: no rechazar H₀.
    

---

## Procedimiento

1. Identificar la distribución teórica que se desea comprobar.
    
2. Plantear H₀ y H₁.
    
3. Establecer el nivel de significación $\alpha$.
    
4. Estimar los parámetros de la distribución si son desconocidos.
    
5. Calcular las frecuencias esperadas mediante $E_i=nP_i$.
    
6. Agrupar categorías si es necesario y calcular los grados de libertad.
    
7. Calcular $\chi^2$ y compararlo con el valor crítico.
    
8. Redactar una conclusión en términos del problema.
    

---

## Ejemplo 1: ¿Los dados son justos?

Se lanza un dado 60 veces.

**Hipótesis:**

- H₀: El dado es justo, con $p=1/6$ para cada cara.
    
- H₁: El dado no es justo.
    

Se utiliza $\alpha=0,05$.

Las frecuencias esperadas son:

$$  
E_i=60\cdot\frac16=10  
$$

|Cara|O|E|$(O-E)^2/E$|
|---|---|---|---|
|1|8|10|0,4|
|2|12|10|0,4|
|3|9|10|0,1|
|4|11|10|0,1|
|5|7|10|0,9|
|6|13|10|0,9|

**Estadístico:**

$$  
\chi^2=2,8  
$$

**Grados de libertad:**

No se estimaron parámetros.

$$  
gl=6-1-0=5  
$$

Valor crítico:

$$  
\chi^2_{\text{crítico}}=11,07  
$$

Comparación:

$$  
2,8<11,07  
$$

**Conclusión:** No se rechaza H₀. No existe evidencia estadística suficiente para afirmar que el dado no es justo.

---

## Ejemplo 2: Bondad de ajuste a Poisson

Una empresa registra la cantidad de reclamos recibidos en intervalos de 15 minutos.

Se propone que la variable sigue una distribución de Poisson.

### Paso 1. Hipótesis

$$  
H_0\sim Poi(\lambda)  
$$

$$  
H_1\not\sim Poi(\lambda)  
$$

### Paso 2. Estimar el parámetro

Como $\lambda$ es desconocido, se estima mediante la media muestral:

$$  
\hat{\lambda}=\bar{x}=\frac{\sum x_iO_i}{n}  
$$

En el ejemplo del IUA:

$$  
\hat{\lambda}\approx0,93  
$$

### Paso 3. Calcular frecuencias esperadas

$$  
P(X=x)=\frac{e^{-0,93}(0,93)^x}{x!}  
$$

$$  
E_i=576\cdot P(X=x_i)  
$$

### Paso 4. Agrupar categorías

La categoría de 5 o más reclamos tiene una frecuencia esperada menor que 5.

Se agrupa con la categoría anterior.

### Paso 5. Calcular el estadístico

En el ejemplo de la clase:

$$  
\chi^2\approx1,38  
$$

Después de agrupar quedan 5 categorías y se estimó un parámetro.

$$  
gl=5-1-1=3  
$$

Con $\alpha=0,01$:

$$  
\chi^2_{\text{crítico}}\approx11,345  
$$

Como:

$$  
1,38<11,345  
$$

**Conclusión:** No se rechaza H₀. Los datos son compatibles con el modelo de Poisson propuesto.

---

## Ejemplo 3: Bondad de ajuste a Normal

Se desea comprobar si una muestra de datos sigue una distribución Normal.

### Paso 1. Hipótesis

$$  
H_0\sim N(\mu,\sigma^2)  
$$

$$  
H_1\not\sim N(\mu,\sigma^2)  
$$

### Paso 2. Estimar parámetros

Si se desconocen los parámetros poblacionales:

$$  
\hat{\mu}=\bar{x}  
$$

$$  
\hat{\sigma}^2=s^2  
$$

### Paso 3. Establecer intervalos

Como la Normal es continua, se dividen los datos en intervalos.

Para cada intervalo se calcula:

$$  
P(a<X\leq b)=P\left(\frac{a-\mu}{\sigma}<Z\leq\frac{b-\mu}{\sigma}\right)  
$$

Y posteriormente:

$$  
E_i=n\cdot P(a<X\leq b)  
$$

### Paso 4. Calcular grados de libertad

Al estimar media y varianza:

$$  
m=2  
$$

$$  
gl=k-1-2=k-3  
$$

### Paso 5. Comparar y concluir

En el ejemplo del IUA se obtiene:

$$  
\chi^2\approx1,64  
$$

Con 5 categorías finales:

$$  
gl=5-1-2=2  
$$

Para $\alpha=0,05$:

$$  
\chi^2_{\text{crítico}}=5,99  
$$

Como:

$$  
1,64<5,99  
$$

**Conclusión:** No se rechaza H₀. No existe evidencia suficiente para descartar que los datos provengan de una distribución Normal.

---

# Prueba de Kolmogorov-Smirnov (K-S)

## Objetivo

Es otra prueba de bondad de ajuste que permite comprobar si los datos son compatibles con una distribución teórica.

A diferencia de Chi-cuadrado, **compara funciones de distribución acumulada** en lugar de frecuencias absolutas por categorías.

En su versión clásica se utiliza para variables continuas y puede aplicarse a muestras pequeñas.

---

## Estadístico de Kolmogorov-Smirnov

$$  
\boxed{D_{\max}=\max_x|F_n(x)-F_0(x)|}  
$$

Donde:

- $F_n(x)$ = función de distribución acumulada empírica.
    
- $F_0(x)$ = función de distribución acumulada teórica.
    
- $D_{\max}$ = máxima diferencia absoluta entre ambas distribuciones.
    

**Interpretación:**

- Si $D_{\max}$ es pequeño, ambas distribuciones son similares.
    
- Si $D_{\max}$ es grande, existe una discrepancia importante.
    

---

## Cálculo de las distribuciones acumuladas

### Distribución empírica

Se ordenan los datos de menor a mayor.

La función acumulada empírica se calcula como:

$$
F_n(x) = \frac{\#\{X_i \leq x\}}{n}
$$

Para cada dato ordenado, sin empates, los valores acumulados después del salto son $i/n$.

### Distribución teórica

Se calcula utilizando la función acumulada correspondiente al modelo propuesto.

Por ejemplo, para una distribución exponencial con media $\mu$:

$$  
F_0(x)=1-e^{-x/\mu}  
$$

La diferencia máxima se determina comparando ambas funciones.

---

## Región de rechazo

La prueba rechaza H₀ cuando la máxima diferencia observada supera el valor crítico.

$$  
\boxed{D_{\max}>D_c\Rightarrow\text{Rechazar }H_0}  
$$

En caso contrario, no se rechaza H₀.

### Valores críticos aproximados

|Nivel de significación|Valor crítico|
|---|---|
|$\alpha=0,10$|$D_c=1,22/\sqrt{n}$|
|$\alpha=0,05$|$D_c=1,36/\sqrt{n}$|
|$\alpha=0,01$|$D_c=1,63/\sqrt{n}$|

Estos valores corresponden a la prueba clásica con distribución continua completamente especificada y son aproximaciones asintóticas.

**Importante:** Si los parámetros del modelo se estiman utilizando la misma muestra, los valores críticos pueden cambiar. Por ejemplo, existen correcciones específicas para pruebas de normalidad.

---

## Procedimiento de Kolmogorov-Smirnov

1. Plantear H₀ y H₁.
    
2. Establecer el nivel de significación.
    
3. Ordenar las observaciones.
    
4. Calcular la distribución acumulada empírica.
    
5. Calcular la distribución acumulada teórica.
    
6. Determinar la máxima diferencia absoluta $D_{\max}$.
    
7. Obtener el valor crítico apropiado $D_c$.
    
8. Comparar y establecer una conclusión.
    

---

## Ejemplo: Ajuste a una distribución Exponencial

En el PowerPoint del IUA se analiza el tiempo de vida de 10 observaciones.

Se propone una distribución exponencial con media estimada de 12,5 años.

**Hipótesis:**

$$  
H_0\sim Exp(\mu=12,5)  
$$

$$  
H_1\not\sim Exp(\mu=12,5)  
$$

En el procedimiento ilustrado en la clase se obtiene:

$$  
D_{\max}=0,199  
$$

Con $\alpha=0,10$:

$$  
D_c=\frac{1,22}{\sqrt{10}}=0,386  
$$

Como:

$$  
0,199<0,386  
$$

**Conclusión presentada en la clase:** No se rechaza H₀.

**Observación:** Este ejemplo utiliza un parámetro estimado de la muestra. Por eso, la comparación con el valor crítico clásico debe entenderse como una ilustración del procedimiento de la presentación, no como una calibración exacta de la prueba para parámetros estimados.

---

# Comparación de los métodos

|Característica|Chi-cuadrado|Kolmogorov-Smirnov|
|---|---|---|
|Qué compara|Frecuencias absolutas|Distribuciones acumuladas|
|Estadístico|$\chi^2$|$D_{\max}$|
|Variables|Discretas y continuas agrupadas|Continuas, en la versión clásica|
|Agrupación|Puede ser necesaria|No requiere agrupar|
|Tamaño muestral|Requiere frecuencias esperadas suficientes|Puede utilizarse con muestras pequeñas|
|Región de rechazo|Derecha|Valores grandes de D|
|Valor crítico|Tabla Chi-cuadrado|Tabla K-S o aproximación correspondiente|

---

## Resumen: ¿Qué método utilizar?

|Situación|Método|
|---|---|
|Comparar frecuencias observadas y esperadas por categorías|Chi-cuadrado|
|Verificar ajuste a Poisson mediante frecuencias|Chi-cuadrado|
|Verificar ajuste a Binomial mediante frecuencias|Chi-cuadrado|
|Verificar ajuste a Normal con datos agrupados|Chi-cuadrado|
|Comparar distribuciones acumuladas de una variable continua|Kolmogorov-Smirnov|
|Analizar una muestra continua pequeña sin agrupar|Kolmogorov-Smirnov, con valores críticos adecuados|

---

## Enlaces Relacionados

- 06-Pruebas-de-Hipotesis/01-Conceptos-y-Procedimiento - Conceptos
    
- 06-Pruebas-de-Hipotesis/07-Independencia-y-Homogeneidad - Independencia
    
- 00-MOC-Probabilidad-y-Estadistica - Volver al MOC