---
title: "Ejercicios - Fundamentos"
date: 2026-03-24
type: ejercicios
status: active
subject: "Estructuras de Datos y Algoritmos"
difficulty: "varias"
tags:
  - ejercicios
  - fundamentos
  - java
  - git
  - IA
  - EDA
aliases:
  - "Ejercicios Fundamentos"
---

# Ejercicios - Fundamentos

> [!abstract] Sinopsis
> Ejercicios de práctica para consolidar los conceptos de la Parte I: filosofía de la materia, entorno Java, control de versiones y desarrollo asistido por IA.

---

## Nivel Básico

### Ejercicio 1: Configuración del Entorno
**Objetivo**: Verificar la instalación correcta de JDK y VS Code.

**Instrucciones**:
1. Verificar la versión de Java: `java -version`
2. Verificar `javac`: `javac -version`
3. Crear un archivo `InfoSistema.java` que muestre:
   - Versión de Java
   - Nombre del SO
   - Arquitectura del procesador
   - Memoria disponible

```java
public class InfoSistema {
    public static void main(String[] args) {
        System.out.println("Java: " + System.getProperty("java.version"));
        System.out.println("SO: " + System.getProperty("os.name"));
        System.out.println("Arquitectura: " + System.getProperty("os.arch"));
        Runtime runtime = Runtime.getRuntime();
        System.out.println("Memoria libre: " + runtime.freeMemory() / 1024 / 1024 + " MB");
        System.out.println("Memoria total: " + runtime.totalMemory() / 1024 / 1024 + " MB");
    }
}
```

---

### Ejercicio 2: Git Básico
**Objetivo**: Practicar el flujo básico de Git.

**Instrucciones**:
1. Crear un repositorio local
2. Crear un archivo `HolaGit.java`
3. Hacer commit con mensaje descriptivo
4. Crear una rama `feature/saludo`
5. Hacer merge a `main`

---

### Ejercicio 3: Estructura de un Programa Java
**Objetivo**: Familiarizarse con la estructura de un programa Java.

**Instrucciones**:
Crear un programa que:
1. Declare variables de diferentes tipos (int, double, String, boolean)
2. Use operadores aritméticos y lógicos
3. Implemente un switch case
4. Use un bucle for y while

---

## Nivel Intermedio

### Ejercicio 4: Análisis de Código
**Objetivo**: Analizar la complejidad de código existente.

**Instrucciones**:
Analizar la complejidad temporal y espacial de:

```java
// Código A
public static int suma(int n) {
    int suma = 0;
    for (int i = 1; i <= n; i++) {
        suma += i;
    }
    return suma;
}

// Código B
public static int busqueda(int[] arr, int objetivo) {
    for (int i = 0; i < arr.length; i++) {
        if (arr[i] == objetivo) return i;
    }
    return -1;
}
```

**Respuestas esperadas**:
- Código A: O(n) temporal, O(1) espacial
- Código B: O(n) temporal, O(1) espacial

---

### Ejercicio 5: Desarrollo con IA
**Objetivo**: Practicar el uso efectivo de herramientas de IA.

**Instrucciones**:
1. Pedir a una IA que implemente una función de Fibonacci
2. Analizar si la implementación es correcta
3. Identificar posibles mejoras
4. Refactorizar el código

---

## Nivel Avanzado

### Ejercicio 6: Comparación de Algoritmos
**Objetivo**: Comparar el rendimiento de diferentes implementaciones.

**Instrucciones**:
1. Implementar dos versiones de una función que suma los primeros N números naturales:
   - Versión iterativa
   - Versión recursiva
2. Medir tiempos para N = 1000, 10000, 100000
3. Graficar los resultados
4. Analizar las diferencias

---

## Soluciones

> [!tip] Verificación
> Para cada ejercicio, verificar:
> 1. ¿El código compila sin errores?
> 2. ¿Los resultados son correctos?
> 3. ¿La complejidad es la esperada?
> 4. ¿El código es legible y está documentado?

---

## Referencias

- Sedgewick, R., & Wayne, K. (2011). *Algorithms*.
- Oracle Java Tutorials: https://docs.oracle.com/javase/tutorial/
- Git Documentation: https://git-scm.com/doc

---
