package sigfarbackend.controller;

import sigfarbackend.model.Insumo;
import sigfarbackend.service.InsumoService;
import sigfarbackend.util.ErrorResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping(path = "api/v1/insumo")
public class InsumoController {
    private final Logger logger = LoggerFactory.getLogger(this.getClass());
    @Autowired
    private InsumoService insumoService;
    @GetMapping public ResponseEntity<?> obtenerTodos() {
        logger.info(">obtener todos los insumos");
        try {
            List<Insumo> insumos = insumoService.obtenerTodos();
            return ResponseEntity.ok(insumos);
        } catch (Exception e) {
            logger.error("Error al obtener insumos", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().message(e.getMessage()).build());
        }
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {
        logger.info(">obtener insumo id: " + id);
        try {
            Insumo insumo = insumoService.obtenerPorId(id);
            return ResponseEntity.ok(insumo);
        } catch (Exception e) {
            logger.error("Error al obtener insumo", e);
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ErrorResponse.builder().message(e.getMessage()).build());
        }
    }
}
