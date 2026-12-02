# Planificación del Sprint 0 — Configuración Inicial (Readiness)

**Fecha:** 16 de septiembre de 2026. **Participantes:** Jhon Stiven Rivas Angulo (Scrum Master), Reinaldo Daniel Niño Belalcazar (Product Owner), Kevin Andres Rosero Mestizo (Developer) y Luis Eduardo Vera Orejuela (Developer).

## 1. Objetivo del Sprint 0 (Sprint Goal)

> **"Dejar el repositorio de AgroValle Connect listo para trabajar en equipo con control de calidad automatizado desde el primer commit: Maven con Java 17, Checkstyle, Husky pre-commit, Definition of Done firmado y Product Backlog priorizado en GitHub Projects."**

El Sprint 0 no entrega funcionalidad al usuario final ni suma Story Points; establece el estado de preparación (*readiness*) del equipo y los límites de flujo en el tablero Kanban (**WIP Limits:** `In Progress <= 3`, `Code Review / Testing <= 2`).

## 2. Tareas Planeadas

| # | Tarea | Responsable | Entregable Técnico |
| :---: | :--- | :--- | :--- |
| 1 | Inicializar proyecto Spring Boot 3.2.5 con Java 17 y Maven Wrapper | Jhon Stiven Rivas Angulo | `pom.xml`, `mvnw`, `mvnw.cmd`, `AgroValleConnectApplication.java` |
| 2 | Configurar auditoría de estilo Google Java Style y hooks pre-commit | Jhon Stiven Rivas Angulo | `checkstyle.xml`, `package.json`, `.husky/pre-commit` |
| 3 | Definir exclusiones de compilación y carpetas de IDE en control de versiones | Luis Eduardo Vera Orejuela | `.gitignore`, `.gitattributes` |
| 4 | Redactar y firmar el contrato de calidad Definition of Done (ISO/IEC 25010) | Equipo completo | `docs/dod.md` |
| 5 | Priorizar Product Backlog inicial (MoSCoW) y configurar tablero con WIP Limits | Reinaldo Daniel Niño Belalcazar | `BACKLOG.md`, `README.md`, GitHub Projects (`projects/4`) |
