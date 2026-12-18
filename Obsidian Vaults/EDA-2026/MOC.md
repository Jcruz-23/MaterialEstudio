---
title: "Mapa de Contenido - Estructuras de Datos y Algoritmos"
date: 2026-03-24
type: moc
status: active
subject: "Estructuras de Datos y Algoritmos"
career: "Ingeniería en Informática"
institute: "IUA"
year: 2026
docente: "Ing. Alejandro Silvestre"
tags:
  - MOC
  - EDA
  - ingenieria
  - IUA
  - 2026
aliases:
  - "EDA MOC"
  - "Mapa EDA"
---

# Mapa de Contenido — Estructuras de Datos y Algoritmos 2026

> [!info] Información de la Materia
> **Ingeniería en Informática — IUA — 2026**
> Docente: Ing. Alejandro Silvestre

---

## Parte I: Fundamentos y Entorno de Desarrollo

| Clase | Tema | Archivo |
|-------|------|---------|
| 1 | Filosofía de la Materia | [[01-Filosofia-de-la-Materia]] |
| 2 | Entorno Java (JDK/JRE/JVM) y VS Code | [[02-Entorno-Java]] |
| 3 | Control de Versiones con Git, GitHub y GitFlow | [[03-Control-de-Versiones-Git]] |
| 4 | Desarrollo Colaborativo Asistido por Agentes de IA | [[04-Desarrollo-Colaborativo-IA]] |

---

## Parte II: Pensamiento Recursivo y Análisis Asintótico

| Clase | Tema | Archivo |
|-------|------|---------|
| 5 | Recursividad y su Mecanismo de Pila | [[05-Recursividad]] |
| 6 | Análisis de Algoritmos e Introducción a Big O | [[06-Analisis-Algoritmos-BigO]] |

---

## Parte III: Estructuras de Datos Lineales y ADTs

| Clase | Tema | Archivo |
|-------|------|---------|
| 7 | Pilas y Colas con Arreglos Estáticos y Cola Circular | [[07-Pilas-Colas-Arreglos]] |
| 8 | Listas Enlazadas Simples y la Memoria Flexible | [[08-Listas-Enlazadas-Simples]] |
| 9 | Pilas y Colas Enlazadas y Listas Dobles | [[09-Pilas-Colas-Enlazadas-Listas-Dobles]] |

---

## Parte IV: Estructuras Jerárquicas y Ordenamiento

| Clase | Tema | Archivo |
|-------|------|---------|
| 10 | Algoritmos de Ordenamiento (Simples y Avanzados) | [[10-Algoritmos-Ordenamiento]] |
| 11 | Árboles Binarios Generales y Recorridos DFS/BFS | [[11-Arboles-Binarios-Recorridos]] |
| 12 | Árboles Binarios de Búsqueda (BST) y Operaciones | [[12-BST-Operaciones]] |

---

## Temas Adicionales

| Tema | Archivo |
|------|---------|
| Tablas Hash | [[Tablas-Hash]] |
| Grafos | [[Grafos]] |
| Heap | [[Heap]] |
| Árboles AVL | [[AVL]] |
| Trie | [[Trie]] |

---

## Ejercicios y Práctica

| Categoría | Archivo |
|-----------|---------|
| Ejercicios Fundamentos | [[Ejercicios-Fundamentos]] |
| Ejercicios Recursividad | [[Ejercicios-Recursividad]] |
| Ejercicios Lineales | [[Ejercicios-Lineales]] |
| Ejercicios Ordenamiento | [[Ejercicios-Ordenamiento]] |
| Ejercicios Árboles | [[Ejercicios-Arboles]] |

---

## Evaluaciones

| Recurso | Archivo |
|---------|---------|
| Banco de Preguntas | [[Banco-Preguntas]] |

---

## Diagrama de Dependencias

```mermaid
graph TD
    A[Fundamentos] --> B[Recursividad]
    B --> C[Big O]
    C --> D[Lineales]
    D --> E[Ordenamiento]
    D --> F[Árboles]
    E --> G[BST]
    F --> G
    G --> H[Hash / Grafos / Heap]
```
