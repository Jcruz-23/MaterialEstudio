---
title: "Clase 2: Entorno Java (JDK/JRE/JVM) y VS Code"
date: 2026-03-24
type: clase
status: active
clase: 2
parte: "I - Fundamentos"
subject: "Estructuras de Datos y Algoritmos"
tags:
  - clase
  - fundamentos
  - java
  - JDK
  - JVM
  - VSCode
  - configuracion
  - EDA
aliases:
  - "Entorno Java"
  - "Setup Java"
---

# Clase 2: Entorno Java (JDK/JRE/JVM) y VS Code

> [!abstract] Sinopsis
> Configuración completa del entorno de desarrollo para la materia. Se explica la arquitectura JDK/JRE/JVM, se instala y configura VS Code con extensiones esenciales, y se compila y ejecuta el primer programa.

---

## Objetivos de Aprendizaje

- Entender la arquitectura Java: JDK, JRE y JVM.
- Instalar y configurar JDK 21+ y VS Code.
- Compilar y ejecutar programas Java desde línea de comandos y desde el IDE.
- Configurar el proyecto con `javac` y `java`.

---

## Arquitectura Java

```mermaid
graph TD
    A[Código Fuente .java] -->|javac| B[Bytecode .class]
    B -->|java -jar| C[JVM]
    C --> D[JRE - Runtime Environment]
    D --> E[JDK - Development Kit]
    
    subgraph "Compile Time"
        A
        B
    end
    
    subgraph "Runtime"
        C
        D
    end
    
    subgraph "Development"
        E
    end
```

### Componentes

| Componente | Función | Contiene |
|------------|---------|----------|
| **JDK** | Kit de desarrollo completo | Compilador, depurador, JRE, bibliotecas |
| **JRE** | Entorno de ejecución | JVM + bibliotecas estándar |
| **JVM** | Máquina virtual | Ejecuta bytecode, gestiona memoria |

> [!tip] Punto clave
> `javac` compila `.java` → `.class` (bytecode)
> `java` ejecuta el bytecode en la JVM
> El bytecode es portátil: se ejecuta en cualquier sistema con JVM instalada.

---

## Configuración de VS Code

### Extensiones Necesarias

1. **Extension Pack for Java** (Microsoft)
   - Language Support for Java™
   - Debugger for Java
   - Test Runner for Java
   - Maven for Java
   - Project Manager for Java

2. **Extensiones complementarias recomendadas**
   - GitLens
   - Error Lens
   - Code Spell Checker

### Configuración de `settings.json`

```json
{
    "java.configuration.updateBuildConfiguration": "automatic",
    "java.compile.nullAnalysis.mode": "automatic",
    "editor.formatOnSave": true,
    "editor.fontSize": 14,
    "editor.tabSize": 4,
    "files.autoSave": "afterDelay",
    "java.jdt.ls.java.home": "/usr/lib/jvm/java-21-openjdk-amd64"
}
```

---

## Código de Ejemplo: Hola Mundo

```java
public class HolaMundo {
    public static void main(String[] args) {
        System.out.println("¡Hola, Estructuras de Datos!");
        System.out.println("Versión de Java: " + System.getProperty("java.version"));
        System.out.println("Sistema operativo: " + System.getProperty("os.name"));
    }
}
```

### Compilación y Ejecución

```bash
# Compilar
javac HolaMundo.java

# Ejecutar
java HolaMundo

# Salida esperada:
# ¡Hola, Estructuras de Datos!
# Versión de Java: 21.0.x
# Sistema operativo: Linux
```

---

## Complejidad

| Métrica | Valor |
|---------|-------|
| **Temporal** | O(1) — operaciones constantes |
| **Espacial** | O(1) — sin estructuras de datos adicionales |

---

## Errores Comunes

> [!warning] Errores frecuentes
> 1. **`ClassNotFoundException`**: Verificar que el nombre del archivo coincide con la clase pública.
> 2. **`JAVA_HOME` no configurado**: Configurar la variable de entorno en el SO.
> 3. **Confundir JRE con JDK**: Para desarrollar necesitás JDK, no solo JRE.
> 4. **Versión de Java desactualizada**: Usar JDK 21+ para soporte de records, sealed classes, etc.

---

## Ejercicios Propuestos

1. **Instalación**: Instalar JDK 21 y VS Code con las extensiones necesarias.
2. **Compilación manual**: Compilar y ejecutar `HolaMundo.java` desde la terminal.
3. **Exploración**: Modificar el programa para mostrar más información del sistema (java.home, os.arch, available processors).
4. **Documentación**: Crear un archivo README.md en tu proyecto con los pasos de instalación que seguiste.

---

## Referencias

- Oracle Java Documentation: https://docs.oracle.com/en/java/
- VS Code Java Extension Pack: https://marketplace.visualstudio.com/items?itemName=vscjava.vscode-java-pack
- OpenJDK: https://openjdk.org/

---
