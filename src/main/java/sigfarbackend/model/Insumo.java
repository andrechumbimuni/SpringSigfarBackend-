package sigfarbackend.model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder; import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
@Entity
@Table(name = "insumo")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Insumo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_insumo", nullable = false)
    private Long idInsumo;
    @Column(name = "nombre_insumo", nullable = false, length = 150)
    private String nombreInsumo;
    @Column(name = "precio_unitario", nullable = false, precision = 10, scale = 2)
    private BigDecimal precioUnitario;
    @Column(name = "stock_insumo", nullable = false)
    private Integer stockInsumo;
}