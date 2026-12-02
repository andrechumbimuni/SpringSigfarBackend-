package sigfarbackend.dto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EvaluacionRecetaRequest {
    private String nroCotizacion;
    private String observacionesQF;
    private String motivoRechazo;
}