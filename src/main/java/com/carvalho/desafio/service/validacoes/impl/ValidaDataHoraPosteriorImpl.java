package com.carvalho.desafio.service.validacoes.impl;

import java.time.OffsetDateTime;

import org.springframework.stereotype.Component;

import com.carvalho.desafio.dto.TransacaoRequest;
import com.carvalho.desafio.exception.DataHoraFuturoException;
import com.carvalho.desafio.service.validacoes.Validacao;

@Component
public class ValidaDataHoraPosteriorImpl implements Validacao {
    @Override
    public void validar(TransacaoRequest request) {

        boolean dataFutura = request.dataHora().isAfter(OffsetDateTime.now());

        if (dataFutura) {
            throw new DataHoraFuturoException("Campo dataHora informado inválido!");
        }
    }
}
