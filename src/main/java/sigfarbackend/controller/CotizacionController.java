package sigfarbackend.controller;

import sigfarbackend.dto.CotizacionRequest;
import sigfarbackend.dto.CotizacionResponse;
import sigfarbackend.dto.InsumoBorradorRequest;
import sigfarbackend.service.CotizacionService;
import sigfarbackend.service.DetalleCotizacionService;
import sigfarbackend.util.ErrorResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "api/v1/cotizacion")
public class CotizacionController {
    private final Logger logger = LoggerFactory.getLogger(this.getClass());
    @Autowired
    private CotizacionService cotizacionService;
    @Autowired
    private DetalleCotizacionService detalleCotizacionService;
    @PostMapping("/borrador/insumo")
    public ResponseEntity<?> agregarInsumoBorrador(@RequestBody InsumoBorradorRequest request) {
        logger.info(">agregar insumo a borrador: " + request.toString());
        try {
            CotizacionResponse response = cotizacionService.agregarInsumoBorrador(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e) {
            logger.error("Error al agregar insumo borrador", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().message(e.getMessage()).build());
        }
    }
    @DeleteMapping("/borrador/insumo/{idDetalle}")
    public ResponseEntity<?> eliminarInsumoBorrador(@PathVariable Long idDetalle) {
        logger.info(">eliminar detalle borrador id: " + idDetalle);
        try {
            detalleCotizacionService.eliminarDetalle(idDetalle);
            return ResponseEntity.ok("Insumo eliminado del borrador.");
        } catch (Exception e) {
            logger.error("Error al eliminar insumo borrador", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().message(e.getMessage()).build());
        }
    }
    @PostMapping
    public ResponseEntity<?> generarCotizacionOficial(@RequestBody CotizacionRequest request) {
        logger.info(">generar cotizacion oficial: " + request.toString());
        try {
            CotizacionResponse response = cotizacionService.generarCotizacionOficial(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e) {
            logger.error("Error al generar cotizacion", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().message(e.getMessage()).build());
        }
    }
    @DeleteMapping("/borrador/{nroReceta}")
    public ResponseEntity<?> cancelarBorrador(@PathVariable String nroReceta) {
        logger.info(">cancelar borrador para receta: " + nroReceta);
        try {
            cotizacionService.cancelarBorrador(nroReceta);
            return ResponseEntity.ok("Borrador cancelado correctamente.");
        } catch (Exception e) {
            logger.error("Error al cancelar borrador", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().message(e.getMessage()).build());
        }
    }
}
