package config;

import jdk.jfr.Category;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import model.Categoria;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import repository.CategoriaRepository;
import repository.LibroRepository;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Slf4j
@Component
@RequiredArgsConstructor

public class DataInitializer implements CommandLineRunner {

    private final CategoriaRepository categoriaRepository;
    private final LibroRepository libroRepository;


    @Override
    public void run (String...arg) {
        if (categoriaRepository.count() > 0) {
            log.info(">>> DataInitializer: la BD" + "ya tiene datos, se omite la carga inicial.");
        }

        log.info(">>> DataInitializer: "+ "BD vacia detetada, insertando datos de prueba...");

        Categoria prog = categoriaRepository.save(new Categoria(null, "Programacion", "Libros de lenguaje y frameworks"));
        Categoria bd = categoriaRepository.save(new Categoria(null, "Base de datos", "SQL, NoSql y diseño de datos"));



    }

}
