package com.example.Copa.Controller;

import com.example.Copa.Model.Selecao;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/selecoes")
@RequiredArgsConstructor


public class SelecaoController {

    private final SelecaoRepository selecaoRepository;
    @GetMapping
    public List<Selecao> listar() {
        return selecaoRepository.findAll();
    }
    @PostMapping
    public ResponseEntity<Selecao> cadastrar(@Valid @RequestBody Selecao
                                                     selecao) {
        return ResponseEntity.status(201).body(selecaoRepository.save(selecao));
    }
}
}
