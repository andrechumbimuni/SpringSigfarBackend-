package sigfarbackend.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "pedidodeventa")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PedidoDeVenta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pedido", nullable = false)
    private Long idPedido;
    @Column(name = "nro_pedido", nullable = false, unique = true, length = 50)
    private String nroPedido;
    @Column(name = "id_cliente", nullable = false)
    private Long idCliente;
    @Column(name = "fecha_pedido", nullable = false)
    private LocalDateTime fechaPedido;
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal subtotal;
    @Column(precision = 10, scale = 2)
    private BigDecimal flete;
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal total;
    @Column(name = "modalidad_envio", length = 50)
    private String modalidadEnvio;
    @Column(name = "medio_pago", length = 50)
    private String medioPago;
    @Column(nullable = false, length = 30)
    private String estado;
}
