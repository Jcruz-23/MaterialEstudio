---
tags:
  - probabilidad_estadistica
  - tipo/ejercicios
  - unidad/3
  - materia/probabilidad
date: 2026-09-11
status: activo
tipo: ejercicios
aliases:
  - "Ejercicios Modelos de Probabilidad"
  - "Ejercicios Binomial Poisson Normal"
fuente: "Guía PyES 2026 FCEFyN-UNC"
---

# Ejercicios - Unidad 3: Modelos de Probabilidades

> [!info] Fuente
> Guía de Estudio 2026, FCEFyN - Universidad Nacional de Córdoba.

---

## Ejercicio 1
El **15%** de las llantas que produce una fábrica resultan con defectos. Si de la producción se forma un lote de **diez unidades** seleccionadas al azar. Encontrar respuestas a las siguientes cuestiones:
- a) ¿Cuál es la **variable de interés**?
- b) ¿Puede ser representada mediante el modelo **Binomial**? Justifique su respuesta.
- c) Indicar a qué se considera "**éxito**" y cuál es su pro babilidad.
- d) Calcular la probabilidad de que:
  - Haya **exactamente dos** llantas defectuosas
  - **Ninguna** esté defectuosa
  - Haya **más de 2** defectuosas
- e) Determinar la **media** y el **desvío estándar** de la variable.
- f) Analizar si la **asimetría** es positiva o negativa.

**Tags:** `#binomial` `#parametros` `#esperanza` `#varianza`

---

## Ejercicio 2
Un examen del tipo "**múltiple choice**" consta de **10 preguntas** y para aprobar, son necesarias como mínimo **6 respuestas correctas**.
- a) Si cada una de las preguntas tiene **2 respuestas posibles**, averiguar la probabilidad de aprobar el examen **sólo por azar**.
- b) Si el número de respuestas posibles para cada pregunta se eleva a **4**, ¿cuál sería ahora la probabilidad de aprobar **por azar**?

**Tags:** `#binomial` `#probabilidad-exito`

---

## Ejercicio 3
Se sabe que un **20%** de las bujías producidas por una empresa presentan defectos. Si se tiene un lote de **15 bujías**, calcule la probabilidad de que en un lote haya **a lo sumo 3** bujías defectuosas. Además, cuál será el **número esperado** de bujías con defecto si se tiene un lote de **100 bujías**. Recuerde especificar cuál es la variable en estudio y qué modelo usa para realizar los cálculos.

**Tags:** `#binomial` `#acumulada`

---

## Ejercicio 4
Un ingeniero que trabaja en el departamento de control de calidad de una empresa eléctrica, inspecciona una muestra al azar de **10 alternadores** de un lote. Si el **20%** de los alternadores del lote están defectuosos.

Especificar cuál es la variable en estudio y qué modelo usa para realizar los cálculos y responda ¿Cuál es la probabilidad de que, en la muestra:
- a) **ninguno** esté defectuoso?
- b) **al menos dos** salgan defectuosos?
- c) **tres o más** estén con defectos?
- d) **a lo sumo tres** estén con defectos?

**Tags:** `#binomial` `#acumulada`

---

## Ejercicio 5
Una aerolínea ha desarrollado un plan para un club de viajeros ejecutivos sobre la premisa de que **10%** de sus clientes actuales calificarían para membresía.
- a) Suponiendo la validez de esa premisa, entre **25 clientes** actuales seleccionados al azar, ¿cuál es la probabilidad de que entre **2 y 4** (inclusive) califiquen para membresía?
- b) De nuevo suponiendo la validez de la premisa, ¿cuál es el **número esperado** de clientes que califican y la **desviación estándar** del número que califica en una muestra aleatoria de **100 clientes** actuales?

**Tags:** `#binomial` `#esperanza` `#desviacion`

---

## Ejercicio 6
En un precinto policial, se estudian las **llamadas recibidas por hora** y se tienen los siguientes datos promedios:
- Promedio por hora: **180 llamadas**
- Promedio por minuto: **3 llamadas**
- Promedio por segundo: **1/20 llamadas**

- a) Establecer qué tipo de variable se estudia, qué mide y cuál es su **recorrido**.
- b) Proponer un **modelo de probabilidades** que permita representar esta variable. Justificar detalladamente la elección.
- c) Proponer valores adecuados para los **parámetros** del modelo.
- d) Determinar la probabilidad que se reciban **exactamente 2 llamadas** en 1 minuto.
- e) Determinar la probabilidad que se reciban **más de 2 llamadas** en un minuto.
- f) Hallar **E(X)** y **V(X)**.
- g) Determinar la probabilidad que se reciban **exactamente 2 llamadas** en 4 minutos.

**Tags:** `#poisson` `#parametros` `#esperanza` `#varianza`

---

## Ejercicio 7
Una máquina sufre, en promedio, **3 desperfectos por mes** que obligan a su detención para realizar reparaciones.

- a) Especificar cuál es la variable en estudio y proponer un **modelo de probabilidades** que permita representarla. Justifique claramente su elección.
- Calcular:
- b) La probabilidad de que durante un mes cualquiera **no sufra ninguna detención**.
- c) La probabilidad de que durante un mes cualquiera sufra **al menos una detención**.
- d) La probabilidad de que durante un mes cualquiera sufra **entre 1 y 3 detenciones** (ambos valores incluidos).
- e) La probabilidad de que en **dos meses** sufra **5 detenciones**.

**Tags:** `#poisson` `#acumulada`

---

## Ejercicio 8
En una empresa electrónica se observa que el número de componentes que fallan antes de cumplir **100 horas** de funcionamiento es una variable aleatoria de **Poisson**. Si el número promedio de estos fallos es **ocho**:
- a) ¿cuál es la probabilidad de que falle **un componente** en 25 horas?
- b) ¿cuál es la probabilidad de que fallen **no más de dos componentes** en 50 horas?
- c) ¿cuál es la probabilidad de que fallen **por lo menos diez** en 125 horas?

Nota: Especificar cuál es la variable en estudio en cada ítem.

**Tags:** `#poisson` `#acumulada`

---

## Ejercicio 9
El número de personas que llegan para ser tratadas en una sala de urgencias puede ser modelado mediante un **proceso de Poisson** con parámetro de razón de **cinco por hora**.
- a) ¿Cuál es la probabilidad de que ocurran **exactamente cuatro arribos** en una hora particular?
- b) ¿Cuál es la probabilidad de que **por lo menos cuatro personas** arriben durante una hora particular?
- c) ¿Cuántas personas espera que arriben durante un período de **45 minutos**?

**Tags:** `#poisson` `#acumulada` `#esperanza`

---

## Ejercicio 10
En un proceso productivo se produce un **1%** de piezas no conformes. Si se arman lotes de **250 piezas**, calcular la probabilidad de que **ninguna pieza sea no conforme**, de la siguiente manera:
- a) Empleando la distribución **Binomial**.
- b) Usando la **aproximación de Poisson** a la Binomial.

**Tags:** `#binomial` `#poisson` `#aproximacion`

---

## Ejercicio 11
En un Laboratorio se controla un espesante celulósico para ello, se prepara una solución al 1% del espesante en agua y se le agregan unas gotas de amoníaco ya que su pH óptimo es mayor a 8. Luego se procede a medir su viscosidad en un roto-viscosímetro, la cual tiene distribución **Normal** con una media de **20 poises** y un desvío de **2 poises**. No se aprueba el espesante celulósico si su viscosidad es inferior a **18 poises** o superior a **22 poises** ya que no cumpliría con los parámetros considerados aceptables. Determine la **probabilidad de aceptar** el espesante.

**Tags:** `#normal` `#estandarizacion` `#z-score`

---

## Ejercicio 12
Se regula una máquina despachadora de refrescos para que el contenido de cada vaso tenga distribución **Normal** con media **200 ml** y con un desvío de **15 ml**. Determinar:
- a) ¿Qué proporción de vasos tendrán **más de 224 ml**?
- b) ¿Qué proporción de vasos tendrán **más de 195 ml**?
- c) ¿Cuál es la probabilidad de que un vaso contenga **entre 191 y 215 ml**?
- d) ¿Cuál es la probabilidad de que un vaso contenga **entre 180 y 195 ml**?
- e) Si se utilizan vasos de **230 ml**, ¿cuántos vasos se derramarán en los próximos **1000 despachos**?
- f) Determinar un contenido **x1** tal que el **80%** de los vasos contengan más de esa cantidad.
- g) Determinar un contenido **x2** tal que el **99%** de los vasos contengan menos de esa cantidad.
- h) Determinemos dos valores de contenido **x1** y **x2** (simétricos respecto a la media) tal que el **95%** de los vasos están comprendidos entre esos extremos.

**Tags:** `#normal` `#estandarizacion` `#percentiles`

---

## Ejercicio 13
Se estudia una máquina que llena bolsas de cemento y para ello se define la variable aleatoria **X: contenido de una bolsa**. Sabiendo que X tiene distribución **Normal**, con media **50 Kg** y desvío **0.5 Kg**. Determinar:
- a) La probabilidad de que una bolsa contenga **menos de 51 Kg**.
- b) La probabilidad de que una bolsa contenga **más de 51 Kg**.
- c) La probabilidad de que una bolsa contenga **entre 49.25 y 49.75 Kg**.
- d) La probabilidad de que una bolsa contenga **entre 49 y 51 Kg**.
- e) Si un **20%** de las bolsas contienen más de **x1 Kg**, hallar el valor de **x1**.
- f) Calcular los contenidos **x2** y **x3**, valores simétricos con respecto a la media que encierran un **50%** de la distribución.
- g) Al controlar el llenado, se planea desechar todas las bolsas que contengan **más de 51 Kg** o **menos de 49 Kg**. Calcular:
  - g1). La probabilidad de que **3 bolsas fabricadas sucesivamente** (de manera independiente) deban ser desechadas en el control de llenado.
  - g2). La probabilidad de que en un lote de **15 bolsas** a las que se les va a controlar el llenado, **3 deban ser desechadas**.

**Tags:** `#normal` `#binomial` `#estandarizacion`

---

## Ejercicio 14
El tiempo que insume el armado de una componente de una aeronave tiene distribución **Normal**, con una media de **180 minutos** y un desvío de **15 minutos**. Calcular la probabilidad de que el armado de **3 componentes** de ese tipo demande **más de 8 hrs** de trabajo.

**Tags:** `#normal` `#suma-variables` `#propiedad-reproductiva`

---

## Ejercicio 15
Un examen consta de **3 ejercicios**. Se estima que los tiempos (en minutos) que necesita un alumno para resolver los tres ejercicios son **independientes** y siguen respectivamente las siguientes distribuciones: **N(40, 10²)**, **N(50, 20²)** y **N(60, 20²)**. Si considera la variable **Tiempo Total** para realizar el examen, señale:
- a) ¿cuál será la **distribución** de dicha variable?
- b) ¿cuál será el valor de la **media** y de la **varianza**?
- c) ¿cuál será la probabilidad de que el tiempo total para realizar el examen **supere los 120 minutos**?

Explique claramente el o los conceptos en los que se basa para realizar este problema.

**Tags:** `#normal` `#propiedad-reproductiva` `#suma-variables`

---

## Ejercicio 16
Las botellas de aceite vegetal "**La huerta**" tienen un contenido medio de **1 litro** y una desviación estándar de **0,04 litros**. Para la distribución y venta, las botellas se acomodan en cajas de **49 botellas**.
- a) Defina la variable **X: contenido en litros de una caja** y determine su distribución de probabilidades, valor esperado y varianza. Justifique.
- b) Calcule la probabilidad que una caja contenga **más de 49,5 litros**.

Explique claramente el o los conceptos en los que se basa para realizar este problema.

**Tags:** `#normal` `#suma-variables` `#teorema-central`

---

## Ejercicio 17
Suponga que el peso de una bolsa de arena sigue una distribución **Normal** con media **49.5 kilos** y desviación estándar igual a los **1.8 kilos**. Si una camioneta que realiza fletes soporta un peso máximo de **14900 kilogramos** y se la carga con **300 bolsas de arena** del mismo tipo, ¿qué tan probable es que sólo se necesite **un viaje** para transportar las 300 bolsas? (Ayuda: considere la variable "Tiempo total" y analice la probabilidad que la camioneta soporte el peso de las 300 bolsas).

Explique claramente el o los conceptos en los que se basa para realizar este problema.

**Tags:** `#normal` `#suma-variables` `#teorema-central`

---

## Ejercicio 18
El embalaje de los extractores de aire E16 es un proceso totalmente automatizado. Se sabe que el tiempo (en minutos) que emplea una máquina para realizar el embalaje del producto tiene una distribución **Normal** con media **12** y varianza **4**. Suponga que la fábrica cuenta con **100 máquinas** del mismo tipo para realizar el embalaje. Hallar la probabilidad de que el tiempo total empleado para el embalaje de extractores **supere los 1175 minutos**.

Explicar claramente el o los conceptos en los que se basa para realizar este problema.

**Tags:** `#normal` `#suma-variables` `#teorema-central`

---

## Ejercicio 19
La variable **Distancia entre dos baches** en una ruta, tiene **Distribución Exponencial** con media **2 Km**. Determinar:
- a) La probabilidad que entre dos baches haya **menos de 1200 metros**.
- b) La probabilidad que entre dos baches haya **más de 1500 metros**.
- c) La distancia tal que el **80%** de las separaciones sean **mayores** que la misma.
- d) Si acabamos de pasar un bache, ¿cuál es la probabilidad de que hasta el próximo bache haya **exactamente 1300 metros**?
- e) Determinar la **mediana** de la distribución.

**Tags:** `#exponencial` `#parametros` `#memoria`

---

## Ejercicio 20
El Tiempo entre dos paradas consecutivas de una máquina tiene un promedio de **25 hrs**. Averiguar la probabilidad de que entre dos paradas consecutivas pasen **más de 32 hrs**.

**Tags:** `#exponencial` `#acumulada`

---

## Ejercicio 21
En una prueba de vibración, el tiempo de duración de un ensamble mecánico sigue una distribución **exponencial** de media **400 horas**.
- a) Determine la probabilidad de que el ensamble falle durante la prueba **antes de 100 horas**.
- b) Calcule también la probabilidad de que se produzca el fallo del ensamble **después de 800 horas**.

**Tags:** `#exponencial` `#acumulada`

---

## Ejercicio 22
El número promedio de recepción de solicitudes en una ventanilla de atención al cliente es de **tres al día**.
- a) ¿Cuál es la probabilidad de que el tiempo antes de recibir una solicitud **exceda cinco días**?
- b) ¿Cuál es la probabilidad de que el tiempo antes de recibir una solicitud sea **menor de diez días**?

Definir con claridad cuál es la variable.

**Tags:** `#exponencial` `#acumulada`

---

## Ejercicio 23
El tiempo de revisión del motor de un avión sigue aproximadamente una distribución **exponencial**, con media **22 minutos**.
- a) Hallar la probabilidad de que el tiempo de la revisión sea **menor de 10 minutos**.
- b) El costo de la revisión es de **$200** (en miles de pesos) por cada media hora o fracción. ¿Cuál es la probabilidad de que una revisión cueste **$400** (en miles de pesos)?
- c) Para efectuar una programación sobre las revisiones del motor, ¿cuánto tiempo se debe asignar a cada revisión para que la probabilidad de que cualquier tiempo de revisión mayor que el tiempo asignado sea solo de **0,1**?

**Tags:** `#exponencial` `#acumulada`

---

## Ejercicio 24
Una máquina consume aproximadamente **15 KW** por hora de energía, con un desvío de **1,2 KW**. Si se tienen **30 máquinas** de ese tipo operando:
- a) ¿Cuál será la **distribución del consumo total** de las 30 máquinas? ¿Cuál será la **media** y el **desvío** del consumo total?
- b) ¿Cuál es la probabilidad de que el consumo total **supere los 460 KW**?
- c) ¿Cuál es el consumo total que es superado sólo el **10%** de las veces?

**Tags:** `#normal` `#suma-variables` `#teorema-central`

---

## Ejercicio 25
Suponga que el **10%** de todos los ejes de acero producidos por cierto proceso están fuera de especificaciones, pero se pueden volver a trabajar (en lugar de tener que enviarlos a la chatarra). Considere una muestra aleatoria de **200 ejes** y denote por **X** el número entre ellos que estén fuera de especificaciones y se puedan volver a trabajar. ¿Cuál es la probabilidad (aproximada) de que X sea:
- a) **a lo sumo 30**?
- b) **menos de 30**?
- c) **entre 15 y 25** (inclusive)?

**Tags:** `#binomial` `#aproximacion-normal`

---

## Ejercicio 26
Se conoce que entre los alumnos del nivel secundario aproximadamente un **25%** son lectores habituales. Calcule la probabilidad de que en un grupo de **50 alumnos** haya **al menos 20** que sean lectores habituales.

**Tags:** `#binomial` `#aproximacion-normal`

---

## Ejercicio 27
A la central telefónica de una clínica, llegan en promedio **3 llamadas por minuto**. Determinar la probabilidad que en **dos horas** lleguen **al menos 350 llamadas**.

**Tags:** `#poisson` `#aproximacion-normal`

---

## Ejercicio 28
En cierta ciudad el número de multas por mal estacionamiento en cualquier día hábil tiene una distribución de **Poisson** con parámetro **λ = 50**. ¿Cuál es la probabilidad aproximada de que:
- a) entre **35 y 70 multas** se expidan en un día en particular?
- b) el número total de multas expedidas durante una semana de **5 días** sea entre **225 y 275**?

**Tags:** `#poisson` `#aproximacion-normal`

---

## Ejercicio 29
El tiempo de atención de un trámite, en una oficina pública, tiene distribución **Exponencial** con media **20 minutos**. Se entregan **25 turnos** a primera hora. Calcular la probabilidad que en las **8 horas** de trabajo se pueda atender a todos los interesados.

**Tags:** `#exponencial` `#normal` `#teorema-central`

---

## Ejercicio 30
Se sabe que, en una planta envasadora, el tiempo que se pierde semanalmente por paradas debido a roturas de la máquina selladora tiene una media de **12 horas** con un desvío de **1,3 horas**. Si la fábrica tiene **60 máquinas** de ese tipo que funcionan de manera independiente, ¿cuál es la probabilidad de que el tiempo total semanal que se pierde por paradas **no supere las 735 horas**? (Justifique claramente qué emplea en este caso para calcular la probabilidad pedida).

**Tags:** `#normal` `#suma-variables` `#teorema-central`

---

## Ejercicio 31
La cabina de un avión tiene **30 dispositivos electrónicos** E₁, E₂, ..., E₃₀, tan pronto como falla E₁ se activa E₂ y así sucesivamente. Suponga que el tiempo de falla de cualquier dispositivo electrónico Eᵢ es una v.a. distribuida **exponencialmente** con parámetro **λ = 0,1** por hora. Si **T** es el tiempo total de operación de los 30 dispositivos electrónicos, ¿cuál es la probabilidad de que **T supere las 350 horas**?

**Tags:** `#exponencial` `#gamma` `#suma-variables`

---

## Enlaces Relacionados
- [[00-Index-Ejercicios]]
- [[03-Modelos-de-Probabilidad/01-Binomial]]
- [[03-Modelos-de-Probabilidad/02-Poisson]]
- [[03-Modelos-de-Probabilidad/03-Exponencial]]
- [[03-Modelos-de-Probabilidad/04-Normal]]
- [[03-Modelos-de-Probabilidad/05-Aproximaciones-a-la-Normal]]
