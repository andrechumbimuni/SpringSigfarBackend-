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
public class CotizacionRequest {
    private String nroReceta;
    private BigDecimal costoPreparacion;
    private Integer vigenciaHoras;
    private String observaciones;
    private List<ItemInsumoRequest> insumos;

}