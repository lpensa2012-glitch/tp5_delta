package unlar.edu.ar.dto.Response;

public class AlertaStockResponse {

    @SuppressWarnings("unused")
    private Long productoId;
    @SuppressWarnings("unused")
    private String producto;
    @SuppressWarnings("unused")
    private Integer stockActual;
    @SuppressWarnings("unused")
    private String nivel;

    public AlertaStockResponse() {
    }

    public AlertaStockResponse(Long productoId,
                               String producto,
                               Integer stockActual,
                               String nivel) {
        this.productoId = productoId;
        this.producto = producto;
        this.stockActual = stockActual;
        this.nivel = nivel;
    }

    // Generá los getters y setters
}