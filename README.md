# 📋 Sistema de Gestión de Tareas - Spring Boot

![Java](https://img.shields.io/badge/Java-17+-orange?style=for-the-badge&logo=java)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-brightgreen?style=for-the-badge&logo=spring)
![Maven](https://img.shields.io/badge/Maven-3.8+-blue?style=for-the-badge&logo=apache-maven)
![License](https://img.shields.io/badge/License-MIT-yellow?style=for-the-badge)

## 📝 Descripción del Proyecto

Este proyecto es una aplicación de consola desarrollada en **Spring Boot** que implementa un sistema completo de gestión de tareas. La aplicación permite crear, listar, filtrar, completar y obtener estadísticas de tareas con diferentes niveles de prioridad.

El proyecto fue diseñado para demostrar conceptos fundamentales de Spring Boot como:
- Inyección de dependencias
- Configuración mediante properties
- Uso de perfiles para diferentes entornos (dev/prod)
- Separación en capas (Modelo, Repositorio, Servicio)
- CommandLineRunner para ejecución automatizada

### ✨ Características Principales

- ✅ **CRUD de Tareas**: Crear, leer, actualizar y eliminar tareas
- ✅ **Prioridades**: Clasificación en ALTA, MEDIA y BAJA
- ✅ **Filtros**: Listar tareas pendientes o completadas
- ✅ **Estadísticas**: Visualización de métricas (total, completadas, pendientes, porcentaje)
- ✅ **Validaciones**: Control de límite máximo de tareas según perfil
- ✅ **Perfiles de Configuración**: Entornos diferenciados para desarrollo y producción
- ✅ **Almacenamiento en Memoria**: Datos persistentes durante la ejecución
- ✅ **Interfaz de Consola**: Output formateado y profesional

---

## ⚙️ Tecnologías Utilizadas

### Lenguajes y Frameworks
- **Java 17+**: Lenguaje de programación principal
- **Spring Boot 3.x**: Framework para desarrollo de aplicaciones Java
- **Spring Core**: Gestión de dependencias e inyección
- **Lombok**: Reducción de código boilerplate

### Herramientas de Construcción
- **Maven 3.8+**: Gestión de dependencias y construcción del proyecto
- **Maven Wrapper**: Wrapper incluido para ejecutar sin instalación previa

### Características de Java/Spring
- **Optional**: Manejo seguro de valores nulos
- **Streams API**: Procesamiento funcional de colecciones
- **CommandLineRunner**: Ejecución automática al iniciar la aplicación
- **@Value Annotation**: Inyección de propiedades de configuración
- **Spring Profiles**: Configuración por entornos

---

## 🚀 Instrucciones para Clonar y Ejecutar

### Prerequisitos

- **Java JDK 17 o superior** instalado
- **Maven 3.8+** (opcional, el proyecto incluye Maven Wrapper)
- **Git** para clonar el repositorio
- Terminal o IDE (IntelliJ IDEA, Eclipse, VS Code)

### 1. Clonar el Repositorio

```bash
git clone <URL_DEL_REPOSITORIO>
cd tareas
```

### 2. Compilar el Proyecto

```bash
# Windows
.\mvnw.cmd clean compile

# Linux/Mac
./mvnw clean compile
```

### 3. Ejecutar la Aplicación

#### Opción A: Con Maven Wrapper (Recomendado)

```bash
# Windows
.\mvnw.cmd spring-boot:run

# Linux/Mac
./mvnw spring-boot:run
```

#### Opción B: Generar JAR y ejecutar

```bash
# Compilar
.\mvnw.cmd clean package

# Ejecutar
java -jar target/tareas-0.0.1-SNAPSHOT.jar
```

#### Opción C: Desde IntelliJ IDEA

1. Abrir el proyecto en IntelliJ IDEA
2. Esperar a que Maven descargue las dependencias
3. Clic derecho en `TareasApplication.java`
4. Seleccionar **Run 'TareasApplication'**

---

## 🔧 Cómo Cambiar Entre Profiles (dev/prod)

Spring Boot permite configurar diferentes perfiles para distintos entornos. Este proyecto incluye dos perfiles:

### 📊 Diferencias entre Perfiles

| Característica | DEV (Desarrollo) | PROD (Producción) |
|----------------|------------------|-------------------|
| **Máximo de Tareas** | 10 | 1000 |
| **Mostrar Estadísticas** | true | false |
| **Nivel de Logging** | DEBUG | ERROR |
| **Propósito** | Desarrollo y pruebas | Ambiente de producción |

### Método 1: Modificar `application.properties`

Edita el archivo `src/main/resources/application.properties`:

```properties
# Para desarrollo
spring.profiles.active=dev

# Para producción
spring.profiles.active=prod
```

Luego ejecuta normalmente:
```bash
.\mvnw.cmd spring-boot:run
```

### Método 2: Parámetro en Línea de Comandos (Recomendado)

```bash
# Perfil DEV
.\mvnw.cmd spring-boot:run -Dspring-boot.run.profiles=dev

# Perfil PROD
.\mvnw.cmd spring-boot:run -Dspring-boot.run.profiles=prod
```

### Método 3: Con JAR Compilado

```bash
# Compilar
.\mvnw.cmd clean package

# Ejecutar con DEV
java -jar target/tareas-0.0.1-SNAPSHOT.jar --spring.profiles.active=dev

# Ejecutar con PROD
java -jar target/tareas-0.0.1-SNAPSHOT.jar --spring.profiles.active=prod
```

### Método 4: Variable de Entorno

```bash
# Windows CMD
set SPRING_PROFILES_ACTIVE=dev
.\mvnw.cmd spring-boot:run

# Windows PowerShell
$env:SPRING_PROFILES_ACTIVE="prod"
.\mvnw.cmd spring-boot:run
```

### Método 5: Configuración en IntelliJ IDEA

1. **Run** → **Edit Configurations**
2. Seleccionar la configuración de Spring Boot
3. En **VM options**, agregar:
   ```
   -Dspring.profiles.active=dev
   ```
4. **Apply** → **Run**

---

## 📸 Capturas de Pantalla

### 🟢 Ejecución con Perfil DEV

```
╔════════════════════════════════════════════════╗
║                                                ║
║        ¡BIENVENIDO A GESTIÓN DE TAREAS!        ║
║                                                ║
╚════════════════════════════════════════════════╝
Perfil activo: DEV

▶ CONFIGURACIÓN ACTUAL
──────────────────────────────────────────────────
=== Propiedades de Configuración ===
Nombre de la aplicación: Gestión de Tareas
Máximo de tareas permitidas: 10
Mostrar estadísticas: true
Mostrar código: true
=====================================

▶ TAREAS INICIALES
──────────────────────────────────────────────────
Total: 5 tarea(s)

  ○ [ID: 1] Completar el proyecto de Spring Boot - Prioridad: ALTA
  ○ [ID: 2] Revisar documentación de API REST - Prioridad: MEDIA
  ✓ [ID: 3] Escribir pruebas unitarias - Prioridad: ALTA
  ○ [ID: 4] Actualizar dependencias del proyecto - Prioridad: BAJA
  ○ [ID: 5] Preparar presentación del sprint - Prioridad: MEDIA

▶ AGREGANDO NUEVA TAREA
──────────────────────────────────────────────────
✓ Tarea agregada exitosamente:
  ID: 6
  Descripción: Implementar funcionalidad de profiles en Spring Boot
  Prioridad: ALTA

▶ TAREAS PENDIENTES
──────────────────────────────────────────────────
Total: 5 tarea(s)

  ○ [ID: 1] Completar el proyecto de Spring Boot - Prioridad: ALTA
  ○ [ID: 2] Revisar documentación de API REST - Prioridad: MEDIA
  ○ [ID: 4] Actualizar dependencias del proyecto - Prioridad: BAJA
  ○ [ID: 5] Preparar presentación del sprint - Prioridad: MEDIA
  ○ [ID: 6] Implementar funcionalidad de profiles en Spring Boot - Prioridad: ALTA

▶ MARCANDO TAREA COMO COMPLETADA
──────────────────────────────────────────────────
✓ Tarea ID 2 marcada como completada

▶ ESTADÍSTICAS DE TAREAS
──────────────────────────────────────────────────
=== Estadísticas de Tareas ===
Total: 6
Completadas: 2
Pendientes: 4
Porcentaje completado: 33.3%

▶ TAREAS COMPLETADAS
──────────────────────────────────────────────────
Total: 2 tarea(s)

  ✓ [ID: 2] Revisar documentación de API REST - Prioridad: MEDIA
  ✓ [ID: 3] Escribir pruebas unitarias - Prioridad: ALTA

══════════════════════════════════════════════════

╔════════════════════════════════════════════════╗
║                                                ║
║       ¡GRACIAS POR USAR GESTIÓN DE TAREAS!     ║
║              ¡Hasta pronto!                    ║
║                                                ║
╚════════════════════════════════════════════════╝
```

**Nota DEV**: El perfil de desarrollo limita a 10 tareas y muestra logs detallados en nivel DEBUG.

---

### 🔴 Ejecución con Perfil PROD

```
╔════════════════════════════════════════════════╗
║                                                ║
║        ¡BIENVENIDO A GESTIÓN DE TAREAS!        ║
║                                                ║
╚════════════════════════════════════════════════╝
Perfil activo: PROD

▶ CONFIGURACIÓN ACTUAL
──────────────────────────────────────────────────
=== Propiedades de Configuración ===
Nombre de la aplicación: Gestión de Tareas
Máximo de tareas permitidas: 1000
Mostrar estadísticas: false
Mostrar código: true
=====================================

▶ TAREAS INICIALES
──────────────────────────────────────────────────
Total: 5 tarea(s)

  ○ [ID: 1] Completar el proyecto de Spring Boot - Prioridad: ALTA
  ○ [ID: 2] Revisar documentación de API REST - Prioridad: MEDIA
  ✓ [ID: 3] Escribir pruebas unitarias - Prioridad: ALTA
  ○ [ID: 4] Actualizar dependencias del proyecto - Prioridad: BAJA
  ○ [ID: 5] Preparar presentación del sprint - Prioridad: MEDIA

▶ AGREGANDO NUEVA TAREA
──────────────────────────────────────────────────
✓ Tarea agregada exitosamente:
  ID: 6
  Descripción: Implementar funcionalidad de profiles en Spring Boot
  Prioridad: ALTA

[... resto de la ejecución con límite de 1000 tareas ...]

╔════════════════════════════════════════════════╗
║                                                ║
║       ¡GRACIAS POR USAR GESTIÓN DE TAREAS!     ║
║              ¡Hasta pronto!                    ║
║                                                ║
╚════════════════════════════════════════════════╝
```

**Nota PROD**: El perfil de producción permite hasta 1000 tareas y solo muestra logs de nivel ERROR.

---

## 🏗️ Estructura del Proyecto

```
tareas/
├── src/
│   ├── main/
│   │   ├── java/com/utn/tareas/
│   │   │   ├── TareasApplication.java          # Clase principal con CommandLineRunner
│   │   │   ├── model/
│   │   │   │   ├── Prioridad.java              # Enum: BAJA, MEDIA, ALTA
│   │   │   │   └── Tarea.java                  # Entidad Tarea
│   │   │   ├── repository/
│   │   │   │   └── TareaRepository.java        # Capa de acceso a datos (in-memory)
│   │   │   └── service/
│   │   │       ├── TareaService.java           # Lógica de negocio
│   │   │       └── MensajeService.java         # Servicio de mensajes UI
│   │   └── resources/
│   │       ├── application.properties          # Configuración principal
│   │       ├── application-dev.properties      # Configuración desarrollo
│   │       └── application-prod.properties     # Configuración producción
│   └── test/
│       └── java/com/utn/tareas/
│           └── TareasApplicationTests.java     # Tests unitarios
├── pom.xml                                     # Configuración Maven
├── mvnw                                        # Maven Wrapper (Unix)
├── mvnw.cmd                                    # Maven Wrapper (Windows)
└── README.md                                   # Este archivo
```

---

## 🧪 Funcionalidades Implementadas

### Capa de Modelo (`model`)
- **Tarea**: Entidad con ID, descripción, estado (completada), prioridad
- **Prioridad**: Enumeración con niveles BAJA, MEDIA, ALTA

### Capa de Repositorio (`repository`)
- Almacenamiento en memoria con `List<Tarea>`
- 5 tareas de ejemplo pre-cargadas
- Métodos:
  - `guardar(Tarea)`: Guarda con ID auto-incremental
  - `obtenerTodas()`: Lista todas las tareas
  - `buscarPorId(Long)`: Busca por ID (retorna Optional)
  - `eliminarPorId(Long)`: Elimina por ID

### Capa de Servicio (`service`)

#### TareaService
- `agregarTarea(descripcion, prioridad)`: Crea nueva tarea con validación de límite
- `listarTodas()`: Retorna todas las tareas
- `listarPendientes()`: Filtra tareas no completadas
- `listarCompletadas()`: Filtra tareas completadas
- `marcarComoCompletada(id)`: Actualiza estado de tarea
- `obtenerEstadisticas()`: Calcula y formatea estadísticas
- `imprimirPropiedadesConfiguracion()`: Muestra configuración activa

#### MensajeService
- `mostrarBienvenida()`: Banner de inicio
- `mostrarDespedida()`: Banner de cierre
- `mostrarTituloSeccion(titulo)`: Títulos formateados
- `mostrarSeparador()`: Líneas divisorias

---

## 💭 Conclusiones Personales sobre lo Aprendido

Durante el desarrollo de este proyecto, he profundizado en conceptos fundamentales de **Spring Boot** y buenas prácticas de desarrollo en Java:

### 🎯 Conceptos Técnicos Dominados

1. **Inyección de Dependencias**: Comprendí la importancia de la inversión de control (IoC) y cómo Spring gestiona automáticamente las dependencias entre componentes. La inyección por constructor demostró ser la forma más limpia y testeable.

2. **Spring Profiles**: Aprendí a configurar diferentes entornos (dev, test, prod) usando perfiles, lo cual es crucial para aplicaciones empresariales. Esto permite mantener configuraciones separadas sin duplicar código.

3. **Separación en Capas**: La arquitectura en capas (Model-Repository-Service) facilitó la organización del código, haciéndolo más mantenible y escalable. Cada capa tiene una responsabilidad específica.

4. **Configuración Externalizada**: El uso de `application.properties` y la anotación `@Value` permite cambiar comportamientos sin recompilar, siguiendo el principio de configuración sobre código.

5. **Optional y Streams**: Profundicé en características modernas de Java para escribir código más expresivo y seguro, evitando NullPointerException y usando programación funcional.

6. **CommandLineRunner**: Descubrí cómo ejecutar lógica personalizada al arranque de la aplicación, útil para aplicaciones batch, scripts de inicialización o demostraciones.

### 💡 Buenas Prácticas Aplicadas

- **Principio de Responsabilidad Única**: Cada clase tiene una única razón para cambiar
- **Inmutabilidad**: Uso de `final` en dependencias inyectadas
- **Documentación**: JavaDoc en todos los métodos públicos
- **Manejo de Excepciones**: Validaciones con mensajes descriptivos
- **Clean Code**: Nombres descriptivos y métodos pequeños y enfocados

### 🚀 Habilidades Desarrolladas

Este proyecto me permitió:
- ✅ Comprender el ciclo de vida de una aplicación Spring Boot
- ✅ Dominar Maven como herramienta de construcción
- ✅ Trabajar con anotaciones de Spring (`@Service`, `@Repository`, `@Value`)
- ✅ Implementar validaciones de lógica de negocio
- ✅ Estructurar un proyecto profesional desde cero
- ✅ Gestionar configuraciones por entorno

### 🔮 Próximos Pasos

Como mejoras futuras, considero implementar:
- Persistencia con Spring Data JPA y base de datos relacional
- API REST con Spring MVC para acceso remoto
- Seguridad con Spring Security
- Tests unitarios con JUnit 5 y Mockito
- Interfaz web con Thymeleaf o Angular
- Dockerización de la aplicación

### 📚 Reflexión Final

Este proyecto consolidó mi comprensión de Spring Boot como framework empresarial. La capacidad de crear aplicaciones robustas, escalables y bien estructuradas me da confianza para enfrentar proyectos más complejos. Spring Boot demuestra que la simplicidad y el poder pueden coexistir cuando se aplican buenos principios de diseño.

---

## 👤 Autor

**Cristian Gonzalo Puebla**  
📧 Legajo: **48676**  
🎓 Universidad Tecnológica Nacional (UTN)  
📅 Fecha: Noviembre 2025

---

## 📄 Licencia

Este proyecto fue desarrollado con fines educativos como parte del curso de programación en la UTN.

---

## 🤝 Contribuciones

Si deseas contribuir a este proyecto:

1. Fork el repositorio
2. Crea una rama para tu feature (`git checkout -b feature/NuevaFuncionalidad`)
3. Commit tus cambios (`git commit -m 'Agrega nueva funcionalidad'`)
4. Push a la rama (`git push origin feature/NuevaFuncionalidad`)
5. Abre un Pull Request

---

## 📞 Contacto y Soporte

Para consultas sobre este proyecto:
- 📧 Email: [Tu email universitario]
- 💼 LinkedIn: [Tu perfil de LinkedIn]
- 🐙 GitHub: [Tu usuario de GitHub]

---

<div align="center">

**⭐ Si este proyecto te fue útil, considera darle una estrella ⭐**

Desarrollado con ❤️ usando Spring Boot

</div>

