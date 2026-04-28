# FinanTrack Backend

Sistema backend para la gestión de finanzas personales desarrollado con Spring Boot y MySQL.

---

## Tecnologías

- Java 17
- Spring Boot 3
- Spring Security + JWT
- Spring Data JPA
- MySQL
- Maven
- Lombok

---

## Descripción del sistema

FinanTrack es una API REST para la administración de finanzas personales que permite:

- Autenticación segura de usuarios mediante JWT
- Registro y gestión de usuarios
- CRUD de transacciones (ingresos y gastos)
- Cálculo de resumen financiero
- Generación de datos para gráficos por categoría
- Control de acceso por usuario (aislamiento de datos)

---

## Base de datos

Nombre de base de datos:

finantrack

Tablas principales:

- users
- transactions

---

## Configuración del proyecto

El sistema utiliza variables de entorno:

DB_URL=jdbc:mysql://localhost:3306/finantrack  
DB_USERNAME=root  
DB_PASSWORD=your_password  
JWT_SECRET=your_secret_key  

---

## Ejecución local

### 1. Clonar el repositorio

git clone https://github.com/tuusuario/finantrack-backend.git  
cd finantrack-backend  

---

### 2. Configurar variables de entorno

Windows (PowerShell):

setx DB_URL "jdbc:mysql://localhost:3306/finantrack"  
setx DB_USERNAME "root"  
setx DB_PASSWORD "123456"  
setx JWT_SECRET "mi_clave_segura"  

---

### 3. Ejecutar el proyecto

mvn spring-boot:run  

---

## Endpoints principales

### Autenticación

POST /api/auth/register  
POST /api/auth/login  

---

### Transacciones

GET    /api/transactions  
POST   /api/transactions  
PUT    /api/transactions/{id}  
DELETE /api/transactions/{id}  

---

### Dashboard

GET /api/dashboard/summary  
GET /api/dashboard/charts  

---

## Seguridad

Autenticación basada en JWT.

Encabezado requerido:

Authorization: Bearer <token>

---

## Despliegue (Render)

Variables de entorno requeridas:

- DB_URL
- DB_USERNAME
- DB_PASSWORD
- JWT_SECRET

---

## Autor

Proyecto desarrollado por Alesi

---

## Estado del proyecto

En desarrollo - versión inicial lista para despliegue