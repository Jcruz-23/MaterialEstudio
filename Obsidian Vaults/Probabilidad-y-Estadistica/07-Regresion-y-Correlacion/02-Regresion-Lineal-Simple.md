---
tags:
  - probabilidad_estadistica
  - tipo/concepto
  - materia/probabilidad
  - unidad/7
date: 2026-08-12
status: activo
tipo: concepto
aliases:
  - "Regresión Lineal Simple"
  - "Mínimos Cuadrados"
---
# Regresión Lineal Simple (RLS)

## Objetivo

> [!definition] Definición  
> La **Regresión Lineal Simple (RLS)** es un método estadístico que permite estudiar, explicar y predecir el comportamiento de una variable cuantitativa dependiente (Y) a partir de otra variable cuantitativa independiente (X), suponiendo una relación lineal entre ambas.

Se utiliza para:

- Determinar cómo cambia Y cuando aumenta o disminuye X.
    
- Obtener una ecuación matemática que describa la relación.
    
- Estimar o predecir valores de Y a partir de valores conocidos de X.
    
- Evaluar qué proporción de la variabilidad de Y explica el modelo.
    
- Comprobar si existe una relación lineal estadísticamente significativa.
    

### Diferencia entre regresión y correlación

|Regresión|Correlación|
|---|---|
|Describe una relación mediante una ecuación|Mide la dirección e intensidad de la relación lineal|
|Distingue entre X e Y|No distingue variable dependiente e independiente|
|Permite realizar predicciones|No proporciona directamente una ecuación predictiva|
|Utiliza β₀ y β₁|Utiliza el coeficiente r|

---

## Modelo de Regresión Lineal Simple

> [!definition] Modelo de RLS  
> El modelo poblacional se expresa como:
> 
> $$  
> Y=\beta_0+\beta_1X+\varepsilon  
> $$
> 
> Donde:
> 
> - **Y:** variable dependiente o respuesta.
>     
> - **X:** variable independiente o explicativa.
>     
> - **β₀:** intercepto u ordenada al origen poblacional.
>     
> - **β₁:** pendiente poblacional.
>     
> - **ε:** término de error aleatorio.
>     

La parte β₀ + β₁X representa el comportamiento lineal esperado de Y, mientras que ε representa las variaciones que el modelo no explica.

Bajo los supuestos clásicos de RLS:

$$  
\varepsilon\sim N(0,\sigma^2)  
$$

Por lo tanto, la media condicional de Y es:

$$  
\boxed{E(Y\mid X=x)=\beta_0+\beta_1x}  
$$

**Interpretación:** El modelo describe el valor promedio esperado de Y para un valor determinado de X.

---

## Interpretación de los parámetros

### Intercepto β₀

Representa el valor promedio esperado de Y cuando X = 0.

Por ejemplo:

$$  
\hat Y=10+2X  
$$

Si X = 0:

$$  
\hat Y=10  
$$

El valor inicial estimado de Y es 10.

> [!important]  
> El intercepto no siempre tiene una interpretación práctica. Si X = 0 está fuera del rango estudiado, su significado puede ser limitado.

### Pendiente β₁

Representa cuánto cambia, en promedio, Y cuando X aumenta una unidad.

Según su signo:

- **β₁ > 0:** relación lineal positiva. Cuando X aumenta, Y tiende a aumentar.
    
- **β₁ < 0:** relación lineal negativa. Cuando X aumenta, Y tiende a disminuir.
    
- **β₁ = 0:** no existe una tendencia lineal de Y respecto de X en el modelo poblacional.
    

### Ejemplo

$$  
\hat Y=10+2X  
$$

La pendiente es 2.

Esto significa que por cada unidad adicional de X, el valor estimado de Y aumenta 2 unidades.

---

# Estimación por Mínimos Cuadrados

## ¿Qué es el método de mínimos cuadrados?

> [!definition] Definición  
> El método de **mínimos cuadrados ordinarios (MCO)** permite encontrar la recta que mejor se ajusta a los datos observados, minimizando la suma de los cuadrados de las diferencias entre los valores reales y los estimados.

Estas diferencias se denominan **residuos**.

$$  
e_i=Y_i-\hat Y_i  
$$

Donde:

- $Y_i$ = valor observado.
    
- $\hat Y_i$ = valor estimado por la recta.
    
- $e_i$ = residuo.
    

El método busca minimizar:

$$  
\boxed{\sum_{i=1}^{n}(Y_i-\hat Y_i)^2}  
$$

Se elevan las diferencias al cuadrado para evitar que los errores positivos y negativos se cancelen y para penalizar más las desviaciones grandes.

---

## Estimación de la pendiente

$$  
\boxed{\hat\beta_1=\frac{\sum_{i=1}^{n}(X_i-\bar X)(Y_i-\bar Y)}{\sum_{i=1}^{n}(X_i-\bar X)^2}}  
$$

También puede expresarse mediante la covarianza y la varianza muestral:

$$  
\boxed{\hat\beta_1=\frac{S_{XY}}{S_X^2}}  
$$

Donde:

- $S_{XY}$ = covarianza muestral entre X e Y.
    
- $S_X^2$ = varianza muestral de X.
    

**Interpretación:** La pendiente determina la inclinación y dirección de la recta de regresión.

---

## Estimación del intercepto

$$  
\boxed{\hat\beta_0=\bar Y-\hat\beta_1\bar X}  
$$

Donde:

- $\bar X$ = media de los valores de X.
    
- $\bar Y$ = media de los valores de Y.
    
- $\hat\beta_1$ = pendiente estimada.
    

> [!tip] Orden para resolver
> 
> 1. Calcular las medias de X e Y.
>     
> 2. Calcular la pendiente.
>     
> 3. Calcular el intercepto.
>     
> 4. Construir la recta estimada.
>     

---

# Recta de Regresión Estimada

Una vez estimados los parámetros, se obtiene:

$$  
\boxed{\hat Y=\hat\beta_0+\hat\beta_1X}  
$$

Donde:

- $\hat Y$ = valor estimado de la variable dependiente.
    
- $\hat\beta_0$ = intercepto estimado.
    
- $\hat\beta_1$ = pendiente estimada.
    

### ¿Cómo se utiliza?

Si obtenemos:

$$  
\hat Y=5+3X  
$$

Y queremos predecir Y para X = 4:

$$  
\hat Y=5+3(4)=17  
$$

**Interpretación:** Para X = 4, el modelo estima un valor promedio de Y igual a 17.

---

# Valores Observados, Estimados y Residuos

Es importante diferenciar tres conceptos:

|Concepto|Significado|
|---|---|
|$Y_i$|Valor real observado|
|$\hat Y_i$|Valor estimado mediante la recta|
|$e_i$|Diferencia entre el valor real y el estimado|

El residuo se calcula como:

$$  
\boxed{e_i=Y_i-\hat Y_i}  
$$

### Interpretación

- **Residuo positivo:** El valor real está por encima de la recta.
    
- **Residuo negativo:** El valor real está por debajo de la recta.
    
- **Residuo igual a cero:** El valor observado coincide con el estimado.
    

Los residuos permiten evaluar qué tan bien se ajusta el modelo a las observaciones y analizar si se cumplen sus supuestos.

---

# Supuestos de Regresión Lineal Simple

Para que las inferencias estadísticas habituales del modelo sean válidas, se consideran los siguientes supuestos.

### 1. Linealidad

La media condicional de Y depende linealmente de X.

$$  
E(Y\mid X)=\beta_0+\beta_1X  
$$

### 2. Independencia

Los errores correspondientes a distintas observaciones son independientes.

Esto es especialmente importante cuando los datos se obtienen en secuencias temporales.

### 3. Homocedasticidad

La varianza de los errores es constante para todos los valores de X.

$$  
\boxed{Var(\varepsilon_i\mid X_i)=\sigma^2}  
$$

Si la dispersión de los errores cambia según X, existe **heterocedasticidad**.

### 4. Normalidad

Los errores siguen una distribución Normal.

$$  
\varepsilon_i\sim N(0,\sigma^2)  
$$

Este supuesto permite realizar pruebas t y F exactas en muestras pequeñas bajo el modelo normal.

### 5. Media de los errores igual a cero

$$  
E(\varepsilon_i\mid X_i)=0  
$$

Significa que el modelo no sobreestima ni subestima sistemáticamente el valor promedio de Y para un X determinado.

> [!important]  
> Los supuestos se refieren principalmente a los **errores**, no a que las variables X e Y deban seguir individualmente una distribución Normal.

---

# Descomposición de la Variación

## ¿Cómo se descompone la variación?

En Regresión Lineal Simple, la variabilidad total de la variable Y puede separarse en dos componentes:

1. **Variación explicada:** parte de la variabilidad de Y que explica la regresión.
    
2. **Variación no explicada:** parte que el modelo no consigue explicar.
    

La descomposición es:

$$  
\boxed{SST=SSR+SSE}  
$$

Esta igualdad se cumple para la regresión por mínimos cuadrados con intercepto.

---

## 1. Suma de Cuadrados Total (SST)

Representa la variación total de los valores observados respecto de su media.

$$  
\boxed{SST=\sum_{i=1}^{n}(Y_i-\bar Y)^2}  
$$

Mide cuán dispersos están los datos de Y respecto de su promedio.

---

## 2. Suma de Cuadrados de Regresión (SSR)

Representa la variación explicada por el modelo.

$$  
\boxed{SSR=\sum_{i=1}^{n}(\hat Y_i-\bar Y)^2}  
$$

Mide cuánto varían los valores estimados por la regresión respecto de la media de Y.

Cuanto mayor es SSR en relación con SST, mayor proporción de la variabilidad está explicando el modelo.

---

## 3. Suma de Cuadrados del Error (SSE)

Representa la variación que el modelo no consigue explicar.

$$  
\boxed{SSE=\sum_{i=1}^{n}(Y_i-\hat Y_i)^2}  
$$

Es la suma de los residuos elevados al cuadrado.

Un SSE pequeño indica que las observaciones están relativamente cerca de la recta.

---

## Relación entre las tres variaciones

$$  
\boxed{\underbrace{SST}_{\text{Total}}=\underbrace{SSR}_{\text{Explicada}}+\underbrace{SSE}_{\text{No explicada}}}  
$$

### Ejemplo

Supongamos:

- SST = 100
    
- SSR = 80
    
- SSE = 20
    

Entonces:

$$  
100=80+20  
$$

**Interpretación:** El modelo explica 80 unidades de la variación total, mientras que 20 unidades corresponden a variación no explicada.

---

# Coeficiente de Determinación

## ¿Qué es R²?

> [!definition] Definición  
> El **coeficiente de determinación (R²)** indica qué proporción de la variabilidad total de Y es explicada por el modelo de regresión lineal.

Se calcula mediante:

$$  
\boxed{R^2=\frac{SSR}{SST}=1-\frac{SSE}{SST}}  
$$

En regresión lineal simple con intercepto:

$$  
0\leq R^2\leq1  
$$

### Interpretación

|R²|Interpretación|
|---|---|
|0|El modelo no explica variación respecto de la media|
|0,25|Explica el 25 % de la variabilidad|
|0,50|Explica el 50 % de la variabilidad|
|0,80|Explica el 80 % de la variabilidad|
|1|Ajuste perfecto a los datos observados|

### Ejemplo

Si:

$$  
SST=100,\quad SSR=80  
$$

Entonces:

$$  
R^2=\frac{80}{100}=0,80  
$$

**Conclusión:** El 80 % de la variabilidad de Y es explicada por el modelo y el 20 % restante no es explicado.

> [!warning] Atención  
> Un R² elevado no garantiza que el modelo sea adecuado ni que exista una relación causal.
> 
> También es necesario analizar los residuos, los supuestos y la significación estadística.

---
## Tabla ANOVA 

> [!definition] Definición  
> La **tabla ANOVA** permite determinar si el modelo de regresión es estadísticamente significativo, comparando la variación explicada con la variación no explicada.

### Tabla ANOVA

|Fuente|GL|SC|CM|F|
|---|---|---|---|---|
|Regresión|1|SSR|SSR / 1|MSR / MSE|
|Error|n - 2|SSE|SSE / (n - 2)|—|
|Total|n - 1|SST|—|—|

Donde:

- **GL:** grados de libertad.
    
- **SC:** suma de cuadrados.
    
- **CM:** cuadrado medio (SC / GL).
    
- **F:** estadístico que compara la variación explicada con la no explicada.
    

### Prueba de hipótesis

- **H₀:** β₁ = 0 → No existe relación lineal.
    
- **H₁:** β₁ ≠ 0 → Existe relación lineal.
    

**Estadístico:**

$$  
F=\frac{MSR}{MSE}  
$$

**Regla de decisión:**

- Si F calculado > F crítico → **Rechazar H₀**.
    
- Si F calculado ≤ F crítico → **No rechazar H₀**.
    

> [!tip] Para recordar
> 
> - **F grande:** el modelo explica una variación importante respecto del error.
>     
> - **F pequeño:** no hay evidencia suficiente de que el modelo sea significativo.
>     
> 
> En Regresión Lineal Simple, la prueba F es equivalente a la prueba t bilateral de la pendiente: **F = t²**.
---

# Relación entre Correlación y Regresión

En Regresión Lineal Simple con intercepto, el coeficiente de determinación coincide con el cuadrado del coeficiente de correlación de Pearson.

$$  
\boxed{R^2=r^2}  
$$

Por lo tanto:

$$  
|r|=\sqrt{R^2}  
$$

El signo de r coincide con el signo de la pendiente.

- Pendiente positiva: r positivo.
    
- Pendiente negativa: r negativo.
    

### Ejemplo

Si:

$$  
R^2=0,81  
$$

Entonces:

$$  
|r|=\sqrt{0,81}=0,9  
$$

Si la pendiente es positiva:

$$  
r=0,9  
$$

Esto indica una relación lineal positiva fuerte entre X e Y.

> [!important]  
> R² no indica la dirección de la relación porque siempre es no negativo.
> 
> Para conocer la dirección es necesario observar el signo de r o de la pendiente.

---

# Estimación de la Varianza del Error

## Cuadrado Medio del Error (MSE)

El error del modelo presenta una varianza poblacional desconocida $\sigma^2$.

Se estima utilizando:

$$  
\boxed{MSE=\frac{SSE}{n-2}}  
$$

El denominador es n - 2 porque se estiman dos parámetros:

- β₀
    
- β₁
    

La estimación de la desviación estándar de los errores es:

$$  
\boxed{s=\sqrt{MSE}}  
$$

**Interpretación:** Cuantifica la dispersión residual de las observaciones alrededor de la recta, expresada en las mismas unidades de Y.

---

# Prueba de Hipótesis para la Pendiente

## Objetivo

Determinar si existe evidencia estadística de una relación lineal entre X e Y en la población.

### Hipótesis

Generalmente:

$$  
H_0:\beta_1=0  
$$

$$  
H_1:\beta_1\neq0  
$$

**Interpretación:**

- H₀: No existe una relación lineal poblacional representada por una pendiente distinta de cero.
    
- H₁: Existe una relación lineal estadísticamente significativa.
    

---

## Estadístico t de Student

Para contrastar la pendiente:

$$  
\boxed{t=\frac{\hat\beta_1}{SE(\hat\beta_1)}}  
$$

El error estándar de la pendiente es:

$$  
\boxed{SE(\hat\beta_1)=\sqrt{\frac{MSE}{\sum(X_i-\bar X)^2}}}  
$$

Los grados de libertad son:

$$  
\boxed{gl=n-2}  
$$

### Regla de decisión

En una prueba bilateral:

$$  
|t_{\text{calculado}}|>t_{\text{crítico}}  
$$

Se rechaza H₀.

También puede utilizarse el valor-p:

- Si p ≤ α: rechazar H₀.
    
- Si p > α: no rechazar H₀.
    

**Conclusión:** Si se rechaza H₀, existe evidencia de que la pendiente poblacional es distinta de cero.

---

# Análisis de Varianza (ANOVA) de Regresión

## Objetivo

ANOVA permite evaluar si el modelo de regresión explica una cantidad estadísticamente significativa de la variabilidad de Y.

En RLS contrasta:

$$  
H_0:\beta_1=0  
$$

$$  
H_1:\beta_1\neq0  
$$

---

## Tabla ANOVA

|Fuente|GL|SC|CM|F|
|---|---|---|---|---|
|Regresión|1|SSR|MSR = SSR / 1|MSR / MSE|
|Error|n - 2|SSE|MSE = SSE / (n - 2)|—|
|Total|n - 1|SST|—|—|

Donde:

- **GL:** grados de libertad.
    
- **SC:** suma de cuadrados.
    
- **CM:** cuadrado medio.
    
- **MSR:** cuadrado medio de regresión.
    
- **MSE:** cuadrado medio del error.
    

---

## Estadístico F de Fisher

$$  
\boxed{F=\frac{MSR}{MSE}}  
$$

En RLS:

$$  
F\sim F_{1,n-2}  
$$

Bajo H₀ y los supuestos correspondientes.

### Interpretación

- F pequeño: la variación explicada no es grande en relación con el error.
    
- F grande: la variación explicada es grande respecto del error, aportando evidencia contra H₀.
    

### Región de rechazo

$$  
F_{\text{calculado}}>F_{\text{crítico}}  
$$

En ese caso se rechaza H₀.

> [!tip] Relación entre t y F  
> En Regresión Lineal Simple, la prueba F global y la prueba bilateral t para la pendiente son equivalentes:
> 
> $$  
> \boxed{F=t^2}  
> $$
> 
> Ambas conducen a la misma decisión sobre H₀.

---

# Intervalos de Confianza y Predicción

## 1. Intervalo de Confianza para la Pendiente

Permite estimar un rango de valores plausibles para la pendiente poblacional β₁.

$$  
\boxed{\hat\beta_1\pm t_{\alpha/2,n-2}\cdot SE(\hat\beta_1)}  
$$

Donde:

- $\hat\beta_1$ = pendiente estimada.
    
- $t_{\alpha/2,n-2}$ = valor crítico t de Student de cola superior.
    
- $SE(\hat\beta_1)$ = error estándar de la pendiente.
    

**Interpretación:** Con un nivel de confianza del 95 %, el procedimiento permite construir un intervalo que cubre la pendiente poblacional en el 95 % de las muestras repetidas.

Si el intervalo no contiene al cero, se rechaza H₀: β₁ = 0 en la prueba bilateral correspondiente al mismo α.

---

## 2. Intervalo de Confianza para la Respuesta Media

Permite estimar el valor medio de Y correspondiente a un valor específico X = x₀.

$$  
\boxed{\hat Y_0\pm t_{\alpha/2,n-2}\cdot s\sqrt{\frac1n+\frac{(x_0-\bar X)^2}{\sum(X_i-\bar X)^2}}}  
$$

Se utiliza cuando queremos conocer el **promedio esperado** de Y para un valor de X.

---

## 3. Intervalo de Predicción

Permite estimar un intervalo para una nueva observación individual de Y correspondiente a X = x₀.

$$  
\boxed{\hat Y_0\pm t_{\alpha/2,n-2}\cdot s\sqrt{1+\frac1n+\frac{(x_0-\bar X)^2}{\sum(X_i-\bar X)^2}}}  
$$

### Diferencia entre ambos intervalos

|Intervalo de confianza|Intervalo de predicción|
|---|---|
|Estima el promedio de Y|Predice una observación individual|
|Menor amplitud|Mayor amplitud|
|Considera la incertidumbre del promedio estimado|Considera también la variabilidad individual|

> [!important]  
> El intervalo de predicción es más amplio porque predecir una observación individual implica mayor incertidumbre que estimar un promedio.

---

# Ejemplo Integrador Resuelto

Se tienen cinco observaciones:

|X|Y|
|---|---|
|1|2|
|2|3|
|3|5|
|4|4|
|5|6|

Se desea obtener la recta de regresión y analizar su ajuste.

---

## Paso 1. Calcular las medias

$$  
\bar X=\frac{1+2+3+4+5}{5}=3  
$$

$$  
\bar Y=\frac{2+3+5+4+6}{5}=4  
$$

---

## Paso 2. Calcular la pendiente

Construimos la tabla:

|X|Y|X - 3|Y - 4|Producto|(X - 3)²|
|---|---|---|---|---|---|
|1|2|-2|-2|4|4|
|2|3|-1|-1|1|1|
|3|5|0|1|0|0|
|4|4|1|0|0|1|
|5|6|2|2|4|4|
|**Total**||||**9**|**10**|

Aplicamos:

$$  
\hat\beta_1=\frac9{10}=0,9  
$$

---

## Paso 3. Calcular el intercepto

$$  
\hat\beta_0=\bar Y-\hat\beta_1\bar X  
$$

$$  
\hat\beta_0=4-0,9(3)  
$$

$$  
\boxed{\hat\beta_0=1,3}  
$$

---

## Paso 4. Construir la recta

$$  
\boxed{\hat Y=1,3+0,9X}  
$$

**Interpretación:**

Por cada unidad adicional de X, el valor estimado de Y aumenta 0,9 unidades.

---

## Paso 5. Calcular valores estimados y residuos

|X|Y observado|Ŷ estimado|Residuo|
|---|---|---|---|
|1|2|2,2|-0,2|
|2|3|3,1|-0,1|
|3|5|4,0|1,0|
|4|4|4,9|-0,9|
|5|6|5,8|0,2|

Por ejemplo, cuando X = 4:

$$  
\hat Y=1,3+0,9(4)=4,9  
$$

Como Y observado = 4:

$$  
e=4-4,9=-0,9  
$$

---

## Paso 6. Descomponer la variación

La media de Y es 4.

### Variación total

$$  
SST=\sum(Y_i-\bar Y)^2  
$$

$$  
SST=4+1+1+0+4  
$$

$$  
\boxed{SST=10}  
$$

### Variación no explicada

$$  
SSE=\sum(Y_i-\hat Y_i)^2  
$$

$$  
SSE=0,04+0,01+1+0,81+0,04  
$$

$$  
\boxed{SSE=1,9}  
$$

### Variación explicada

$$  
SSR=SST-SSE  
$$

$$  
SSR=10-1,9  
$$

$$  
\boxed{SSR=8,1}  
$$

Se verifica:

$$  
10=8,1+1,9  
$$

---

## Paso 7. Calcular R²

$$  
R^2=\frac{SSR}{SST}  
$$

$$  
R^2=\frac{8,1}{10}  
$$

$$  
\boxed{R^2=0,81}  
$$

**Interpretación:** El modelo explica el 81 % de la variabilidad total de Y. El 19 % restante corresponde a variación no explicada por la regresión.

---

## Paso 8. Calcular el coeficiente de correlación

Como:

$$  
R^2=r^2  
$$

Entonces:

$$  
r=\sqrt{0,81}  
$$

La pendiente es positiva, por lo tanto:

$$  
\boxed{r=0,9}  
$$

**Interpretación:** Existe una relación lineal positiva fuerte entre X e Y en los datos observados.

---

## Paso 9. Construir la tabla ANOVA

Tenemos:

- n = 5
    
- SSR = 8,1
    
- SSE = 1,9
    
- SST = 10
    

Grados de libertad:

- Regresión = 1.
    
- Error = 5 - 2 = 3.
    
- Total = 5 - 1 = 4.
    

Cuadrado medio del error:

$$  
MSE=\frac{1,9}{3}=0,6333  
$$

Cuadrado medio de regresión:

$$  
MSR=\frac{8,1}{1}=8,1  
$$

Estadístico F:

$$  
F=\frac{8,1}{0,6333}\approx12,79  
$$

### Tabla ANOVA completa

|Fuente|GL|SC|CM|F|
|---|---|---|---|---|
|Regresión|1|8,1|8,1|12,79|
|Error|3|1,9|0,6333|—|
|Total|4|10|—|—|

---

## Paso 10. Prueba de hipótesis

Queremos comprobar si la pendiente poblacional es distinta de cero.

$$  
H_0:\beta_1=0  
$$

$$  
H_1:\beta_1\neq0  
$$

Con:

$$  
\alpha=0,05  
$$

Para F con 1 y 3 grados de libertad:

$$  
F_{\text{crítico}}\approx10,13  
$$

Como:

$$  
12,79>10,13  
$$

**Se rechaza H₀.**

### Conclusión final

Con un nivel de significación del 5 %, existe evidencia estadística de una relación lineal entre X e Y.

La recta estimada es:

$$  
\boxed{\hat Y=1,3+0,9X}  
$$

Y el modelo explica aproximadamente el **81 % de la variabilidad observada de Y**.

La conclusión inferencial supone que se cumplen las condiciones necesarias del modelo, que no pueden verificarse completamente con este ejemplo pequeño.

---

# Resumen de Fórmulas

|Concepto|Fórmula|
|---|---|
|Modelo poblacional|$Y=\beta_0+\beta_1X+\varepsilon$|
|Recta estimada|$\hat Y=\hat\beta_0+\hat\beta_1X$|
|Pendiente|$\hat\beta_1=S_{XY}/S_X^2$|
|Intercepto|$\hat\beta_0=\bar Y-\hat\beta_1\bar X$|
|Residuo|$e_i=Y_i-\hat Y_i$|
|Variación total|$SST=\sum(Y_i-\bar Y)^2$|
|Variación explicada|$SSR=\sum(\hat Y_i-\bar Y)^2$|
|Variación no explicada|$SSE=\sum(Y_i-\hat Y_i)^2$|
|Descomposición|$SST=SSR+SSE$|
|Determinación|$R^2=SSR/SST$|
|Correlación|$r=\operatorname{sign}(\hat\beta_1)\sqrt{R^2}$|
|Varianza residual estimada|$MSE=SSE/(n-2)$|
|Estadístico t de pendiente|$t=\hat\beta_1/SE(\hat\beta_1)$|
|Estadístico F|$F=MSR/MSE$|

---

# Guía para Resolver Ejercicios

|Si el ejercicio pide...|Debés hacer...|
|---|---|
|Encontrar la recta de regresión|Calcular pendiente e intercepto|
|Interpretar la pendiente|Explicar el cambio estimado en Y por cada unidad de X|
|Predecir un valor de Y|Reemplazar X en la recta estimada|
|Calcular residuos|Restar Y observado menos Ŷ|
|Descomponer la variación|Calcular SST, SSR y SSE|
|Determinar qué porcentaje explica el modelo|Calcular R²|
|Medir la correlación lineal|Calcular r|
|Evaluar si existe relación lineal significativa|Realizar la prueba t de la pendiente o ANOVA F|
|Calcular la varianza residual|SSE / (n - 2)|
|Estimar la pendiente poblacional|Construir IC para β₁|
|Estimar el promedio de Y para un X|IC de la respuesta media|
|Predecir una observación individual|Intervalo de predicción|

---

## Enlaces Relacionados

- [[07-Regresion-y-Correlacion/01-Correlacion]] - Correlación
    
- [[07-Regresion-y-Correlacion/03-Regresion-Lineal-Multiple]] - Regresión múltiple
    
- [[00-MOC-Probabilidad-y-Estadistica]] - Volver al MOC