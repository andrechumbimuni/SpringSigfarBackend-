package sigfarbackend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProcesarPedidoRequest {
    private Long idCliente;
    private String modalidadEnvio;
    private String medioPago;
}
