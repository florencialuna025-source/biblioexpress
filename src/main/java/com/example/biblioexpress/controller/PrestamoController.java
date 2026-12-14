
package com.example.biblioexpress.controller;

import com.example.biblioexpress.dto.DniRequestDTO;
import com.example.biblioexpress.dto.DevolucionRequest;
import com.example.biblioexpress.dto.PrestamoRequest;
import com.example.biblioexpress.service.PrestamoService;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api")
public class PrestamoController {

    private final PrestamoService prestamoService;

    public PrestamoController(PrestamoService prestamoService) {
        this.prestamoService = prestamoService;
    }

    // POST /api/prestamos/prestar
    @PostMapping("/prestamos/prestar")
    public String prestar(@RequestBody PrestamoRequest request) {

        return prestamoService.prestarMaterial(
                request.getCodigoMaterial(),
                request.getIdSocio()
        );
    }

    // POST /api/prestamos/devolver
    @PostMapping("/prestamos/devolver")
    public String devolver(@RequestBody DevolucionRequest request) {

        return prestamoService.devolverMaterial(
                request.getCodigoMaterial(),
                request.getIdSocio(),
                request.getDiasAtraso(),
                request.getTipoEstrategia()
        );
    }

    // POST /api/socios/depurar-duplicados
    @PostMapping("/socios/depurar-duplicados")
    public Set<String> depurarDuplicados(@RequestBody DniRequestDTO request) {

        return prestamoService.depurarDnis(request.getDnis());
    }
}
