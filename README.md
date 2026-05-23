# ⛽ Sistema de Control de Cortes de Turno y Arqueo de Mangueras - Gasolinera

<p align="center">
  <img src="https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=java" alt="Java 17">
  <img src="https://img.shields.io/badge/Spring%20Boot-3.x-brightgreen?style=for-the-badge&logo=springboot" alt="Spring Boot">
  <img src="https://img.shields.io/badge/MySQL-8.0-blue?style=for-the-badge&logo=mysql" alt="MySQL">
  <img src="https://img.shields.io/badge/Bootstrap-5.3-purple?style=for-the-badge&logo=bootstrap" alt="Bootstrap">
</p>

Este sistema es una plataforma web robusta y responsiva diseñada para automatizar el cálculo, control y auditoría permanente de los cierres de turno en estaciones de servicio. Se rige bajo los lineamientos de la norma **IEEE 12207**, garantizando una trazabilidad rigurosa desde la planeación de requerimientos hasta el despliegue del software.

**Elaborado por:** Víctor Aaron Rubio Villar  
**Asignatura:** Desarrollo de Aplicaciones Web  
**Profesor:** Hildeberto Tovar Moreno  

---

## 🗺️ FASE I. Planeación de Software

### 1.1 Problemática
Las estaciones de servicio enfrentan diariamente inconsistencias financieras significativas derivadas del registro manual en bitácoras de papel de los numeradores de las bombas. El error humano en el cálculo del "Corte de Caja", la omisión o extravío de folios de vales de gasolina, la incorrecta deducción de gastos operativos y la falta de conciliación precisa de transacciones con terminales punto de venta (TPV) generan pérdidas económicas directas y retrasos críticos en el relevo de turnos.

### 1.2 Objetivo General
Desarrollar una aplicación web basada en **Java Spring Boot** y **MySQL** que automatice de forma exacta el cálculo de ventas de combustible bruto, concilie los ingresos deduciendo de manera inteligente vales, tarjetas y gastos autorizados, y asocie de forma unívoca cada registro al despachador activo en sesión para eliminar las pérdidas financieras en tiempo real.

### 1.3 Alcance Operativo (Arquitectura Modular)
El sistema se delimita bajo una arquitectura de tres componentes core:
* **Módulo de Seguridad y Autenticación:** Control estricto de acceso mediante `HttpSession`. Flujos protegidos de Login y Registro de nuevos despachadores con roles automáticos.
* **Módulo de Captura y Procesamiento Matemático:** Formulario dinámico para lecturajes de entrada/salida de múltiples bombas (Combustibles Magna y Premium), precios comerciales y desgloses monetarios de deducción.
* **Módulo de Historial y Auditoría Permanente:** Bitácora indexada cronológicamente que recupera de la base de datos los cortes finalizados e inmutables para la revisión de la administración.

> **⚠️ Exclusiones:** El sistema no realiza facturación electrónica directa ante el SAT ni control administrativo de nómina o recursos humanos.


  <img width="675" height="205" alt="scren1" src="https://github.com/user-attachments/assets/4a821388-442d-4a65-a8d1-f56c73a84b9a" />

---



## 📊 FASE II. Análisis de Software

### 2.1 Requerimientos Técnicos (Matriz de Ingeniería)

| Código | Tipo | Descripción Detallada |
| :--- | :--- | :--- |
| **RF-01** | Funcional | El sistema debe restringir el acceso a las vistas operativas si no se detecta un objeto `usuarioSesion` activo en el servidor. |
| **RF-02** | Funcional | El backend debe calcular de forma automática: *Venta Bruta = (Lectura Fin - Lectura Inicio) × Precio* por cada manguera. |
| **RF-03** | Funcional | El software deducirá automáticamente del subtotal los montos por tarjeta, gastos operativos y el valor acumulado de folios de vales ($1000 c/u). |
| **RNF-01** | No Funcional | **Seguridad e Integridad:** Cierre y destrucción absoluta de la sesión en memoria al invocar la ruta de `/logout`. |
| **RNF-02** | No Funcional | **Usabilidad (Responsivo):** La interfaz debe ser fluida y adaptable usando Bootstrap 5 para tablets y dispositivos móviles en pista. |

### 2.2 Modelado de Arquitectura UML
El sistema sigue un patrón de diseño arquitectónico en **4 capas**: `Model` (Entidades), `Repository` (Persistencia JPA), `Service` (Lógica de Negocio) y `Controller` (Rutas Web).

<details>
<summary><b>📐 Ver Estructura del Diagrama de Clases UML</b></summary>

[ Capa UI: Thymeleaf / Bootstrap ]
│
▼
[ Capa Controller ] ──> (Gestiona peticiones HTTP)
│
▼
[ Capa Service ]  ──> (Procesa cálculos matemáticos y negocio)
│
▼
[ Capa Repository ] ──> (Abstracción CRUD vía JpaRepository)
│
▼
[ Capa de Datos ] ──> (Entidades mapeadas: Usuario 1 ── * Corte)

</details>

<img width="1024" height="559" alt="image" src="https://github.com/user-attachments/assets/9082fd9b-5282-4ca8-a465-74741743bc0b" />

---

## 🎨 FASE III. Diseño de Software

### 3.1 UX/UI & Wireframes (Enfoque Minimalista Premium)
La interfaz de usuario fue rediseñada bajo una estética limpia inspirada en plataformas modernas de software (Estilo *Stripe/Apple*), priorizando la tipografía de alta legibilidad **Inter**.
* **Inputs Táctiles:** Cuadros de texto limpios con enfoque adaptativo (`focus`) que se oscurecen al escribir sin generar fatiga visual.
* **Diseño para Entorno Rudo:** Botones prominentes con microinteracciones y efectos de presión (`active/hover`) optimizados para pantallas táctiles de dispositivos móviles en pista.

### 3.2 Modelo Relacional de Base de Datos
La persistencia de datos está normalizada e implementada formalmente en **MySQL** a través de las siguientes estructuras relacionales:

* `usuarios`: Almacena el identificador único (`id`), nombre del empleado, credenciales de acceso (`username`, `password`) y su rol.
* `cortes`: Registra los lecturajes numéricos de punto flotante de las mangueras de las bombas, variables de precios, subtotales de deducciones y el efectivo neto final con estampa de tiempo automática.

---

## 💻 FASE IV. Desarrollo e Implementación

### 4.1 Persistencia de Datos (Conexión MySQL)
A diferencia de los entornos de desarrollo volátiles, esta solución cuenta con una arquitectura de datos persistente e integrada de forma nativa a MySQL mediante **Spring Data JPA**. La configuración segura se aloja en el core del proyecto:

```properties
# Configuración del DataSource en application.properties
spring.datasource.url=jdbc:mysql://localhost:3306/gasolinera_db?serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=tu_contraseña
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
4.2 Interfaces Web Responsivas e Inyección Dinámica
Las vistas fueron programadas usando el motor de plantillas Thymeleaf, lo que permite inyectar dinámicamente en el HTML los datos del despachador en sesión (${empleadoLogueado}) y los objetos necesarios para evitar errores de compilación en el servidor. El diseño responsivo se garantiza mediante el Grid System de Bootstrap 5, asegurando una consistencia perfecta en cualquier navegador móvil o de escritorio.
```

###4.3 Análisis Estratégico FODA


<img width="1024" height="785" alt="image" src="https://github.com/user-attachments/assets/8a9fa8bf-7a25-4b21-9c23-a15c9e768be0" />

https://docs.google.com/document/d/1IQG6ApP654UZXi-YFAxQLa_b_ivkr1SdTd0Ufm__2io/edit?tab=t.0

