package sigfarbackend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PedidoResponse {
    private Long idPedido;
    private String nroPedido;
    private Long idCliente;
    private BigDecimal subtotal;
    private BigDecimal flete;
    private BigDecimal total;
    private String modalidadEnvio;
    private String medioPago;
    private String estado;
    private List<DetalleResponse> detalles;
}
