package sigfarbackend.model;

import jakarta.persistence.*;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "recetamedica")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RecetaMedica {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_receta", nullable = false)
    private Long idReceta;
    @Column(name = "nro_receta", nullable = false, unique = true, length = 50)
    private String nroReceta;
    @Column(name = "id_cliente", nullable = false)
    private Long idCliente;
    @Column(name = "fecha_emision", nullable = false)
    private LocalDate fechaEmision;
    @Column(nullable = false, length = 100)
    private String medico;
    @Column(nullable = false, length = 10)
    private String cmp;
    @Column(nullable = false, columnDefinition = "TEXT")
    private String prescripcion;
    @Column(nullable = false, columnDefinition = "TEXT")
    private String posologia;
    @Column(nullable = false, length = 30)
    private String estado;
    @Column(name = "nro_cotizacion", length = 50)
    private String nroCotizacion;
}
