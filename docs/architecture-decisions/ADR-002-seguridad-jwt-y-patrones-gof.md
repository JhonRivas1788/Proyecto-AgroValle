# ADR-002: Seguridad Stateless con JWT y Desacoplamiento mediante Strategy y Observer

- **Estado:** Aceptado
- **Fecha:** 2026-11

## Contexto
El sistema requiere autenticar agricultores y comerciantes urbanos sin estado en servidor, calcular tarifas de transporte variables por municipio del Valle del Cauca y notificar eventos de negocio sin acoplar los servicios principales.

## Decision
1. Implementar **Spring Security Stateless** con tokens **JWT** firmados con HMAC-SHA (`JwtUtil` + `JwtAuthenticationFilter`).
2. Aplicar el patron **GoF Strategy** (`EstrategiaFlete`) con inyeccion por constructor de todas las estrategias municipales en `CalculadoraFleteService` para cumplir con el principio Abierto/Cerrado (OCP).
3. Aplicar el patron **GoF Observer** mediante `ApplicationEventPublisher` y `@EventListener` (`PedidoCreadoListener`, `CosechaPublicadaListener`).

## Consecuencias
- Agregar un nuevo municipio del Valle del Cauca solo requiere crear una nueva clase `@Component` que implemente `EstrategiaFlete`, sin modificar `PedidoService`.
