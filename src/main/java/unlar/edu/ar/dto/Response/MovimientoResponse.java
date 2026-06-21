package unlar.edu.ar.dto.Response;

import java.time.LocalDateTime;

public class MovimientoResponse {

    @SuppressWarnings("unused")
    private Long id;
    @SuppressWarnings("unused")
    private String producto;
    @SuppressWarnings("unused")
    private String tipoMovimiento;
    @SuppressWarnings("unused")
    private Integer cantidad;
    @SuppressWarnings("unused")
    private LocalDateTime fecha;
    @SuppressWarnings("unused")
    private String motivo;

    public MovimientoResponse() {
    }

    public MovimientoResponse(Long id, String producto,
                              String tipoMovimiento,
                              Integer cantidad,
                              LocalDateTime fecha,
                              String motivo) {
        this.id = id;
        this.producto = producto;
        this.tipoMovimiento = tipoMovimiento;
        this.cantidad = cantidad;
        this.fecha = fecha;
        this.motivo = motivo;
    }

    // Generá los getters y setters
}