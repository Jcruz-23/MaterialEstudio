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
  - "Independencia"
  - "Homogeneidad"
  - "Tablas de Contingencia"
---
# Independencia y Homogeneidad

> [!info] Fuentes
> 
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=374|Walpole p.382-387]] — Secciones 10.12-10.13: Prueba de independencia y homogeneidad.
>     
> - [[90-Recursos-Generales/Walpole-Referencias|Referencias Walpole]]
>     
> - Clase IUA: Bondad de ajuste - IUAingeniería.pptx.pdf (páginas 54-59).
>     

---

# Prueba de Independencia

## Objetivo

> [!definition] Definición  
> La prueba de independencia permite determinar si **dos variables cualitativas están relacionadas entre sí o son estadísticamente independientes**.
> 
> Se utiliza para comprobar si la distribución de una variable cambia según la categoría de otra variable.

Por ejemplo:

- ¿El género está relacionado con la preferencia por un producto?
    
- ¿El nivel educativo influye en la elección de un servicio?
    
- ¿Existe relación entre el turno de trabajo y la cantidad de productos defectuosos?
    
- ¿La preferencia por un automóvil depende del grupo de personas encuestadas?
    

**Idea principal:**

- Si las variables son independientes, conocer el valor de una no cambia las probabilidades de la otra.
    
- Si son dependientes, existe una asociación estadística entre ambas.
    

> [!important] Importante  
> Que dos variables sean dependientes no significa necesariamente que una cause a la otra.
> 
> La prueba detecta asociaciones estadísticas, no relaciones de causa y efecto.

---

## ¿Qué significa que dos variables sean independientes?

Dos variables son independientes cuando la probabilidad de una categoría no depende de la categoría que toma la otra variable.

Matemáticamente:

$$  
P(A\cap B)=P(A)\cdot P(B)  
$$

De manera equivalente, cuando $P(B)>0$:

$$  
P(A\mid B)=P(A)  
$$

**Interpretación:**

La probabilidad de que ocurra A es la misma independientemente de que ocurra B.

### Ejemplo

Supongamos que queremos conocer si la preferencia por un producto depende del género.

Si las variables son independientes, la proporción de personas que prefieren el producto debería ser aproximadamente la misma en todos los géneros.

Si las proporciones son muy diferentes, podría existir una relación entre las variables.

---

## Hipótesis

Se plantean dos hipótesis:

- **H₀:** Las variables son independientes.
    
- **H₁:** Las variables NO son independientes.
    

Matemáticamente:

$$  
H_0:\text{Las variables son independientes}  
$$

$$  
H_1:\text{Las variables son dependientes}  
$$

> [!important] Interpretación
> 
> - Rechazar H₀ significa que existe evidencia estadística de una relación entre las variables.
>     
> - No rechazar H₀ significa que no hay evidencia suficiente para afirmar que están relacionadas.
>     
> 
> No rechazar H₀ no demuestra que las variables sean completamente independientes.

---

## Tabla de contingencia

> [!definition] Definición  
> Una tabla de contingencia es una tabla de doble entrada que organiza las frecuencias observadas de dos variables cualitativas.

Las filas representan las categorías de una variable y las columnas las categorías de la otra.

### Estructura general

|Variable A / Variable B|Categoría 1|Categoría 2|Total|
|---|---|---|---|
|Categoría A1|O₁₁|O₁₂|Total fila 1|
|Categoría A2|O₂₁|O₂₂|Total fila 2|
|Total|Total columna 1|Total columna 2|n|

Donde:

- $O_{ij}$ = frecuencia observada en la fila i y columna j.
    
- $r$ = número de filas.
    
- $c$ = número de columnas.
    
- $n$ = cantidad total de observaciones.
    

**Importante:** Los totales de las filas y los totales de las columnas deben sumar el mismo valor general.

---

## Estadístico Chi-cuadrado

La prueba de independencia utiliza el estadístico Chi-cuadrado:

$$  
\boxed{\chi^2=\sum_{i=1}^{r}\sum_{j=1}^{c}\frac{(O_{ij}-E_{ij})^2}{E_{ij}}}  
$$

Donde:

- $O_{ij}$ = frecuencia observada en la celda.
    
- $E_{ij}$ = frecuencia esperada en la celda.
    
- $r$ = cantidad de filas.
    
- $c$ = cantidad de columnas.
    

Este estadístico mide la diferencia entre los valores observados y los que esperaríamos si ambas variables fueran independientes.

### Interpretación

- **Chi-cuadrado pequeño:** Las frecuencias observadas se parecen a las esperadas. Hay poca evidencia contra la independencia.
    
- **Chi-cuadrado grande:** Las frecuencias observadas son diferentes de las esperadas. Hay mayor evidencia de dependencia.
    

> [!important] Tipo de prueba  
> La prueba Chi-cuadrado de independencia es **unilateral derecha**.
> 
> Solo los valores suficientemente grandes del estadístico permiten rechazar H₀.

---

## Frecuencias esperadas

> [!definition] Definición  
> Las frecuencias esperadas representan la cantidad de observaciones que deberían aparecer en cada celda si las dos variables fueran independientes.

Se calculan utilizando:

$$  
\boxed{E_{ij}=\frac{(\text{Total fila }i)\cdot(\text{Total columna }j)}{n}}  
$$

Donde:

- $E_{ij}$ = frecuencia esperada.
    
- Total fila i = suma de observaciones de la fila.
    
- Total columna j = suma de observaciones de la columna.
    
- $n$ = total general.
    

### ¿Por qué se utiliza esta fórmula?

Si dos variables son independientes:

$$  
P(A\cap B)=P(A)\cdot P(B)  
$$

La probabilidad de una categoría de la fila es:

$$  
P(A)=\frac{\text{Total fila}}{n}  
$$

Y la probabilidad de una categoría de la columna:

$$  
P(B)=\frac{\text{Total columna}}{n}  
$$

Como la frecuencia esperada es la probabilidad multiplicada por el total de observaciones:

$$  
E_{ij}=n\cdot P(A)\cdot P(B)  
$$

Reemplazando y simplificando se obtiene:

$$  
E_{ij}=\frac{(\text{Total fila})\cdot(\text{Total columna})}{n}  
$$

> [!tip] Para recordar  
> **Frecuencia esperada = (Total de fila × Total de columna) / Total general.**
> 
> Esta es una de las fórmulas más importantes para resolver ejercicios de independencia.

---

## Grados de libertad

Los grados de libertad se calculan mediante:

$$  
\boxed{gl=(r-1)(c-1)}  
$$

Donde:

- $r$ = número de filas.
    
- $c$ = número de columnas.
    

### Ejemplos

|Tabla|Cálculo|gl|
|---|---|---|
|2 × 2|(2-1)(2-1)|1|
|2 × 3|(2-1)(3-1)|2|
|3 × 3|(3-1)(3-1)|4|
|3 × 4|(3-1)(4-1)|6|

**Importante:** No se cuentan las filas y columnas de totales para calcular los grados de libertad.

---

## Condiciones de aplicación

Para utilizar adecuadamente la prueba Chi-cuadrado de independencia deben considerarse las siguientes condiciones:

1. **Variables categóricas:** Los datos deben estar organizados en categorías.
    
2. **Frecuencias absolutas:** Se trabaja con cantidades observadas, no directamente con porcentajes.
    
3. **Observaciones independientes:** Cada observación debe corresponder a una unidad independiente.
    
4. **Categorías excluyentes:** Cada observación debe pertenecer a una sola categoría de cada variable.
    
5. **Frecuencias esperadas suficientes:** Las frecuencias esperadas deben ser lo bastante grandes para que la aproximación Chi-cuadrado sea adecuada.
    

### ¿Qué ocurre si las frecuencias esperadas son pequeñas?

Como criterio práctico conservador, se busca que las frecuencias esperadas sean al menos 5.

Si hay frecuencias esperadas demasiado pequeñas, puede ser necesario:

- Agrupar categorías, si tiene sentido hacerlo.
    
- Utilizar otro procedimiento estadístico adecuado.
    

En tablas 2 × 2 con frecuencias esperadas pequeñas, una alternativa es la prueba exacta de Fisher.

> [!warning] Atención  
> La condición de frecuencia esperada se refiere a los valores **esperados (E)**, no a los observados (O).
> 
> Tener una frecuencia observada menor que 5 no implica automáticamente que la prueba no pueda utilizarse.

---

## Región de rechazo

La regla de decisión se establece comparando el Chi-cuadrado calculado con el valor crítico.

$$  
\boxed{\chi^2_{\text{calculado}}>\chi^2_{\text{crítico}}\Rightarrow\text{Rechazar }H_0}  
$$

Si:

$$  
\chi^2_{\text{calculado}}\leq\chi^2_{\text{crítico}}  
$$

**No se rechaza H₀.**

El valor crítico depende de:

- El nivel de significación $\alpha$.
    
- Los grados de libertad.
    

También puede utilizarse el valor-p:

- Si $p\leq\alpha$: rechazar H₀.
    
- Si $p>\alpha$: no rechazar H₀.
    

---

## Procedimiento de la Prueba de Independencia

1. **Identificar las dos variables categóricas** que se desean analizar.
    
2. **Plantear las hipótesis:** H₀ (independencia) y H₁ (dependencia).
    
3. **Establecer el nivel de significación** $\alpha$.
    
4. **Construir la tabla de contingencia** con las frecuencias observadas.
    
5. **Calcular los totales** de cada fila, columna y el total general.
    
6. **Calcular las frecuencias esperadas** de cada celda.
    
7. **Verificar las condiciones de aplicación.**
    
8. **Calcular el estadístico Chi-cuadrado.**
    
9. **Calcular los grados de libertad** y obtener el valor crítico.
    
10. **Comparar los valores y redactar una conclusión.**
    

---

## Ejemplo: Género y preferencia

Se desea determinar si la preferencia por el sol o la lluvia depende del género.

Se realiza una encuesta a 80 personas.

### Paso 1. Plantear las hipótesis

- H₀: El género y la preferencia son independientes.
    
- H₁: El género y la preferencia están relacionados.
    

Nivel de significación:

$$  
\alpha=0,05  
$$

### Paso 2. Frecuencias observadas

||Sol|Lluvia|Total|
|---|---|---|---|
|Hombre|30|10|40|
|Mujer|15|25|40|
|Total|45|35|80|

### Paso 3. Calcular las frecuencias esperadas

Aplicamos:

$$  
E_{ij}=\frac{(\text{Total fila})\cdot(\text{Total columna})}{n}  
$$

Primera celda:

$$  
E_{11}=\frac{40\cdot45}{80}=22,5  
$$

Segunda celda:

$$  
E_{12}=\frac{40\cdot35}{80}=17,5  
$$

Tercera celda:

$$  
E_{21}=\frac{40\cdot45}{80}=22,5  
$$

Cuarta celda:

$$  
E_{22}=\frac{40\cdot35}{80}=17,5  
$$

**Tabla de frecuencias esperadas:**

||Sol|Lluvia|Total|
|---|---|---|---|
|Hombre|22,5|17,5|40|
|Mujer|22,5|17,5|40|
|Total|45|35|80|

### Paso 4. Calcular Chi-cuadrado

$$  
\chi^2=\sum\frac{(O-E)^2}{E}  
$$

|Categoría|O|E|(O-E)²/E|
|---|---|---|---|
|Hombre - Sol|30|22,5|2,50|
|Hombre - Lluvia|10|17,5|3,21|
|Mujer - Sol|15|22,5|2,50|
|Mujer - Lluvia|25|17,5|3,21|

Sumamos:

$$  
\chi^2=2,50+3,21+2,50+3,21  
$$

$$  
\boxed{\chi^2\approx11,43}  
$$

### Paso 5. Calcular grados de libertad

La tabla tiene:

- 2 filas.
    
- 2 columnas.
    

$$  
gl=(2-1)(2-1)=1  
$$

### Paso 6. Obtener el valor crítico

Para:

$$  
\alpha=0,05  
$$

$$  
gl=1  
$$

De la tabla Chi-cuadrado:

$$  
\chi^2_{\text{crítico}}=3,841  
$$

### Paso 7. Comparar

$$  
11,43>3,841  
$$

El estadístico calculado supera el valor crítico.

**Se rechaza H₀.**

### Conclusión

Con un nivel de significación del 5%, existe evidencia estadística suficiente para afirmar que el género y la preferencia por el sol o la lluvia están relacionados en la población estudiada.

Esto significa que las variables **no son estadísticamente independientes**.

---

# Prueba de Homogeneidad

## Objetivo

> [!definition] Definición  
> La prueba de homogeneidad permite determinar si **dos o más poblaciones tienen la misma distribución de una variable categórica**.

Se utiliza cuando queremos comparar distintos grupos o poblaciones.

Por ejemplo:

- ¿Dos máquinas producen la misma proporción de piezas defectuosas?
    
- ¿Tres ciudades presentan las mismas preferencias de transporte?
    
- ¿Dos operadores tienen la misma distribución de productos defectuosos y no defectuosos?
    
- ¿Las preferencias electorales son iguales en distintos grupos ocupacionales?
    

**Idea principal:**

Se busca determinar si las diferencias observadas entre los grupos pueden explicarse por la variabilidad muestral o si existe evidencia de diferencias entre sus distribuciones.

---

## Diferencia entre Independencia y Homogeneidad

Aunque ambas pruebas utilizan el mismo estadístico Chi-cuadrado, **no responden exactamente a la misma pregunta**.

|Característica|Independencia|Homogeneidad|
|---|---|---|
|Objetivo|Verificar si dos variables están relacionadas|Verificar si varias poblaciones tienen la misma distribución|
|Qué se compara|Dos variables categóricas|Una variable categórica entre distintos grupos|
|Muestra|Generalmente una muestra clasificada por dos variables|Generalmente muestras de diferentes poblaciones|
|H₀|Las variables son independientes|Las distribuciones son iguales|
|H₁|Las variables están relacionadas|Alguna distribución es diferente|
|Estadístico|Chi-cuadrado|Chi-cuadrado|
|Grados de libertad|(r-1)(c-1)|(r-1)(c-1)|

> [!tip] ¿Cómo diferenciarlas en un ejercicio?
> 
> - **Independencia:** ¿Existe relación entre dos variables?
>     
> - **Homogeneidad:** ¿Distintos grupos presentan la misma distribución?
>     
> 
> La principal diferencia se encuentra en el planteo del problema y en cómo fueron obtenidas las muestras.

---

## Hipótesis de Homogeneidad

- **H₀:** Todas las poblaciones tienen la misma distribución de la variable.
    
- **H₁:** Al menos una población presenta una distribución diferente.
    

Por ejemplo, para dos máquinas:

- H₀: Las dos máquinas tienen la misma distribución de productos defectuosos y no defectuosos.
    
- H₁: Las distribuciones de ambas máquinas son diferentes.
    

---

## Estadístico Chi-cuadrado

Se utiliza la misma fórmula que en la prueba de independencia:

$$  
\boxed{\chi^2=\sum_{i=1}^{r}\sum_{j=1}^{c}\frac{(O_{ij}-E_{ij})^2}{E_{ij}}}  
$$

Las frecuencias esperadas se calculan mediante:

$$  
\boxed{E_{ij}=\frac{(\text{Total fila }i)\cdot(\text{Total columna }j)}{n}}  
$$

Los grados de libertad son:

$$  
\boxed{gl=(r-1)(c-1)}  
$$

La prueba también es unilateral derecha.

### Regla de decisión

$$  
\chi^2_{\text{calculado}}>\chi^2_{\text{crítico}}  
$$

En ese caso, se rechaza H₀ y se concluye que existe evidencia de diferencias entre las distribuciones de los grupos.

---

## Ejemplo: Comparación de dos operadores

Se desea comprobar si dos operadores de una fábrica tienen la misma distribución de productos defectuosos y no defectuosos.

Se registran los resultados:

|Resultado|Operador A|Operador B|Total|
|---|---|---|---|
|Defectuosos|16|17|33|
|No defectuosos|551|416|967|
|Total|567|433|1000|

### Paso 1. Plantear las hipótesis

- H₀: Ambos operadores tienen la misma distribución de productos defectuosos y no defectuosos.
    
- H₁: Las distribuciones son diferentes.
    

Se utiliza:

$$  
\alpha=0,05  
$$

### Paso 2. Calcular las frecuencias esperadas

Para los productos defectuosos del operador A:

$$  
E_{11}=\frac{33\cdot567}{1000}=18,711  
$$

Para los productos defectuosos del operador B:

$$  
E_{12}=\frac{33\cdot433}{1000}=14,289  
$$

Para los productos no defectuosos del operador A:

$$  
E_{21}=\frac{967\cdot567}{1000}=548,289  
$$

Para los productos no defectuosos del operador B:

$$  
E_{22}=\frac{967\cdot433}{1000}=418,711  
$$

**Tabla de frecuencias esperadas:**

|Resultado|Operador A|Operador B|
|---|---|---|
|Defectuosos|18,711|14,289|
|No defectuosos|548,289|418,711|

### Paso 3. Calcular el estadístico

Aplicamos:

$$  
\chi^2=\sum\frac{(O-E)^2}{E}  
$$

El resultado es aproximadamente:

$$  
\boxed{\chi^2=0,94}  
$$

### Paso 4. Calcular grados de libertad

$$  
gl=(2-1)(2-1)=1  
$$

### Paso 5. Obtener el valor crítico

Para $\alpha=0,05$ y un grado de libertad:

$$  
\chi^2_{\text{crítico}}=3,841  
$$

### Paso 6. Comparar

$$  
0,94<3,841  
$$

**No se rechaza H₀.**

### Conclusión

Con un nivel de significación del 5%, no existe evidencia estadística suficiente para afirmar que los operadores presentan distintas distribuciones de productos defectuosos y no defectuosos.

Por lo tanto, los resultados son compatibles con la hipótesis de homogeneidad.

---

# Resumen General

## Fórmulas principales

|Concepto|Fórmula|
|---|---|
|Chi-cuadrado|$\chi^2=\sum\sum\frac{(O-E)^2}{E}$|
|Frecuencia esperada|$E_{ij}=\frac{(\text{Total fila})(\text{Total columna})}{n}$|
|Grados de libertad|$gl=(r-1)(c-1)$|
|Región de rechazo|$\chi^2_{\text{calc}}>\chi^2_{\text{crítico}}$|

---

## ¿Cómo reconocer qué prueba utilizar?

|Lo que plantea el ejercicio|Prueba|
|---|---|
|¿Existe relación entre género y preferencias?|Independencia|
|¿La elección de una marca depende de la edad?|Independencia|
|¿El tipo de defecto depende de la máquina utilizada?|Independencia, si se analiza una muestra conjunta|
|¿Dos operadores tienen el mismo desempeño?|Homogeneidad|
|¿Tres poblaciones tienen las mismas preferencias?|Homogeneidad|
|¿Distintas ciudades presentan la misma distribución de respuestas?|Homogeneidad|
|¿Los datos siguen una distribución Normal?|Bondad de ajuste|
|¿Las frecuencias se ajustan a una Poisson?|Bondad de ajuste|

---

## Procedimiento común para Independencia y Homogeneidad

1. **Identificar qué se quiere comprobar:** relación entre variables o comparación de poblaciones.
    
2. **Plantear H₀ y H₁.**
    
3. **Establecer el nivel de significación** $\alpha$.
    
4. **Construir la tabla de frecuencias observadas.**
    
5. **Calcular las frecuencias esperadas.**
    
6. **Verificar las condiciones de aplicación.**
    
7. **Calcular el estadístico Chi-cuadrado.**
    
8. **Calcular los grados de libertad.**
    
9. **Buscar el valor crítico y comparar.**
    
10. **Redactar la conclusión** en términos del problema.
    

> [!tip] Regla para el parcial  
> Si el problema presenta una tabla de doble entrada y pregunta si dos variables están relacionadas o si varios grupos tienen la misma distribución:
> 
> 1. Calculá los totales de filas y columnas.
>     
> 2. Obtené las frecuencias esperadas.
>     
> 3. Calculá Chi-cuadrado.
>     
> 4. Calculá los grados de libertad.
>     
> 5. Compará con el valor crítico.
>     
> 6. Rechazá o no rechaces H₀.
>     
> 
> **Recordá:** En ambas pruebas se utilizan las mismas fórmulas. Lo que cambia principalmente es la pregunta estadística y el diseño de muestreo.

---

## Enlaces Relacionados

- [[06-Pruebas-de-Hipotesis/06-Bondad-de-Ajuste]] - Bondad de ajuste
    
- [[06-Pruebas-de-Hipotesis/01-Conceptos-y-Procedimiento]] - Conceptos
    
- [[00-MOC-Probabilidad-y-Estadistica]] - Volver al MOC