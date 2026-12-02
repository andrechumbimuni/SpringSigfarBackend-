package sigfarbackend.service;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sigfarbackend.dto.AgregarItemRequest;
import sigfarbackend.dto.PedidoResponse;
import sigfarbackend.dto.ProcesarPedidoRequest;
import sigfarbackend.model.DetallePedido;
import sigfarbackend.model.PedidoDeVenta;
import sigfarbackend.model.Producto;
import sigfarbackend.repository.PedidoDeVentaRepository;
import sigfarbackend.repository.ProductoRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
@Service
public class PedidoDeVentaService {
    @Autowired
    private PedidoDeVentaRepository pedidoDeVentaRepository;
    @Autowired
    private DetallePedidoService detallePedidoService;
    @Autowired
    private ProductoRepository productoRepository;
    public PedidoResponse obtenerCarritoPorCliente(Long idCliente) {
        PedidoDeVenta pedido = pedidoDeVentaRepository.findByIdClienteAndEstado(idCliente, "EN_CARRITO")
                .orElse(null);
        if (pedido == null) return null;
        List<DetallePedido> detalles = detallePedidoService.obtenerDetallesPorPedido(pedido.getIdPedido());
        return construirResponse(pedido, detalles);
    }
    @Transactional
    public PedidoResponse agregarItemAlCarrito(AgregarItemRequest request) {
        PedidoDeVenta pedido = pedidoDeVentaRepository.findByIdClienteAndEstado(request.getIdCliente(), "EN_CARRITO")
                .orElseGet(() -> {
                        long siguienteCorrelativo = pedidoDeVentaRepository.count() + 1;
                        String nroBorrador = String.format("BORRADOR-%03d", siguienteCorrelativo);
                        return pedidoDeVentaRepository.save(PedidoDeVenta.builder()
                                .idCliente(request.getIdCliente())
                                .fechaPedido(LocalDate.now())
                                .subtotal(BigDecimal.ZERO)
                                .flete(BigDecimal.ZERO)
                                .total(BigDecimal.ZERO)
                                .estado("EN_CARRITO")
                                .build());
                });
        detallePedidoService.agregarItem(pedido, request);
        List<DetallePedido> detalles = detallePedidoService.obtenerDetallesPorPedido(pedido.getIdPedido());
        BigDecimal nuevoSubtotal = detalles.stream()
                .map(DetallePedido::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        pedido.setSubtotal(nuevoSubtotal);
        pedido.setTotal(nuevoSubtotal);
        pedidoDeVentaRepository.save(pedido);
        return construirResponse(pedido, detalles);
    }
    @Transactional
    public PedidoResponse procesarVenta(ProcesarPedidoRequest request) {
        PedidoDeVenta pedido = pedidoDeVentaRepository.findByIdClienteAndEstado(request.getIdCliente(), "EN_CARRITO")
                .orElseThrow(() -> new RuntimeException("No existe un carrito activo para el cliente ID: " + request.getIdCliente()));
        List<DetallePedido> detalles = detallePedidoService.obtenerDetallesPorPedido(pedido.getIdPedido());
        for (DetallePedido det : detalles) {
            Producto prod = det.getProducto();
            if (prod.getStockDisponible() < det.getCantidad()) {
                throw new RuntimeException("Stock insuficiente para: " + prod.getNombreProducto());
            }
            prod.setStockDisponible(prod.getStockDisponible() - det.getCantidad());
            productoRepository.save(prod);
        }
        BigDecimal flete = "Delivery".equalsIgnoreCase(request.getModalidadEnvio()) ? new BigDecimal("5.00") : BigDecimal.ZERO;
        String nroOficial = String.format("PED-%03d",pedido.getIdPedido());

        pedido.setNroPedido(nroOficial);
        pedido.setFechaPedido(LocalDate.now());
        pedido.setModalidadEnvio(request.getModalidadEnvio());
        pedido.setMedioPago(request.getMedioPago());
        pedido.setFlete(flete);
        pedido.setTotal(pedido.getSubtotal().add(flete));
        pedido.setEstado("PAGADO");
        pedidoDeVentaRepository.save(pedido);
        return construirResponse(pedido, detalles);
    }
    private PedidoResponse construirResponse(PedidoDeVenta pedido, List<DetallePedido> detalles) {
        return PedidoResponse.builder()
                .idPedido(pedido.getIdPedido())
                .nroPedido(pedido.getNroPedido())
                .idCliente(pedido.getIdCliente())
                .subtotal(pedido.getSubtotal())
                .flete(pedido.getFlete())
                .total(pedido.getTotal())
                .modalidadEnvio(pedido.getModalidadEnvio())
                .medioPago(pedido.getMedioPago())
                .estado(pedido.getEstado())
                .detalles(detallePedidoService.mapearADetalleResponses(detalles))
                .build();
    }

}
