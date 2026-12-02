package sigfarbackend.dto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CotizacionResponse {
    private Long idCotizacion;
    private String nroCotizacion;
    private String nroReceta;
    private LocalDate fechaCotizacion;
    private BigDecimal costoInsumos;
    private BigDecimal costoPreparacion;
    private BigDecimal totalCotizar;
    private Integer vigenciaHoras;
    private String observaciones;
    private String estado;
    private List<DetalleCotizacionResponse> detalles;
}