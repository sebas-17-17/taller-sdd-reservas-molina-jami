# Tareas · HU-02 Cancelar una reserva

## Pruebas (`src/test/java/reservas/CancelarTest.java`)

- [ ] Escribir prueba para CA-06: cancelar una reserva propia con al menos 1 hora de anticipación (incluyendo exactamente 1 hora antes), verificando que se libera el laboratorio y el límite del estudiante
- [ ] Escribir prueba para CA-07: rechazar cancelación tardía con menos de 1 hora de anticipación y verificar excepción y mensaje exacto
- [ ] Escribir prueba para CA-08: rechazar cancelación de una reserva de otro estudiante y verificar excepción y mensaje exacto
- [ ] Escribir prueba para CA-09: rechazar cancelación de una reserva inexistente y verificar excepción y mensaje exacto

## Implementación (`ServicioReservas.java`)

- [ ] Implementar `cancelar(int idReserva, String estudiante, LocalDateTime ahora)` en `ServicioReservas` cubriendo CA-06, CA-07, CA-08 y CA-09
- [ ] Verificar que `CancelarTest.java` incluya `// Verifica: CA-xx` en cada prueba y que el pipeline termine en verde (9 de 9)
