# Arquitectura

## Decisiones

RESTAURANT es un monolito modular. Cada capacidad conserva sus entidades, repositorios,
servicios y controladores dentro de un paquete propio, pero comparte una única transacción
MySQL. Esto permite garantizar consistencia en el flujo de facturación sin introducir
complejidad distribuida prematuramente. Los módulos pueden extraerse a servicios cuando
multi-sucursal o el volumen lo justifiquen.

```mermaid
flowchart LR
  UI[React SPA] -->|HTTPS + JWT| API[Spring Boot API]
  API --> AUTH[Auth y RBAC]
  API --> OPS[Mesas y pedidos]
  OPS --> MENU[Menú y recetas]
  OPS --> BILL[Facturación]
  BILL --> STOCK[Inventario]
  BILL --> SALES[Ventas]
  API --> AUDIT[Auditoría]
  AUTH & OPS & MENU & BILL & STOCK & SALES & AUDIT --> DB[(MySQL 8)]
```

El backend usa DTOs en la frontera HTTP y bloqueo pesimista al abrir una mesa y facturar.
La factura guarda nombre y precio históricos. Una sola transacción:

1. bloquea el pedido;
2. valida que tenga ítems y no haya sido facturado;
3. expande las recetas y agrupa insumos;
4. bloquea y valida cada existencia;
5. descuenta stock y registra movimientos;
6. persiste factura y venta;
7. cierra pedido y libera mesa;
8. registra auditoría.

Si cualquier paso falla, MySQL revierte el conjunto.

## Modelo entidad-relación

```mermaid
erDiagram
 USERS }o--o{ ROLES : tiene
 ROLES }o--o{ PERMISSIONS : concede
 RESTAURANT_TABLES ||--o{ ORDERS : recibe
 USERS ||--o{ ORDERS : atiende
 ORDERS ||--|{ ORDER_DETAILS : contiene
 MENU_ITEMS ||--o{ ORDER_DETAILS : referencia
 MENU_ITEMS ||--o{ MENU_ITEM_INGREDIENTS : receta
 INVENTORY_ITEMS ||--o{ MENU_ITEM_INGREDIENTS : consume
 INVENTORY_ITEMS ||--o{ STOCK_MOVEMENTS : registra
 ORDERS ||--o| INVOICES : genera
 INVOICES ||--|{ INVOICE_DETAILS : conserva
 INVOICES ||--|| SALES : registra
 SUPPLIERS ||--o{ PURCHASES : recibe
 PURCHASES ||--|{ PURCHASE_DETAILS : contiene
 INVENTORY_ITEMS ||--o{ PURCHASE_DETAILS : repone
 SUPPLIERS }o--o{ INVENTORY_ITEMS : suministra
```

El DDL completo está en `backend/src/main/resources/db/migration/V1__initial_schema.sql`.

## Seguridad y auditoría

- Tokens JWT de 8 horas por defecto; la API no mantiene sesión.
- BCrypt para contraseñas.
- Permisos finos con `@PreAuthorize`.
- CORS configurable.
- Baja lógica mediante `deleted` en agregados centrales.
- Auditoría explícita de aperturas, cancelaciones, facturación y cambios de estado.

Para producción se recomienda: secreto JWT en Vault/KMS, HTTPS obligatorio, tokens de
corta duración con refresh-token rotativo y revocación, rate limiting, trazas OpenTelemetry
y política de retención para auditoría.

## Evolución

- Incorporar `branch_id` como clave de partición para multi-sucursal.
- Separar nómina y facturación electrónica en contextos delimitados.
- Publicar eventos transaccionales con patrón outbox para pagos, cocina e impresora fiscal.
- Almacenar imágenes y PDFs en object storage.
- Añadir WebSocket/SSE para actualizar mesas y comandas en tiempo real.
- Integrar impuestos y numeración fiscal por jurisdicción.
