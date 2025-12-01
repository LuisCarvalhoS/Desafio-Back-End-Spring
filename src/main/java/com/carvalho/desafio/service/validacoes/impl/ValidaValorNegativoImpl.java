package com.carvalho.desafio.service.validacoes.impl;

import org.springframework.stereotype.Component;

import com.carvalho.desafio.dto.TransacaoRequest;
import com.carvalho.desafio.exception.ValorNegativoException;
import com.carvalho.desafio.service.validacoes.Validacao;

@Component
public class ValidaValorNegativoImpl implements Validacao {

    @Override
    public void validar(TransacaoRequest request) {
        boolean numeroNegativo = request.valor() < 0;

        if (numeroNegativo) {
            throw new ValorNegativoException("Valor negativo!");
        }
    }
}
