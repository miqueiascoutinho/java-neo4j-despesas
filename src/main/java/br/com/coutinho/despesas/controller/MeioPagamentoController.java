package br.com.coutinho.despesas.controller;

import br.com.coutinho.despesas.entity.MeioPagamento;
import br.com.coutinho.despesas.repository.MeioPagamentoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/meio-pagamento")
public class MeioPagamentoController {
    private final MeioPagamentoRepository meioPagamentoRepository;

    public MeioPagamentoController(MeioPagamentoRepository meioPagamentoRepository) {
        this.meioPagamentoRepository = meioPagamentoRepository;
    }

    @GetMapping
    public List<MeioPagamento> findAll() {
        return meioPagamentoRepository.findAll();
    }

    @PostMapping
    public MeioPagamento save(@RequestBody MeioPagamento meioPagamento) {
        return meioPagamentoRepository.save(meioPagamento);
    }
}
