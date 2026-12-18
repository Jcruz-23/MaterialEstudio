---
title: "Clase 3: Control de Versiones con Git, GitHub y GitFlow"
date: 2026-03-24
type: clase
status: active
clase: 3
parte: "I - Fundamentos"
subject: "Estructuras de Datos y Algoritmos"
tags:
  - clase
  - fundamentos
  - git
  - github
  - gitflow
  - control-versiones
  - EDA
aliases:
  - "Git EDA"
  - "Control de Versiones"
---

# Clase 3: Control de Versiones con Git, GitHub y GitFlow

> [!abstract] Sinopsis
> Se enseña el flujo de trabajo con Git para la gestión del código fuente de la materia, incluyendo ramas, commits, merge y la metodología GitFlow para desarrollo colaborativo.

---

## Objetivos de Aprendizaje

- Instalar y configurar Git.
- Comprender el modelo de ramas y el ciclo de vida de un commit.
- Dominar los comandos esenciales de Git.
- Aplicar GitFlow como metodología de ramas.
- Integrar Git con GitHub para trabajo colaborativo.

---

## Diagrama del Ciclo de Vida de Git

```mermaid
stateDiagram-v2
    [*] --> Modified
    Modified --> Staged: git add
    Staged --> Modified: git reset HEAD
    Staged --> Committed: git commit
    Committed --> Modified: git checkout
    Committed --> [*]: git push
```

---

## Comandos Esenciales

### Configuración Inicial

```bash
git config --global user.name "Tu Nombre"
git config --global user.email "tu@email.com"
git config --global core.editor "code --wait"
git config --global init.defaultBranch main
```

### Flujo Básico

```bash
# Inicializar repositorio
git init

# Ver estado
git status

# Agregar archivos
git add archivo.java
git add .

# Commit con mensaje descriptivo
git commit -m "feat: implementar clase Pila con arreglo"

# Push a GitHub
git push origin main
```

### GitFlow

```mermaid
graph LR
    A[main] -->|feature/| B[feature/nombre]
    B -->|merge| A
    A -->|hotfix/| C[hotfix/corregir]
    C -->|merge| A
    A -->|release/| D[release/1.0]
    D -->|merge| A
```

| Rama        | Propósito               | Naming                       |
| ----------- | ----------------------- | ---------------------------- |
| `main`      | Producción estable      | `main`                       |
| `develop`   | Integración de features | `develop`                    |
| `feature/*` | Nuevas funcionalidades  | `feature/nombre-descriptivo` |
| `release/*` | Preparar release        | `release/1.0.0`              |
| `hotfix/*`  | Corregir bugs urgentes  | `hotfix/bug-descripcion`     |

---

## Código de Ejemplo: `.gitignore` para Java

```gitignore
# Compiled class file
*.class

# Log file
*.log

# Package Files
*.jar
*.war
*.nar
*.ear
*.zip
*.tar.gz
*.rar

# Build directories
/bin/
/build/
/out/

# IDE
.vscode/
.idea/
*.iml

# OS
.DS_Store
Thumbs.db
```

---

## Complejidad

| Métrica | Valor |
|---------|-------|
| **Temporal** | O(1) — operaciones de Git son constantes |
| **Espacial** | O(n) — almacena historial completo |

---

## Errores Comunes

> [!warning] Errores frecuentes
> 1. **Commits sin mensajes descriptivos**: Usar formato Conventional Commits (`feat:`, `fix:`, `docs:`, etc.).
> 2. **Hacer push de archivos sensibles**: Usar `.gitignore` para exclusiones.
> 3. **Confundir `git pull` con `git fetch`**: `pull` = `fetch` + `merge`.
> 4. **No crear ramas para features**: Trabajar siempre en ramas dedicadas.

---

## Ejercicios Propuestos

1. **Setup**: Crear un repositorio en GitHub para ejercicios de la materia.
2. **Flujo básico**: Crear un archivo, agregarlo, commitear y pushear.
3. **GitFlow**: Crear una rama `feature/hola-mundo`, trabajar en ella y mergear a `main`.
4. **Historial**: Revisar el historial con `git log --oneline --graph`.

---

## Referencias

- Pro Git Book: https://git-scm.com/book/
- GitHub Docs: https://docs.github.com/
- GitFlow: https://nvie.com/posts/a-successful-git-branching-model/

---
