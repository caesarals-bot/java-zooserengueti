# 🦁 Zoológico Serengueti - Sistema de Gestión

![Java](https://img.shields.io/badge/Java-17+-orange.svg)
![Status](https://img.shields.io/badge/Status-En%20Desarrollo-yellow.svg)
![License](https://img.shields.io/badge/License-MIT-blue.svg)

## 📋 Descripción del Proyecto

Sistema de gestión integral para el **Zoológico Serengueti**, desarrollado en Java utilizando principios de Programación Orientada a Objetos. El sistema permite la administración completa de animales, trabajadores, instalaciones y una zona de contacto especial para la interacción con visitantes.

## 🎯 Objetivos del Sistema

- **Gestión de Animales**: Registro, seguimiento y administración de todos los animales del zoológico
- **Control de Personal**: Administración de trabajadores y cuidadores especializados
- **Gestión de Instalaciones**: Control de zonas, instalaciones y capacidades
- **Zona de Contacto**: Área especial para interacción con 60 animales herbívoros
- **Reportes y Estadísticas**: Información detallada para mejorar las operaciones

## 🏗️ Arquitectura del Sistema

### Estructura de Paquetes
```
src/
├── main/
│   └── ZooApp.java          # Aplicación principal con interfaz de usuario
└── model/
    ├── Zoo.java             # Clase principal del zoológico
    ├── Animal.java          # Modelo de datos de animales
    ├── Person.java          # Clase base para personas
    ├── Worker.java          # Trabajadores del zoológico
    ├── Visitor.java         # Visitantes del zoológico
    ├── Zone.java            # Zonas del zoológico
    └── Installation.java    # Instalaciones y recintos
```

### Diagrama de Clases (Conceptual)
```
Person (Clase Base)
├── Worker (Trabajadores)
└── Visitor (Visitantes)

Zoo (Controlador Principal)
├── List<Animal>
├── List<Zone>
├── List<Installation>
└── List<Person>
```

## 🚀 Instalación y Configuración

### Prerrequisitos
- **Java JDK 11+** (Recomendado: Java 17+)
- **IDE** (Eclipse, IntelliJ IDEA, VS Code)
- **Git** (para clonar el repositorio)

### Pasos de Instalación

1. **Clonar el repositorio**
   ```bash
   git clone https://github.com/tu-usuario/ZooSerengueti.git
   cd ZooSerengueti
   ```

2. **Compilar el proyecto**
   ```bash
   javac -d bin src/main/*.java src/model/*.java
   ```

3. **Ejecutar la aplicación**
   ```bash
   java -cp bin main.ZooApp
   ```

## 🖥️ Uso del Sistema

### Menú Principal
El sistema presenta un menú interactivo con las siguientes opciones:

1. **🐾 Gestión de Animales**
   - Registrar nuevo animal
   - Ver todos los animales
   - Buscar animal por ID
   - Estadísticas de animales

2. **👥 Gestión de Trabajadores** *(En desarrollo)*
3. **🏢 Gestión de Instalaciones** *(En desarrollo)*
4. **🤝 Zona de Contacto (Especial)** *(En desarrollo)*
5. **📊 Reportes y Estadísticas** *(En desarrollo)*

### Ejemplo de Uso - Registro de Animal

```
🏷️  Ingrese el ID del animal (ej: AN001): AN001
🦁 Ingrese el nombre del animal: Simba
🐾 Seleccione la especie (1-8): 1
📅 Ingrese la edad del animal (en años): 5
⚥ Ingrese el sexo del animal (M/F): M
⚖️  Ingrese el peso del animal (en kg): 180.5
🏥 Seleccione el estado de salud (1-5): 1
🍽️  Seleccione el tipo de dieta (1-3): 2

✅ ¡ANIMAL REGISTRADO EXITOSAMENTE!
```

## 🔧 Funcionalidades Implementadas

### ✅ Completadas
- [x] **Interfaz de usuario** con menú interactivo
- [x] **Gestión completa de animales** con validaciones
- [x] **Búsqueda y filtrado** de animales
- [x] **Estadísticas básicas** por tipo de dieta
- [x] **Validaciones robustas** de entrada de datos
- [x] **Manejo de errores** y feedback al usuario

### 🚧 En Desarrollo
- [ ] **Zona de contacto** con validaciones específicas
- [ ] **Gestión de trabajadores** especializados
- [ ] **Sistema de instalaciones** y zonas
- [ ] **Reportes avanzados** y estadísticas
- [ ] **Persistencia de datos** (archivos/base de datos)

## 🎓 Conceptos de Programación Aplicados

### Principios de POO
- **Encapsulación**: Atributos privados con getters/setters
- **Herencia**: `Worker extends Person`, `Visitor extends Person`
- **Polimorfismo**: Diferentes comportamientos según tipo de animal
- **Composición**: `Zoo` contiene listas de otras entidades

### Patrones de Diseño
- **MVC Simplificado**: Separación de lógica, datos y presentación
- **Command Pattern**: Manejo de opciones de menú
- **Validation Pattern**: Validación centralizada de datos

### Buenas Prácticas
- **Validación de entrada** robusta
- **Manejo de excepciones** apropiado
- **Código autodocumentado** con comentarios explicativos
- **Separación de responsabilidades** en métodos específicos

## 📊 Estadísticas del Proyecto

- **Líneas de código**: ~500+ líneas
- **Clases implementadas**: 7 clases
- **Métodos de validación**: 8 métodos especializados
- **Cobertura de funcionalidades**: 60% completado

## 🤝 Contribución

Este proyecto está siendo desarrollado como parte de un proceso de aprendizaje. Las contribuciones son bienvenidas siguiendo estos pasos:

1. Fork del proyecto
2. Crear una rama para tu feature (`git checkout -b feature/AmazingFeature`)
3. Commit de tus cambios (`git commit -m 'Add some AmazingFeature'`)
4. Push a la rama (`git push origin feature/AmazingFeature`)
5. Abrir un Pull Request

## 📝 Roadmap

### Versión 1.0 (Actual)
- [x] Sistema básico de gestión de animales
- [x] Interfaz de usuario interactiva
- [x] Validaciones de datos

### Versión 1.1 (Próxima)
- [ ] Zona de contacto funcional
- [ ] Gestión de trabajadores
- [ ] Sistema de instalaciones

### Versión 2.0 (Futuro)
- [ ] Interfaz gráfica (GUI)
- [ ] Base de datos
- [ ] Reportes en PDF
- [ ] API REST

## 🐛 Problemas Conocidos

- La persistencia de datos es temporal (se pierde al cerrar la aplicación)
- Algunas validaciones podrían ser más estrictas
- Falta implementar logging del sistema

## 📞 Contacto y Soporte

- **Desarrollador**: [Tu Nombre]
- **Email**: [tu-email@ejemplo.com]
- **GitHub**: [tu-usuario-github]

## 📄 Licencia

Este proyecto está bajo la Licencia MIT - ver el archivo [LICENSE.md](LICENSE.md) para más detalles.

---

## 🙏 Agradecimientos

- **Metodología de enseñanza**: Desarrollo incremental paso a paso
- **Principios aplicados**: Clean Code y SOLID principles
- **Inspiración**: Gestión real de zoológicos y conservación animal

---

**Desarrollado con ❤️ para el aprendizaje de Java y POO**
