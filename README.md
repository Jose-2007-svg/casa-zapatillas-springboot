# La Casa de las Zapatillas - Sistema Web de Gestión

Sistema web de gestión de inventario, compras y ventas para una tienda de zapatillas desarrollado con **Java 25**, **Spring Boot 4.1.1**, **Thymeleaf**, **MySQL** y **Spring Security (Sesión Web + API REST con JWT)**.

## Características principales
- **Arquitectura por capas y genéricos:** `config`, `controller`, `restcontroller`, `dto`, `entity`, `repository`, `security`, `service` y `util` (con clases base `BaseEntity`, `BaseDTO`, `GenericoService` y `GenericoRestController`).
- **Doble autenticación con Spring Security:**
  - Interfaz web con login de sesión (`JSESSIONID`) y contraseñas encriptadas con **BCrypt**.
  - API REST stateless en `/api/**` protegida con **JWT (`jjwt 0.12.7`)** mediante `POST /api/auth/login`.
- **Procesos Maestro-Detalle:**
  - **Ventas / Pedidos:** registro con múltiples zapatillas, cálculo de Subtotal, IGV (18%) y Total, **descuento automático de stock** y vista/modal de ticket imprimible.
  - **Compras / Reposición de Stock:** registro a proveedores con **incremento automático de stock** y orden de compra imprimible.
- **Panel de control (KPIs):** resumen de zapatillas activas, clientes, ventas y compras.
- **Eliminación lógica:** módulos con opción de habilitar/deshabilitar registros (`estado`).

## Módulos incluidos
- **Procesos:** Ventas y Compras.
- **Gestión principal:** Zapatillas, Clientes, Empleados y Proveedores.
- **Catálogos / Tablas simples:** Categorías, Marcas, Tallas, Colores, Distritos, Sexo, Tipo de Documento y Roles.

## Tecnologías
- Java 25 y Maven
- Spring Boot 4.1.1 (Web MVC, Data JPA, Security, Thymeleaf, DevTools)
- MySQL (`mysql-connector-j`)
- JWT (`jjwt 0.12.7`), ModelMapper 3.2.6 y Lombok
- Bootstrap 5.3.3 y Bootstrap Icons 1.11.3

## Cómo ejecutarlo localmente
1. Clona este repositorio.
2. Crea la base de datos `bd_casazapatillas` en MySQL.
3. En `src/main/resources/`, copia `application.properties.example`, renómbralo a `application.properties` y completa tus credenciales (`TU_USUARIO_MYSQL`, `TU_CONTRASEÑA_MYSQL` y `TU_CLAVE_SECRETA_JWT`).
4. Ejecuta la aplicación desde Eclipse/Spring Tools o en terminal con: ./mvnw spring-boot:run
5. Abre en el navegador: http://localhost:8999/casazapatillas

## Capturas del sistema

### Inicio de sesión
<img src="docs/capturas/Login.png" alt="Login" width="100%">

### Menú Principal
<img src="docs/capturas/Men%C3%BA%20Principal.png" alt="Menú Principal" width="100%">

### Ventas (Maestro - Detalle)
<img src="docs/capturas/Listado%20de%20Ventas.png" alt="Listado de Ventas" width="100%">
<img src="docs/capturas/Registrar%20Venta.png" alt="Registrar Venta" width="100%">
<img src="docs/capturas/Ver%20Detalle%20de%20Venta.png" alt="Ticket de Venta" width="100%">

### Compras (Maestro - Detalle)
<img src="docs/capturas/Listado%20de%20Compras-2.png" alt="Listado de Compras" width="100%">
<img src="docs/capturas/Registrar%20Compra-2.png" alt="Registrar Compra" width="100%">
<img src="docs/capturas/Ver%20Detalle%20de%20Compra-2.png" alt="Orden de Compra" width="100%">

## Base de datos y documentación
- Scripts SQL: carpeta `database/` (ejecuta primero `creacion de la bd casazapatillas.sql` y luego `insertando datos a la db casazapatillas.sql`).
- Colección de Postman (API REST con JWT): `docs/api-casazapatillas-2026-1 jwt.postman_collection.json`.

### Modelo Lógico
<img src="docs/Logical.png" alt="Modelo Lógico" width="100%">

### Modelo Físico
<img src="docs/modelo_fisico.png" alt="Modelo Físico" width="100%">