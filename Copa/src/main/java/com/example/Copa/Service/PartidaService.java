package com.example.Copa.Service;

import com.example.Copa.Model.Partida;
import com.example.Copa.Model.Selecao;
import com.example.Copa.repository.PartidaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class PartidaService {


    private final PartidaRepository partidaRepository;
    private final SelecaoRepository selecaoRepository;
    public Partida registrar(Partida partida) {
        Selecao selecao =
                selecaoRepository.findById(partida.getSelecao().getId())
                        .orElseThrow(() -> new RuntimeException("Seleção não encontrada"));
        if (selecao.getJogadoresDisponiveis() < partida.getQuantidade()) {
            throw new RuntimeException("Quantidade indisponível de jogadores");
        }
        selecao.setJogadoresDisponiveis(
                selecao.getJogadoresDisponiveis() - partida.getQuantidade()
        );
        selecaoRepository.save(selecao);
        partida.setSelecao(selecao);
        return partidaRepository.save(partida);
    }
}