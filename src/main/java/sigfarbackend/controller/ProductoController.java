package sigfarbackend.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sigfarbackend.model.Producto;
import sigfarbackend.service.ProductoService;
import sigfarbackend.util.ErrorResponse;
import java.util.List;

@RestController
@RequestMapping(path = "api/v1/producto")
public class ProductoController {
    private final Logger logger = LoggerFactory.getLogger(this.getClass());
    @Autowired
    private ProductoService productoService;
     @GetMapping
    public ResponseEntity<?> obtenerTodos() {
         logger.info("obtener todos los productos");
         try {
             List<Producto> productos = productoService.obtenerTodos();
             return ResponseEntity.ok(productos);
         } catch (Exception e) {
             logger.error("Error al obtener productos", e);
             return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                     .body(ErrorResponse.builder()
                             .message(e.getMessage()).build()
                     );
         }
     }
     @GetMapping("/{id}")
     public ResponseEntity<?> obtenerPorId(Long id) {
         logger.info(">obtener producto id: {}", id);
         try {
             Producto producto = productoService.obtenerPorId(id);
             return  ResponseEntity.ok(producto);
         } catch (Exception e) {
             logger.error("Error al obtener producto por id", e);
             return ResponseEntity.status(HttpStatus.NOT_FOUND)
                     .body(ErrorResponse.builder()
                             .message(e.getMessage())
                             .build()
                     );
         }
     }

}
