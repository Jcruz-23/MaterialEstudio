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
  - "Pruebas de Hipótesis"
  - "Hipótesis Estadística"
---

# Conceptos y Procedimiento

> [!info] Fuentes
> - [[90-Recursos-Generales/Probabilidad y estadistica para ingenieros.pdf#page=319|Walpole p.319-330]] — Secciones 10.1-10.3: Hipótesis estadísticas, prueba, valores P
> - [[90-Recursos-Generales/Walpole-Referencias|Referencias Walpole]]
> - Clase IUA: ingenierìa IUA PRUEBA HIPOTESIS SOBRE PARÁMETROS.pptx(2).pdf

---

## Definiciones

> [!definition] Hipótesis Estadística
> Proposición sobre una característica poblacional.

| Tipo | Descripción | Notación | ¿Qué representa? |
|------|-------------|----------|-------------------|
| **H₀ (Nula)** | Valor conocido, status quo, siempre tiene "=" | H₀: μ = μ₀ | Lo que se asume verdadero hasta demostrar lo contrario |
| **H₁ (Alternativa)** | Lo que se quiere probar, nunca tiene "=" | H₁: μ > μ₀ | Lo que sospechás que es cierto |

> [!important] Regla para armar hipótesis
> - **H₀** siempre tiene **igualdad** (=, ≤, o ≥)
> - **H₁** **nunca** tiene igualdad (<, >, o ≠)
> - Lo que querés probar va en **H₁**

---

## Procedimiento

```
1. Plantear H₀ y H₁
2. Seleccionar nivel de significancia α
3. Calcular estadístico de prueba
4. Determinar región crítica o p-valor
5. Decidir: rechazar o no rechazar H₀
```

### Paso a paso en detalle:

**Paso 1:** Definir H₀ y H₁ según el problema

**Paso 2:** Calcular el estadístico de prueba (Z, t, χ², o F según el caso)

**Paso 3:** Elegir significacion α  (típicamente 0.05, 0.01, o 0.10)
- α = 0.05 → 5% de riesgo de rechazar H₀ siendo verdadera
- α = 0.01 → 1% de riesgo (más estricto)

**Paso 4a (Región crítica):** Comparar el estadístico con el valor crítico
**Paso 4b (p-valor):** Calcular la probabilidad de obtener un resultado igual o más extremo

**Paso 5:** 
- Si el estadístico cae en la región crítica → **rechazar H₀**
- Si el p-valor ≤ α → **rechazar H₀**
- Si no → **no rechazar H₀** (nunca "aceptar H₀")

---

## Tipos de Prueba

| Tipo | H₁ | Región crítica | Ejemplo |
|------|-----|----------------|---------|
| **Bilateral** | μ ≠ μ₀ | Z > z_{α/2} o Z < -z_{α/2} | ¿Cambió la media? |
| **Unilateral derecha** | μ > μ₀ | Z > z_α | ¿Aumentó la media? |
| **Unilateral izquierda** | μ < μ₀ | Z < -z_α | ¿Disminuyó la media? |

> [!tip] ¿Cómo elegir bilateral vs unilateral?
> Si la pregunta es "¿cambió?" → bilateral
> Si la pregunta es "¿aumentó?" o "¿disminuyó?" → unilateral

---

## Ejemplo Resuelto (Clase IUA)

> [!example] Galletas "Cookies"
> Se sospecha que las bolsas tienen > 368g.
>
> **Datos:** x̄ = 372.5, σ = 15, n = 25
>
> **Hipótesis:**
> H₀: μ = 368
> H₁: μ > 368 (unilateral derecha)
>
> **Estadístico:**
> Z = (372.5 - 368)/(15/√25) = 4.5/3 = 1.5
>
> **Decisión:** Si α = 0.05, z₀.₀₅ = 1.645
> Como 1.5 < 1.645, **no se rechaza H₀**
>
> **Conclusión:** No hay evidencia suficiente para afirmar que las bolsas pesan más de 368g.

---

## Errores Tipo I y II

| Error       | Descripción                  | Probabilidad | Ejemplo                                                 |
| ----------- | ---------------------------- | ------------ | ------------------------------------------------------- |
| **Tipo I**  | Rechazar H₀ siendo verdadera | α            | Decir que el medicamento funciona cuando no funciona    |
| **Tipo II** | No rechazar H₀ siendo falsa  | β            | Decir que el medicamento no funciona cuando sí funciona |

> [!warning] Confusión común
> - **No rechazar H₀** ≠ Aceptar H₀. Solo significa que no hay evidencia suficiente para rechazar.
> - **Rechazar H₀** ≠ H₀ es falsa. Significa que la evidencia es fuerte en contra de H₀.

### Relación entre α y β

- Si **bajás** α (menos falsos positivos), **sube** β (más falsos negativos)
- Para reducir **ambos**, aumentá n (más datos)

---

## Ejemplo Resuelto 2

> [!example] Peso promedio de harina
> Un fabricante dice que sus bolsas pesan 500g. Se sospecha que pesan menos.
>
> **Datos:** x̄ = 495, s = 10, n = 16, α = 0.01
>
> **Hipótesis:**
> H₀: μ = 500
> H₁: μ < 500 (unilateral izquierda)
>
> **Estadístico:** σ desconocida, n < 30 → usar t
> t = (495 - 500)/(10/√16) = -5/2.5 = -2.0
>
> **Valor crítico:** t₀.₀₁,₁₅ = 2.602 (izquierda: -2.602)
>
> **Decisión:** -2.0 > -2.602 → **no se rechaza H₀**
>
> **Conclusión:** A α=0.01, no hay evidencia suficiente de que las bolsas pesen menos de 500g.

---

## Resumen: ¿Qué distribución usar?

```mermaid
graph TD
    P["¿Qué parámetro testeás?"] --> M{"Media μ?"}
    M -->|"σ conocida o n≥30"| Z["Usar Z"]
    M -->|"σ desconocida y n<30"| T["Usar t de Student"]
    P --> V{"Varianza σ²?"}
    V --> X["Usar χ²"]
    P --> F{"Dos varianzas?"}
    F --> FS["Usar F de Snedecor"]
    P --> PR{"Proporción p?"}
    PR --> ZP["Usar Z"]
```

---

## Enlaces Relacionados

- [[06-Pruebas-de-Hipotesis/02-Errores-y-Potencia]] - Errores y potencia
- [[06-Pruebas-de-Hipotesis/03-Prueba-de-Media]] - Prueba de media
- [[00-MOC-Probabilidad-y-Estadistica]] - Volver al MOC