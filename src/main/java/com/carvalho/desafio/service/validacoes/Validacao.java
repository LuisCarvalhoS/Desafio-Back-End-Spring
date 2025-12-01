package com.carvalho.desafio.service.validacoes;

import com.carvalho.desafio.dto.TransacaoRequest;

public interface Validacao {
    void validar(TransacaoRequest request);
}
