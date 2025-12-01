package com.carvalho.desafio.service.validacoes.impl;

import org.springframework.stereotype.Component;

import com.carvalho.desafio.dto.TransacaoRequest;
import com.carvalho.desafio.exception.FormularioInvalidoException;
import com.carvalho.desafio.service.validacoes.Validacao;

@Component
public class ValidaCamposPreenchidosImpl implements Validacao{
    @Override
    public void validar(TransacaoRequest request) {
        if(request.valor() == null || request.dataHora() == null) {
            throw new FormularioInvalidoException("Campo valor ou dataHora não foram preenchidos!");
        }
    }
}
