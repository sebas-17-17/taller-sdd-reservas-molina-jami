# HU-02 · Cancelar una reserva

**Como** estudiante **quiero** cancelar mis reservas **para** liberar el horario reservado cuando ya no necesite utilizarlo.

## Criterios de aceptación

- **CA-06 · Cancelación a tiempo.** Dado que un estudiante tiene una reserva propia, cuando solicita cancelarla con al menos 1 hora de anticipación al inicio, entonces el sistema cancela la reserva, libera el laboratorio en ese horario y la reserva deja de contar para el límite de reservas del estudiante. Se permite cancelar exactamente 1 hora antes.
- **CA-07 · Cancelación tardía.** Dado que un estudiante tiene una reserva propia, cuando intenta cancelarla con menos de 1 hora de anticipación al inicio, entonces el sistema rechaza la cancelación con el mensaje «Solo se puede cancelar con al menos 1 hora de anticipación».
- **CA-08 · Reserva de otra persona.** Dado que existe una reserva perteneciente a otro estudiante, cuando un estudiante intenta cancelarla, entonces el sistema rechaza la cancelación con el mensaje «Solo quien hizo la reserva puede cancelarla».
- **CA-09 · Reserva inexistente.** Dado que no existe una reserva con el identificador indicado, cuando un estudiante intenta cancelarla, entonces el sistema rechaza la cancelación con el mensaje «La reserva no existe».

## Fuera de alcance

- Modificación y reprogramación de reservas existentes.
