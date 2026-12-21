package reservas;

import java.time.LocalDateTime;
import org.junit.Test;
import static org.junit.Assert.*;

public class CancelarTest {

    @Test
    public void cancelarReservaConUnaHoraDeAnticipacion() {
        // Verifica: CA-06
        ServicioReservas servicio = new ServicioReservas();

        LocalDateTime inicio = LocalDateTime.of(2027, 1, 15, 10, 0);
        LocalDateTime ahora = LocalDateTime.of(2027, 1, 15, 9, 0);

        Reserva reserva = servicio.reservar("Dylan", "LAB-01", inicio, 1);
        servicio.reservar("Dylan", "LAB-02", inicio.plusHours(2), 1);

        assertEquals(2, servicio.reservasDe("Dylan").size());
        assertFalse(servicio.estaLibre("LAB-01", inicio, inicio.plusHours(1)));

        servicio.cancelar(reserva.getId(), "Dylan", ahora);

        assertNull(servicio.buscar(reserva.getId()));
        assertTrue(servicio.estaLibre("LAB-01", inicio, inicio.plusHours(1)));
        assertEquals(1, servicio.reservasDe("Dylan").size());

        Reserva nuevaReserva = servicio.reservar("Dylan", "LAB-01", inicio, 1);

        assertNotNull(nuevaReserva);
        assertEquals(2, servicio.reservasDe("Dylan").size());
    }

    @Test
    public void rechazarCancelacionConMenosDeUnaHoraDeAnticipacion() {
        // Verifica: CA-07
        ServicioReservas servicio = new ServicioReservas();

        LocalDateTime inicio = LocalDateTime.of(2027, 1, 15, 10, 0);
        LocalDateTime ahora = LocalDateTime.of(2027, 1, 15, 9, 1);

        Reserva reserva = servicio.reservar("Dylan", "LAB-01", inicio, 1);

        try {
            servicio.cancelar(reserva.getId(), "Dylan", ahora);
            fail("Se esperaba una IllegalStateException");
        } catch (IllegalStateException e) {
            assertEquals(
                "Solo se puede cancelar con al menos 1 hora de anticipación",
                e.getMessage()
            );
        }

        assertNotNull(servicio.buscar(reserva.getId()));
        assertFalse(servicio.estaLibre("LAB-01", inicio, inicio.plusHours(1)));
        assertEquals(1, servicio.reservasDe("Dylan").size());
    }

    @Test
    public void rechazarCancelacionDeReservaDeOtroEstudiante() {
        // Verifica: CA-08
        ServicioReservas servicio = new ServicioReservas();

        LocalDateTime inicio = LocalDateTime.of(2027, 1, 15, 10, 0);
        LocalDateTime ahora = LocalDateTime.of(2027, 1, 15, 8, 0);

        Reserva reserva = servicio.reservar("Dylan", "LAB-01", inicio, 1);

        try {
            servicio.cancelar(reserva.getId(), "Sebastian", ahora);
            fail("Se esperaba una IllegalStateException");
        } catch (IllegalStateException e) {
            assertEquals(
                "Solo quien hizo la reserva puede cancelarla",
                e.getMessage()
            );
        }

        assertNotNull(servicio.buscar(reserva.getId()));
        assertFalse(servicio.estaLibre("LAB-01", inicio, inicio.plusHours(1)));
        assertEquals(1, servicio.reservasDe("Dylan").size());
    }

    @Test
    public void rechazarCancelacionDeReservaInexistente() {
        // Verifica: CA-09
        ServicioReservas servicio = new ServicioReservas();

        LocalDateTime ahora = LocalDateTime.of(2027, 1, 15, 8, 0);
        int idInexistente = 999;

        try {
            servicio.cancelar(idInexistente, "Dylan", ahora);
            fail("Se esperaba una IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertEquals("La reserva no existe", e.getMessage());
        }
    }
}
