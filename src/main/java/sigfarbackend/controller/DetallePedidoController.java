package sigfarbackend.controller;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sigfarbackend.service.DetallePedidoService;
import sigfarbackend.util.ErrorResponse;
@RestController
@RequestMapping(path = "api/v1/detallepedido")
public class DetallePedidoController {
    private final Logger logger = LoggerFactory.getLogger(this.getClass());
    @Autowired
    private DetallePedidoService detallePedidoService;
    @DeleteMapping("/{idDetalle}")
    public ResponseEntity<?> eliminarItem(@PathVariable Long idDetalle) {
        logger.info(">eliminar detalle id: " + idDetalle);
        try {
            detallePedidoService.eliminarItem(idDetalle);
            return ResponseEntity.ok("Detalle eliminado correctamente.");
        } catch (Exception e) {
            logger.error("Error al eliminar detalle", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().message(e.getMessage()).build());
        }
    }
}
