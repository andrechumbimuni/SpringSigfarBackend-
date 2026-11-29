package sigfarbackend.model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Builder;
import java.math.BigDecimal;

@Entity
@Table(name = "producto")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

 public class Producto {
 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 @Column(name = "id_producto", nullable = false)
 private Long idProducto;
 @Column(name = "nombre_producto", nullable = false, length = 150)
 private String nombreProducto;
 @Column(name = "precio_unitario", nullable = false, precision = 10, scale = 2)
 private BigDecimal precioUnitario; @Column(name = "stock_disponible", nullable = false)
 private Integer stockDisponible;
}