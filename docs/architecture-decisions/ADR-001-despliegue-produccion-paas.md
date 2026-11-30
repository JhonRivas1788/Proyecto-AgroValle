# ADR-001: Arquitectura de Despliegue Continuo en PaaS y PostgreSQL Cloud

- **Estado:** Aceptado
- **Fecha:** 2026-11
- **Autores:** Celula Scrum Grupo 3 (Jhon Stiven Rivas, Reinaldo Nino, Kevin Rosero, Luis Vera)

## Contexto
La entrega final del Tercer Corte exige una URL publica activa respondiendo `HTTP 200 OK` en `/api/v1/estado`, migraciones controladas por Flyway en PostgreSQL 3FN y despliegue continuo automatizado desde `main` sin exponer credenciales en el repositorio.

## Decision
1. Utilizar un entorno **PaaS gestionado (Render / Railway)** ejecutando el artefacto JAR de Java 17 compilado por Maven.
2. Alojar la base de datos **PostgreSQL 3FN** en la nube (Neon / Supabase / Render PostgreSQL) con ejecucion automatica de `V1__schema_inicial.sql` mediante Flyway (`spring.jpa.hibernate.ddl-auto=validate`).
3. Inyectar `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`, `JWT_SECRET` y `DEPLOY_HOOK_URL` exclusivamente mediante variables de entorno y **GitHub Secrets**.

## Consecuencias
- Cero credenciales quemadas en `application.yml` o `application-prod.yml`.
- Despliegue automatizado en cada `push` a `main` tras superar las puertas de calidad de `ci.yml` y `cd.yml`.
