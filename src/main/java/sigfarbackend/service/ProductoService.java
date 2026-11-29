package sigfarbackend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sigfarbackend.model.Producto;
import sigfarbackend.repository.ProductoRepository;

import java.util.List;

@Service
public class ProductoService {
    @Autowired
    private ProductoRepository productoRepository;
    public List<Producto> obtenerTodos(){
        return productoRepository.findAll();
    }
    public Producto obtenerPorId(Long idProducto) {
        return productoRepository.findById(idProducto).orElseThrow(() -> new RuntimeException("Producto no encontrado por id: "+ idProducto));
    }
}
