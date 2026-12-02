package sigfarbackend.service;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sigfarbackend.dto.EvaluacionRecetaRequest;
import sigfarbackend.model.RecetaMedica;
import sigfarbackend.repository.RecetaMedicaRepository;

import java.util.List;

@Service
public class RecetaMedicaService {
    @Autowired
    private RecetaMedicaRepository recetaMedicaRepository;
    public List<RecetaMedica> obtenerPendientes(){
        return recetaMedicaRepository.findByEstado("PENDIENTE_DE_VALIDACION");
    }
    public RecetaMedica obtenerPorNroReceta(String nroReceta) {
        return recetaMedicaRepository.findByNroReceta(nroReceta)
                .orElseThrow(() -> new RuntimeException("Receta no encontrada: " + nroReceta));
    }
    @Transactional
    public RecetaMedica aprobarReceta(String nroReceta, EvaluacionRecetaRequest request) {
        RecetaMedica receta = obtenerPorNroReceta(nroReceta);
        receta.setEstado("EVALUACION_APROBADA");
        receta.setNroCotizacion(request.getNroCotizacion());
        return recetaMedicaRepository.save(receta);
    }
    @Transactional
    public RecetaMedica rechazarReceta(String nroReceta, EvaluacionRecetaRequest request) {
        RecetaMedica receta = obtenerPorNroReceta(nroReceta);
        receta.setEstado("RECHAZADO");
        return recetaMedicaRepository.save(receta);
    }
}
