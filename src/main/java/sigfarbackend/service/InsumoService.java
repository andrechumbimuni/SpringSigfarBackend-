package sigfarbackend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sigfarbackend.model.Insumo;
import sigfarbackend.repository.InsumoRepository;

import java.util.List;

@Service
public class InsumoService {
    @Autowired
    private InsumoRepository insumoRepository;
    public List<Insumo> obtenerTodos(){
        return insumoRepository.findAll();
    }
    public Insumo obtenerPorId(Long idInsumo){
        return insumoRepository.findById(idInsumo)
                .orElseThrow(()-> new RuntimeException("Insumo no encontrado con ID: "+ idInsumo));
    }
}
