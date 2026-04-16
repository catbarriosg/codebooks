package service;

import lombok.RequiredArgsConstructor;
import model.Categoria;
import org.springframework.stereotype.Service;
import repository.CategoriaRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoriaService {
    private final CategoriaRepository categoriaRepository;

    public List<Categoria> obtenerTodas(){ return categoriaRepository.findAll();
    }


}
