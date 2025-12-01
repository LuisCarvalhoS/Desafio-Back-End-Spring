package com.carvalho.desafio.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.carvalho.desafio.domain.Transacao;
import com.carvalho.desafio.dto.TransacaoRequest;
import com.carvalho.desafio.service.validacoes.Validacao;

@Service
public class TransacaoService {

    private final List<Transacao> transacoes = new ArrayList<>();

    private final List<Validacao> validacoes;

    public TransacaoService(List<Validacao> validacoes) {
        this.validacoes = validacoes;
    }

    public void salvar(TransacaoRequest request) {
        validacoes.forEach(v -> v.validar(request));
        transacoes.add(new Transacao(request.valor(), request.dataHora()));
    }

    public void deletar() {
        transacoes.clear();
    }

    public List<Transacao> getTransacaos() {
        return transacoes;
    }
    
}
