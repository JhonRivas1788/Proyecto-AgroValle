# Planificación del Sprint 3 — Pedidos Transaccionales, Observer y Despliegue CD (Corte 3)

**Fecha:** 29 de octubre de 2026. **Participantes:** Jhon Stiven Rivas Angulo (Scrum Master), Reinaldo Daniel Niño Belalcazar (Product Owner), Kevin Andres Rosero Mestizo (Developer) y Luis Eduardo Vera Orejuela (Developer).

## 1. Objetivo del Sprint 3 (Sprint Goal)

> **"Implementar el flujo transaccional de órdenes de compra con descuento atómico de inventario y notificaciones mediante el patrón GoF Observer, elevar la cobertura JaCoCo por encima del 60% y desplegar el sistema en producción."**

- **Compromiso del Sprint:** 18 Story Points.
- **WIP Limits:** `In Progress <= 3` | `Code Review / Testing <= 2`.

## 2. Historias de Usuario y Tareas Planeadas

| HU | Historia de Usuario | Story Points | Responsable | Entregable Técnico |
| :--- | :--- | :---: | :--- | :--- |
| HU-08 | Validación Transaccional de Stock | 5 | Kevin Andres Rosero Mestizo | `PedidoService.java` (`@Transactional`), `StockInsuficienteException.java` |
| HU-10 | Emisión de Orden de Compra y Notificación (Patrón Observer) | 8 | Jhon Stiven Rivas Angulo | `Pedido.java`, `DetallePedido.java`, `PedidoController.java`, `PedidoCreadoEvent.java`, `PedidoCreadoListener.java`, `CosechaPublicadaListener.java` |
| HU-14 | Pipeline CI/CD Completo y Cobertura JaCoCo >= 60% | 5 | Reinaldo Daniel Niño Belalcazar & Luis Eduardo Vera Orejuela | `FlujoEndToEndIntegrationTest.java`, `pom.xml` (`minimum 0.60`), `.github/workflows/cd.yml`, `Dockerfile` |
| **Total** | | **18 SP** | | |
