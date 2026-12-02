package sigfarbackend.dto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DetalleCotizacionResponse {
    private Long idDetalleCot;
    private Long idInsumo;
    private String nombreInsumo;
    private BigDecimal cantidadRequerida;
    private BigDecimal precioUnitario;
    private BigDecimal subtotalInsumo;
}