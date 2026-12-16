package br.com.coutinho.despesas.controller;

import br.com.coutinho.despesas.dto.DespesaDTO;
import br.com.coutinho.despesas.dto.ResumoDespesaDTO;
import br.com.coutinho.despesas.entity.Categoria;
import br.com.coutinho.despesas.entity.Despesa;
import br.com.coutinho.despesas.repository.DespesaRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/despesas")
public class DespesaController {
    private final DespesaRepository despesaRepository;

    public DespesaController(DespesaRepository despesaRepository) {
        this.despesaRepository = despesaRepository;
    }

    @PostMapping
    public Despesa save(@RequestBody Despesa despesa) {
        return despesaRepository.save(despesa);
    }

    @GetMapping
    public List<Despesa> findAll() {
        return despesaRepository.findAll();
    }


    @GetMapping("/top/categoria")
    public List<ResumoDespesaDTO> topDespesasPorCategoria() {
        return despesaRepository.topDespesasPorCategoria();
    }
}
