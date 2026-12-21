# Plan técnico · HU-02

## Decisiones

- Clase `ServicioReservas`: se agrega el método `public void cancelar(int idReserva, String estudiante, LocalDateTime ahora)`.
- Manejo de la hora actual: no se llama a `LocalDateTime.now()`. La hora actual se recibe en el parámetro `ahora` para comparar contra el inicio de la reserva y permitir fijar fechas en las pruebas (principio 6 de la constitución).
- Al cancelar una reserva válida (CA-06), se elimina de la lista de reservas en memoria, por lo que el horario del laboratorio queda libre y la reserva deja de contar para el límite por estudiante.
- Regla de excepciones (alineada con HU-01):
  - **Dato inválido (CA-09 · reserva inexistente):** lanza `IllegalArgumentException` con el mensaje «La reserva no existe».
  - **Conflicto con el estado (CA-07 · cancelación tardía):** lanza `IllegalStateException` con el mensaje «Solo se puede cancelar con al menos 1 hora de anticipación».
  - **Conflicto con el estado (CA-08 · reserva de otra persona):** lanza `IllegalStateException` con el mensaje «Solo quien hizo la reserva puede cancelarla».
- Constante `HORAS_ANTICIPACION_CANCELACION = 1` para no repetir números en el código.

## Pruebas

- Archivo `src/test/java/reservas/CancelarTest.java`, con al menos una prueba por criterio de CA-06 a CA-09 usando fechas fijas (`LocalDateTime.of(...)`), incluyendo el caso límite de cancelar exactamente 1 hora antes en CA-06 y verificando que se libera el horario y el límite del estudiante.
