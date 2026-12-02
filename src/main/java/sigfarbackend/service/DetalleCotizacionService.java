package sigfarbackend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sigfarbackend.dto.DetalleCotizacionResponse;
import sigfarbackend.model.Cotizacion;
import sigfarbackend.model.DetalleCotizacion;
import sigfarbackend.model.Insumo;
import sigfarbackend.repository.DetalleCotizacionRepository;
import sigfarbackend.repository.InsumoRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DetalleCotizacionService {
    @Autowired
    private DetalleCotizacionRepository detalleCotizacionRepository;
    @Autowired
    private InsumoRepository insumoRepository;
    @Transactional
    public DetalleCotizacion guardarDetalle(Cotizacion cotizacion, Long idInsumo, BigDecimal cantidadRequerida) {
        Insumo insumo = insumoRepository.findById(idInsumo)
                .orElseThrow(() -> new RuntimeException("Insumo no encontrado: " + idInsumo));
        BigDecimal subtotal = insumo.getPrecioUnitario().multiply(cantidadRequerida);
        DetalleCotizacion detalle = DetalleCotizacion.builder()
                .cotizacion(cotizacion)
                .insumo(insumo)
                .cantidadRequerida(cantidadRequerida)
                .subtotalInsumo(subtotal)
                .build();
        return detalleCotizacionRepository.save(detalle);
    }
    public List<DetalleCotizacion> obtenerPorCotizacion(Long idCotizacion) {
        return detalleCotizacionRepository.findByCotizacionIdCotizacion(idCotizacion);
    }
    @Transactional
    public void eliminarDetalle(Long idDetalle) {
        detalleCotizacionRepository.deleteById(idDetalle);
    }
    @Transactional
    public void limpiarPorCotizacion(Long idCotizacion) {
        detalleCotizacionRepository.deleteByCotizacionIdCotizacion(idCotizacion);
    }
    public List<DetalleCotizacionResponse> mapearADetallesResponse(List<DetalleCotizacion> detalles){
        return detalles.stream()
                .map(d -> DetalleCotizacionResponse.builder()
                        .idDetalleCot(d.getIdDetalleCot())
                        .idInsumo(d.getInsumo().getIdInsumo())
                        .nombreInsumo(d.getInsumo().getNombreInsumo())
                        .cantidadRequerida(d.getCantidadRequerida())
                        .precioUnitario(d.getInsumo().getPrecioUnitario())
                        .subtotalInsumo(d.getSubtotalInsumo())
                        .build())
                .collect(Collectors.toList());
    }
}