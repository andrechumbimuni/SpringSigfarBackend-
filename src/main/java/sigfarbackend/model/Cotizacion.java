package sigfarbackend.model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder; import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDate;
@Entity
@Table(name = "cotizacion")
@Data @Builder
@NoArgsConstructor
@AllArgsConstructor
public class Cotizacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cotizacion", nullable = false)
    private Long idCotizacion;
    @Column(name = "nro_cotizacion", nullable = false, unique = true, length = 50)
    private String nroCotizacion;
    @Column(name = "nro_receta", nullable = false, length = 50)
    private String nroReceta;
    @Column(name = "fecha_cotizacion", nullable = false)
    private LocalDate fechaCotizacion;
    @Column(name = "costo_insumos", nullable = false, precision = 10, scale = 2)
    private BigDecimal costoInsumos;
    @Column(name = "costo_preparacion", nullable = false, precision = 10, scale = 2)
    private BigDecimal costoPreparacion;
    @Column(name = "total_cotizar", nullable = false, precision = 10, scale = 2)
    private BigDecimal totalCotizar;
    @Column(name = "vigencia_horas", nullable = false)
    private Integer vigenciaHoras;
    @Column(columnDefinition = "TEXT")
    private String observaciones;
    @Column(nullable = false, length = 30)
    private String estado;
}