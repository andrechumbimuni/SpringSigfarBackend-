package sigfarbackend.controller;



import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import sigfarbackend.dto.AgregarItemRequest;
import sigfarbackend.dto.PedidoResponse;
import sigfarbackend.dto.ProcesarPedidoRequest;
import sigfarbackend.service.PedidoDeVentaService;
import sigfarbackend.util.ErrorResponse;

@RestController
@RequestMapping(path = "api/v1/pedidodeventa")

public class PedidoDeVentaController {
    private final Logger logger = LoggerFactory.getLogger(this.getClass());
    @Autowired
    private PedidoDeVentaService pedidoDeVentaService;
    @GetMapping("/carrito/{idCliente}")
    public ResponseEntity<?> obtenerCarrito(@PathVariable Long idCliente){
        logger.info(">obtener carrito para cliente id: " + idCliente);
        try {
            PedidoResponse response = pedidoDeVentaService.obtenerCarritoPorCliente(idCliente);
            if (response == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(ErrorResponse.builder().message("No existe un carrito activo para el cliente ID: " + idCliente).build());
            }
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            logger.error("Error al obtener carrito", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().message(e.getMessage()).build());
        }
    }
    @PostMapping("/carrito")
    public ResponseEntity<?>agregarAlCarrito(@RequestBody AgregarItemRequest request) {
        logger.info("&gt;agregar al carrito " + request.toString());
        try {
            PedidoResponse response = pedidoDeVentaService.agregarItemAlCarrito(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e) {
            logger.error("Error al agregar al carrito", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ErrorResponse.builder().message(e.getMessage()).build());
        }
    }
    @PostMapping("/procesar")
    public ResponseEntity<?> procesarVenta(@RequestBody ProcesarPedidoRequest request) {
        logger.info(">procesar venta " + request.toString());
        try {
            PedidoResponse response = pedidoDeVentaService.procesarVenta(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
    } catch (Exception e) {
        logger.error("Error al procesar venta", e);
        return ResponseEntity.status(HttpStatus.CONFLICT)
            .body(ErrorResponse.builder().message(e.getMessage()).build());
        }
    }
}
