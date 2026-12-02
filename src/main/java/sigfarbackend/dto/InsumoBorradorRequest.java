package sigfarbackend.dto;
import lombok.AllArgsConstructor;
import lombok.Builder; import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InsumoBorradorRequest {
    private String nroReceta;
    private Long idInsumo;
    private BigDecimal cantidadRequerida;
}