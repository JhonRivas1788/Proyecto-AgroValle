# Sprint de Diseño Review — AgroValle Connect

**Fecha:** 28 de septiembre de 2026. **Participantes:** Jhon Stiven Rivas Angulo (Scrum Master), Reinaldo Daniel Niño Belalcazar (Product Owner), Kevin Andres Rosero Mestizo (Developer) y Luis Eduardo Vera Orejuela (Developer).

## 1. Resultado

Se aprobó el diseño técnico integral del sistema: modelo de base de datos relacional en 3FN con 7 municipios del Valle del Cauca y 4 categorías agrícolas, especificación IEEE 29148 y arquitectura desacoplada por capas.

## 2. Entregables Verificados

| Entregable | Estado | Evidencia Técnica en el Repositorio |
| :--- | :---: | :--- |
| Especificación SyRS IEEE 29148 y matriz comparativa BDD | Hecho | `docs/requirements/ieee-29148-syrs-agrovalle.md`, `docs/ieee29148-req01.md` |
| Diagramas Entidad-Relación (DER) normalizados en 3FN | Hecho | `docs/diseno/modelo-datos-der.png`, `docs/diseno/modelo-entidad-relacion.png` |
| Script SQL de tablas, restricciones `CHECK` y datos iniciales | Hecho | `docs/diseno/schema.sql` y `V1__schema_inicial.sql` |
| Documento de arquitectura MVC en 4 capas y patrones GoF | Hecho | `docs/diseno/arquitectura-mvc-gof.md` |
