# ⚽ Sistema de Gestión de Selección de Fútbol

Un proyecto educativo en Java que demuestra el uso de **Programación Orientada a Objetos** y **Polimorfismo**, simulando la estructura de una selección de fútbol con futbolistas, entrenadores y masajistas.

---

## 📋 Descripción

Este proyecto implementa un sistema que gestiona los diferentes integrantes de una selección de fútbol, utilizando:

- **Herencia**: Clase base `IntegranteSeleccion` con subclases especializadas
- **Polimorfismo**: Implementación de métodos sobrescritos para cada tipo de integrante
- **Encapsulación**: Atributos privados con getters/setters
- **Abstracción**: Comportamientos comunes y específicos bien definidos

---

## 🎯 Características Principales

### 👤 Integrantes de la Selección

| Rol | Responsabilidades |
|-----|------------------|
| **Futbolista** | Entrenar, jugar partidos, descansar |
| **Entrenador** | Planificar entrenamientos, dirigir partidos |
| **Masajista** | Dar masajes, atender lesiones |

### 🔄 Funcionalidades Comunes

Todos los integrantes pueden:
- ✅ Concentrarse
- ✅ Viajar a competiciones
- ✅ Realizar actividades específicas de su rol

---

## 🛠️ Tecnologías

- **Lenguaje**: Java 25
- **Build Tool**: Gradle 9.2.1
- **Testing**: JUnit Jupiter
- **Dependencias**: Guava

---

## 📦 Estructura del Proyecto

```
Futbol/
├── app/
│   ├── src/
│   │   ├── main/java/com/example/Futbol/
│   │   │   ├── App.java                 # Clase principal con ejemplo de uso
│   │   │   ├── IntegranteSeleccion.java # Clase base (interfaz)
│   │   │   ├── Futbolista.java          # Implementación para futbolistas
│   │   │   ├── Entrenador.java          # Implementación para entrenadores
│   │   │   └── Masajista.java           # Implementación para masajistas
│   │   └── test/java/                   # Tests unitarios
│   └── build.gradle                     # Configuración de Gradle
└── README.md
```

---

## 🚀 Cómo Ejecutar

### Requisitos Previos
- Java 25 o superior
- Gradle 9.2.1

### Compilar el Proyecto
```bash
gradle build
```

### Ejecutar la Aplicación
```bash
gradle run
```

### Ejecutar Tests
```bash
gradle test
```

---

## 💡 Ejemplo de Uso

El programa demuestra:

1. **Creación de integrantes** de diferentes tipos
2. **Polimorfismo en acción**: iterar sobre integrantes y ejecutar sus métodos comunes
3. **Downcasting**: acceso a métodos específicos de cada subclase
4. **Output**: simulación de actividades de una selección de fútbol

---

## 📚 Conceptos de POO Implementados

- ✅ **Herencia**: Todas las clases heredan de `IntegranteSeleccion`
- ✅ **Polimorfismo**: Métodos `concentrarse()` y `viajar()` sobrescritos
- ✅ **Encapsulación**: Atributos privados con acceso controlado
- ✅ **Abstracción**: Interfaz clara de comportamientos

---

## 📝 Notas del Desarrollo

Este proyecto es parte del programa **Talento Digital Java** y demuestra los principios fundamentales de la orientación a objetos aplicados a un contexto real del fútbol profesional.

---

## 👨‍💻 Autor

Proyecto educativo desarrollado como parte del programa de formación en Java.

---

## 📄 Licencia

Proyecto de uso educativo.