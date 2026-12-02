package sigfarbackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sigfarbackend.model.DetalleCotizacion;

import java.util.List;

@Repository
public interface DetalleCotizacionRepository extends JpaRepository<DetalleCotizacion, Long> {
    List<DetalleCotizacion> findByCotizacionIdCotizacion(Long IdCotizacion);
    void deleteByCotizacionIdCotizacion(Long IdCotizacion);
}
