package sigfarbackend.controller;

import sigfarbackend.dto.EvaluacionRecetaRequest;
import sigfarbackend.model.RecetaMedica;
import sigfarbackend.service.RecetaMedicaService;
import sigfarbackend.util.ErrorResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping(path = "api/v1/receta")
public class RecetaMedicaController {
    private final Logger logger = LoggerFactory.getLogger(this.getClass());
    @Autowired private RecetaMedicaService recetaMedicaService;
    @GetMapping("/pendientes")
    public ResponseEntity<?> obtenerPendientes(){
        logger.info(">obtener recetas pendientes");
        try {
            List<RecetaMedica> pendientes = recetaMedicaService.obtenerPendientes();
            return ResponseEntity.ok(pendientes);
        } catch (Exception e){
            logger.error("Error al obtener recetas pendientes",e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().message(e.getMessage()).build());
        }
    }

    @GetMapping("/{nroReceta}")
    public ResponseEntity<?> obtenerPorNroReceta(@PathVariable String nroReceta) {
        logger.info(">obtener receta: " + nroReceta);
        try {
            RecetaMedica receta = recetaMedicaService.obtenerPorNroReceta(nroReceta);
            return ResponseEntity.ok(receta);
        } catch (Exception e) {
            logger.error("Error al obtener receta", e);
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ErrorResponse.builder().message(e.getMessage()).build());
        }
    }
    @PutMapping("/{nroReceta}/aprobar")
    public ResponseEntity<?> aprobarReceta(@PathVariable String nroReceta, @RequestBody EvaluacionRecetaRequest request) {
        logger.info("&gt;aprobar receta: " + nroReceta);
        try {
            RecetaMedica receta = recetaMedicaService.aprobarReceta(nroReceta, request);
            return ResponseEntity.ok(receta);
        } catch (Exception e) {
            logger.error("Error al aprobar receta", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().message(e.getMessage()).build());
        }
    }
    @PutMapping("/{nroReceta}/rechazar")
    public ResponseEntity<?> rechazarReceta(@PathVariable String nroReceta, @RequestBody EvaluacionRecetaRequest request) {
        logger.info(">rechazar receta: " + nroReceta);
        try {
            RecetaMedica receta = recetaMedicaService.rechazarReceta(nroReceta, request);
            return ResponseEntity.ok(receta);
        } catch (Exception e) {
            logger.error("Error al rechazar receta", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().message(e.getMessage()).build());
        }
    }
}
