# Despliegue

## Contenedores

`docker compose up --build` levanta MySQL, API y SPA. En producción:

1. use una instancia MySQL administrada con backups y point-in-time recovery;
2. establezca `JWT_SECRET`, `DB_PASSWORD`, `INIT_ADMIN_PASSWORD` y `CORS_ORIGINS` desde un
   gestor de secretos;
3. quite la exposición pública del puerto 3306;
4. ubique un reverse proxy con TLS frente a frontend y backend;
5. ejecute al menos dos réplicas stateless de la API;
6. aplique Flyway durante un job de release antes de escalar;
7. supervise `/actuator/health` y centralice logs.

## CI/CD recomendado

En cada cambio: `mvn test`, `npm ci`, `npm run build`, análisis SAST, escaneo de imágenes,
pruebas de integración con MySQL real y despliegue progresivo. Mantenga migraciones
aditivas y use feature flags para cambios incompatibles.
