package com.carvalho.desafio.service;

import java.time.OffsetDateTime;
import java.util.DoubleSummaryStatistics;
import java.util.List;

import org.springframework.stereotype.Service;

import com.carvalho.desafio.domain.Transacao;
import com.carvalho.desafio.dto.EstatisticaResponse;

@Service
public class EstatisticaService {

    private final TransacaoService service;

    public EstatisticaService(TransacaoService service) {
        this.service = service;
    }

    public EstatisticaResponse obterMetricas() {
        OffsetDateTime ultimos60segundos = OffsetDateTime.now().minusSeconds(60);
        List<Transacao> transacoesFiltradas = service.getTransacaos().stream()
                .filter(t -> t.getDataHora().isAfter(ultimos60segundos)).toList();

        DoubleSummaryStatistics estatisticas = transacoesFiltradas.stream()
                .mapToDouble(Transacao::getValor)
                .summaryStatistics();

        double max = estatisticas.getCount() > 0 ? estatisticas.getMax() : 0.0;
        double min = estatisticas.getCount() > 0 ? estatisticas.getMin() : 0.0;
        return new EstatisticaResponse(
                estatisticas.getCount(),
                estatisticas.getSum(),
                estatisticas.getAverage(),
                min,
                max);

    }
}
