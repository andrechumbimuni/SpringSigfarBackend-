package sigfarbackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sigfarbackend.model.RecetaMedica;

import java.util.Optional;
import java.util.List;
@Repository
public interface RecetaMedicaRepository extends JpaRepository<RecetaMedica,Long> {
    List<RecetaMedica> findByEstado(String estado);
    Optional<RecetaMedica> findByNroReceta(String nroReceta);
}
