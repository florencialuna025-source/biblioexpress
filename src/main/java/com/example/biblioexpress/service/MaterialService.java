package com.example.biblioexpress.service;
import java.util.Collection;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import com.example.biblioexpress.dto.MaterialResponse;
import com.example.biblioexpress.model.Material;
import com.example.biblioexpress.repository.BibliotecaRepository;

@Service
public class MaterialService {

    private final BibliotecaRepository repository;

    public MaterialService(BibliotecaRepository repository) {
        this.repository = repository;
    }

    public Collection<MaterialResponse> listarMateriales() {
        return repository.getMateriales().values().stream()
                .map(MaterialResponse::new)
                .collect(Collectors.toList());
    }

    public Collection<MaterialResponse> listarMaterialesDisponibles() {
        return repository.getMateriales().values().stream()
                .filter(Material::isDisponible)
                .map(MaterialResponse::new)
                .collect(Collectors.toList());
    }

    public MaterialResponse buscarPorCodigo(String codigo) {
        Material material = repository.getMateriales().get(codigo);

        if (material == null) {
            return null;
        }

        return new MaterialResponse(material);
    }
}
