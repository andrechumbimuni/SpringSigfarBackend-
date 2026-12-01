package sigfarbackend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AgregarItemRequest {
    private Long idCliente;
    private Long idProducto;
    private Integer cantidad;
}
