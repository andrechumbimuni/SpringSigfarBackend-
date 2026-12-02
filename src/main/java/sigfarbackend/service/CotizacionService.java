package sigfarbackend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sigfarbackend.dto.CotizacionRequest;
import sigfarbackend.dto.CotizacionResponse;
import sigfarbackend.dto.InsumoBorradorRequest;
import sigfarbackend.dto.ItemInsumoRequest;
import sigfarbackend.model.Cotizacion;
import sigfarbackend.model.DetalleCotizacion;
import sigfarbackend.repository.CotizacionRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class CotizacionService {
    @Autowired
    private CotizacionRepository cotizacionRepository;
    @Autowired private DetalleCotizacionService detalleCotizacionService;
    @Transactional
    public CotizacionResponse agregarInsumoBorrador(InsumoBorradorRequest request) {
        Cotizacion cotizacion = cotizacionRepository.findByNroRecetaAndEstado(request.getNroReceta(), "BORRADOR")
                .orElseGet(() -> {
                    long correlativo = cotizacionRepository.count() + 1;
                return cotizacionRepository.save(Cotizacion.builder()
                        .nroCotizacion(String.format("COT-BORRADOR-%03d", correlativo))
                        .nroReceta(request.getNroReceta())
                        .fechaCotizacion(LocalDate.now())
                        .costoInsumos(BigDecimal.ZERO)
                        .costoPreparacion(BigDecimal.ZERO)
                        .totalCotizar(BigDecimal.ZERO)
                        .vigenciaHoras(48)
                        .estado("BORRADOR")
                        .build());
                });
        detalleCotizacionService.guardarDetalle(cotizacion, request.getIdInsumo(), request.getCantidadRequerida());
        List<DetalleCotizacion> detalles = detalleCotizacionService.obtenerPorCotizacion(cotizacion.getIdCotizacion());
        BigDecimal costoInsumos = detalles.stream()
                .map(DetalleCotizacion::getSubtotalInsumo)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        cotizacion.setCostoInsumos(costoInsumos);
        cotizacion.setTotalCotizar(costoInsumos.add(cotizacion.getCostoPreparacion()));
        cotizacionRepository.save(cotizacion);
        return construirResponse(cotizacion, detalles);
    }
    @Transactional
    public CotizacionResponse generarCotizacionOficial(CotizacionRequest request) {
        Cotizacion borrador = cotizacionRepository.findByNroRecetaAndEstado(request.getNroReceta(), "BORRADOR")
                .orElse(null);
        long idCot = (borrador != null) ? borrador.getIdCotizacion() : (cotizacionRepository.count() + 1);
        String nroOficial = String.format("COT-%03d", idCot);

        Cotizacion cotizacion = (borrador != null) ? borrador : new Cotizacion();
        cotizacion.setNroCotizacion(nroOficial);
        cotizacion.setFechaCotizacion(LocalDate.now());
        cotizacion.setNroReceta(request.getNroReceta());
        cotizacion.setCostoPreparacion(request.getCostoPreparacion() != null ? request.getCostoPreparacion() : BigDecimal.ZERO);
        cotizacion.setVigenciaHoras(request.getVigenciaHoras() != null ? request.getVigenciaHoras() : 48);
        cotizacion.setObservaciones(request.getObservaciones());
        cotizacion.setEstado("EMITIDA");
        if (borrador == null) {
            cotizacion.setCostoInsumos(BigDecimal.ZERO);
            cotizacion.setTotalCotizar(BigDecimal.ZERO);
            cotizacion = cotizacionRepository.save(cotizacion);
            if (request.getInsumos() != null) {
                for (ItemInsumoRequest item : request.getInsumos()){
                    detalleCotizacionService.guardarDetalle(cotizacion, item.getIdInsumo(), item.getCantidadRequerida());
                }
            }
        }
        List<DetalleCotizacion> detalles = detalleCotizacionService.obtenerPorCotizacion(cotizacion.getIdCotizacion());
        BigDecimal costoInsumos = detalles.stream()
                .map(DetalleCotizacion::getSubtotalInsumo)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        cotizacion.setCostoInsumos(costoInsumos);
        cotizacion.setTotalCotizar(costoInsumos.add(cotizacion.getCostoPreparacion()));
        cotizacionRepository.save(cotizacion);
        return construirResponse(cotizacion, detalles);
    }
    @Transactional
    public void cancelarBorrador(String nroReceta) {
        cotizacionRepository.findByNroRecetaAndEstado(nroReceta, "BORRADOR").ifPresent(c -> {
            detalleCotizacionService.limpiarPorCotizacion(c.getIdCotizacion());
            cotizacionRepository.delete(c);
        });
    }
    private CotizacionResponse construirResponse(Cotizacion cotizacion, List<DetalleCotizacion> detalles){
        return CotizacionResponse.builder()
                .idCotizacion(cotizacion.getIdCotizacion())
                .nroCotizacion(cotizacion.getNroCotizacion())
                .nroReceta(cotizacion.getNroReceta())
                .fechaCotizacion(cotizacion.getFechaCotizacion())
                .costoInsumos(cotizacion.getCostoInsumos())
                .costoPreparacion(cotizacion.getCostoPreparacion())
                .totalCotizar(cotizacion.getTotalCotizar())
                .vigenciaHoras(cotizacion.getVigenciaHoras())
                .observaciones(cotizacion.getObservaciones())
                .estado(cotizacion.getEstado())
                .detalles(detalleCotizacionService.mapearADetallesResponse(detalles))
                .build();
    }
}
