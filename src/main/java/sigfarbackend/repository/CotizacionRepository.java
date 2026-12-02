package sigfarbackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sigfarbackend.model.Cotizacion;

import java.util.Optional;

@Repository
public interface CotizacionRepository extends JpaRepository<Cotizacion, Long> {
    Optional<Cotizacion> findByNroRecetaAndEstado(String nroReceta, String estado);
    Optional<Cotizacion> findByNroReceta(String nroReceta);
}
