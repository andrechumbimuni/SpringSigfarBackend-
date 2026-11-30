package sigfarbackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sigfarbackend.model.PedidoDeVenta;

import java.util.Optional;

@Repository
public interface PedidoDeVentaRepository extends JpaRepository<PedidoDeVenta, Long> {
    Optional<PedidoDeVenta> findByIdClienteAndEstado(Long idCliente, String estado);
}
