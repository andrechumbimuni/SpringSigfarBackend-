package sigfarbackend.model; import jakarta.persistence.*;
import lombok.AllArgsConstructor; import lombok.Builder;
import lombok.Data; import lombok.NoArgsConstructor;
import java.math.BigDecimal; @Entity @Table(name = "detallecotizacion")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DetalleCotizacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_detalle_cot", nullable = false)
    private Long idDetalleCot;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_cotizacion", referencedColumnName = "id_cotizacion", nullable = false)
    private Cotizacion cotizacion;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_insumo", referencedColumnName = "id_insumo", nullable = false)
    private Insumo insumo;
    @Column(name = "cantidad_requerida", nullable = false, precision = 10, scale = 4)
    private BigDecimal cantidadRequerida;
    @Column(name = "subtotal_insumo", nullable = false, precision = 10, scale = 2)
private BigDecimal subtotalInsumo;
}