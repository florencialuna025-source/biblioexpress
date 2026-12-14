
package com.example.biblioexpress.controller;

import com.example.biblioexpress.dto.MaterialResponse;
import com.example.biblioexpress.service.MaterialService;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("/api/materiales")
public class MaterialController {

    private final MaterialService materialService;

    public MaterialController(MaterialService materialService) {
        this.materialService = materialService;
    }

    @GetMapping
    public Collection<MaterialResponse> listar() {
        return materialService.listarMateriales();
    }

    @GetMapping("/disponibles")
    public Collection<MaterialResponse> listarDisponibles() {
        return materialService.listarMaterialesDisponibles();
    }

    @GetMapping("/{codigo}")
    public MaterialResponse buscarPorCodigo(@PathVariable String codigo) {
        return materialService.buscarPorCodigo(codigo);
    }
}
