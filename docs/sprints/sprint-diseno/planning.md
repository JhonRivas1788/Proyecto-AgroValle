# Planificación del Sprint de Diseño — Arquitectura MVC y Modelado 3FN

**Fecha:** 24 de septiembre de 2026. **Participantes:** Jhon Stiven Rivas Angulo (Scrum Master), Reinaldo Daniel Niño Belalcazar (Product Owner), Kevin Andres Rosero Mestizo (Developer) y Luis Eduardo Vera Orejuela (Developer).

## 1. Objetivo del Sprint de Diseño

> **"Definir la arquitectura empresarial MVC en 4 capas, el esquema relacional normalizado en Tercera Forma Normal (3FN), la especificación de requisitos bajo IEEE 29148 y los contratos REST con DTOs antes de construir los casos de uso."**

## 2. Tareas Planeadas

| # | Tarea | Responsable | Entregable Técnico |
| :---: | :--- | :--- | :--- |
| 1 | Redactar Especificación de Requisitos de Software (SyRS) y escenarios BDD | Reinaldo Daniel Niño Belalcazar | `docs/requirements/ieee-29148-syrs-agrovalle.md`, `docs/ieee29148-req01.md` |
| 2 | Diseñar modelo entidad-relación en Tercera Forma Normal (8 tablas) | Kevin Andres Rosero Mestizo | `docs/diseno/modelo-datos-der.png`, `docs/diseno/modelo-entidad-relacion.png` |
| 3 | Escribir script DDL relacional con datos semilla del Valle del Cauca | Luis Eduardo Vera Orejuela | `docs/diseno/schema.sql`, `src/main/resources/db/migration/V1__schema_inicial.sql` |
| 4 | Definir arquitectura MVC en 4 capas y patrones GoF (`Strategy` y `Observer`) | Jhon Stiven Rivas Angulo | `docs/diseno/arquitectura-mvc-gof.md` |
