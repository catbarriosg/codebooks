package controller;

import lombok.RequiredArgsConstructor;
import model.Categoria;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import service.CategoriaService;

import java.util.List;

@RestController
@RequestMapping("/api/categoria")
@RequiredArgsConstructor

public class CategoriaController {
    private final CategoriaService CategoriaService;

    @GetMapping
    public ResponseEntity<List<Categoria>> obtenerTodas(){
        return
                ResponseEntity.ok(
                        CategoriaService.obtenerTodas());

    }


}
