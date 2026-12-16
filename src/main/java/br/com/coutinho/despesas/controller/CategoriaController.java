package br.com.coutinho.despesas.controller;

import br.com.coutinho.despesas.dto.CategoriaDTO;
import br.com.coutinho.despesas.dto.CategoriaRootDTO;
import br.com.coutinho.despesas.entity.Categoria;
import br.com.coutinho.despesas.repository.CategoriaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/categorias")
public class CategoriaController {
    private final CategoriaRepository categoriaRepository;

    public CategoriaController(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CategoriaDTO criar(@RequestBody CategoriaDTO categoria) {

        var input = toEntity(categoria);
        return toDto(categoriaRepository.save(input));
    }

    @GetMapping
    public List<CategoriaDTO> listar() {
        return toDto(categoriaRepository.findAll());
    }

    @GetMapping("/root")
    public List<CategoriaRootDTO> listarRoot() {
        return categoriaRepository.listarCategoriasRoot();
    }

    private static Categoria toEntity(CategoriaDTO categoriaDTO) {
        if (categoriaDTO == null) {
            return null;
        }
        return new Categoria(categoriaDTO.id(), categoriaDTO.nome(), toEntity(categoriaDTO.categoriaPai()));
    }

    private static CategoriaDTO toDto(Categoria categoria) {
        if (categoria == null) {
            return null;
        }
        return new CategoriaDTO(categoria.getId(), categoria.getNome(), toDto(categoria.getCategoriaPai()));
    }

    private static List<CategoriaDTO> toDto(List<Categoria> categorias) {
        if (categorias == null) {
            return null;
        }
        return categorias.stream().map(CategoriaController::toDto).toList();
    }
}
