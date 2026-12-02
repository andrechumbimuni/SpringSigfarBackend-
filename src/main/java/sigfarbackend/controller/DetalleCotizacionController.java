package sigfarbackend.controller;

import sigfarbackend.service.DetalleCotizacionService;
import sigfarbackend.util.ErrorResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping(path = "api/v1/detallecotizacion")
public class DetalleCotizacionController {
    private final Logger logger = LoggerFactory.getLogger(this.getClass());
    @Autowired
    private DetalleCotizacionService detalleCotizacionService;

    @DeleteMapping("/{idDetalle}")
    public ResponseEntity<?> eliminarDetalle(@PathVariable Long idDetalle) {
        logger.info(">eliminar detalle cotizacion id: " + idDetalle);
        try {
            detalleCotizacionService.eliminarDetalle(idDetalle);
            return ResponseEntity.ok("Insumo eliminado del detalle de la cotización.");
        } catch (Exception e) {
            logger.error("Error al eliminar detalle de cotización", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().message(e.getMessage()).build());
        }
    }
}