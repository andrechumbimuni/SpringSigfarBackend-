package sigfarbackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sigfarbackend.model.Insumo;
@Repository
public interface InsumoRepository extends JpaRepository<Insumo, Long> {
}
