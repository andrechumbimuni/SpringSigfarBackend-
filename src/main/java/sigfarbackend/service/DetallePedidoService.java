package sigfarbackend.service;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sigfarbackend.dto.AgregarItemRequest;
import sigfarbackend.dto.DetalleResponse;
import sigfarbackend.model.DetallePedido;
import sigfarbackend.model.PedidoDeVenta;
import sigfarbackend.model.Producto;
import sigfarbackend.repository.DetallePedidoRepository;
import sigfarbackend.repository.ProductoRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DetallePedidoService {
    @Autowired
    private DetallePedidoRepository detallePedidoRepository;

    @Autowired
    private ProductoRepository productoRepository;
    @Transactional
    public DetallePedido agregarItem(PedidoDeVenta pedido, AgregarItemRequest request){
        Producto producto = productoRepository.findById(request.getIdProducto())
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con ID: " + request.getIdProducto()));
        BigDecimal subtotal = producto.getPrecioUnitario().multiply(BigDecimal.valueOf(request.getCantidad()));
        DetallePedido detalle = DetallePedido.builder()
                .pedido(pedido)
                .producto(producto)
                .cantidad(request.getCantidad())
                .precioUnitario(producto.getPrecioUnitario())
                .subtotal(subtotal)
                .build();
        return detallePedidoRepository.save(detalle);
    }
    public List<DetallePedido> obtenerDetallesPorPedido(Long idPedido) {
        return detallePedidoRepository.findByPedidoIdPedido(idPedido);
    }
    @Transactional
    public void eliminarItem(Long idDetalle) {
        detallePedidoRepository.deleteById(idDetalle);
    }
    public List<DetalleResponse> mapearADetalleResponses(List<DetallePedido> detalles) {
        return detalles.stream()
                .map(d -> DetalleResponse.builder()
                        .idDetalle(d.getIdDetalle())
                        .idProducto(d.getProducto().getIdProducto())
                        .nombreProducto(d.getProducto().getNombreProducto())
                        .cantidad(d.getCantidad())
                        .precioUnitario(d.getPrecioUnitario())
                        .subtotal(d.getSubtotal())
                        .build())
                .collect(Collectors.toList());
    }
}
