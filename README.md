# RESTAURANT

Sistema integral para la operación de un restaurante. El repositorio contiene:

- `backend`: API REST con Java 21, Spring Boot 4, JPA, Security/JWT, Flyway y OpenAPI.
- `frontend`: SPA React 19, TypeScript, Material UI, React Router, Axios y Zustand.
- `docs`: arquitectura, modelo de datos, ejemplos y guía de despliegue.
- `postman`: colección y entorno para probar la API.

## Inicio rápido desde PowerShell (sin Docker)

Requiere Java 21 y MySQL activo con la base `restaurant`. Desde la carpeta raíz:

```powershell
.\mvnw.cmd spring-boot:run
```

El wrapper detecta el módulo `backend` automáticamente. La configuración predeterminada
usa `jdbc:mysql://localhost:3306/restaurant` y Hibernate actualiza el esquema. La API estará disponible en
http://localhost:8090 y Swagger en http://localhost:8090/swagger-ui.html.

En otra terminal, inicie el frontend:

```powershell
cd frontend
npm.cmd install
npm.cmd run dev
```

Para usar otras credenciales MySQL, configure:

```powershell
$env:DB_URL="jdbc:mysql://localhost:3306/restaurant?createDatabaseIfNotExist=true&serverTimezone=UTC"
$env:DB_USERNAME="root"
$env:DB_PASSWORD="su_clave_mysql"
.\mvnw.cmd spring-boot:run
```

## Inicio alternativo con Docker

```bash
docker compose up --build
```

- Frontend: http://localhost:5173
- API: http://localhost:8090/api
- Swagger UI: http://localhost:8090/swagger-ui.html
- Usuario inicial: `admin@restaurant.com`
- Contraseña inicial: `admin123`

> Cambie las claves de ejemplo antes de desplegar.

## Desarrollo local

### Backend

Requiere Java 21 y MySQL 8. Cree la base `restaurant`, configure las variables descritas
en `backend/src/main/resources/application.yml` y ejecute:

```bash
cd backend
mvn spring-boot:run
```

Para pruebas:

```bash
mvn test
```

### Frontend

```bash
cd frontend
npm install
npm run dev
```

Use `VITE_API_URL` para cambiar la URL de la API.

## Alcance

La implementación incluye autenticación JWT, RBAC, empleados, proveedores, inventario,
compras, menú/recetas, mesas, pedidos, facturación transaccional, ventas y auditoría.
Las pantallas administrativas comparten componentes CRUD reutilizables. Consulte
[docs/ARCHITECTURE.md](docs/ARCHITECTURE.md) y [docs/API_EXAMPLES.md](docs/API_EXAMPLES.md).
