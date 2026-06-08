package br.com.fiap2espa.gsJava.util;

import br.com.fiap2espa.gsJava.model.Monitoramento;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public record MonitoramentoResponseDTO(Long id, String nomeSatelite, LocalDateTime dataHora, Integer sensoresAnalisados, Integer alertasGerados) {
    public static MonitoramentoResponseDTO fromEntity(Monitoramento monitoramento){
        return new MonitoramentoResponseDTO(monitoramento.getId(), monitoramento.getSatelite().getNome(), monitoramento.getDataHora(), monitoramento.getSensoresAnalisados(), monitoramento.getAlertasGerados());
    }

    @Override
    public String toString() {
        return """
            
            ================= MONITORAMENTO =================
            ID: %d
            Satélite: %s
            Data/Hora: %s
            Sensores Analisados: %d
            Alertas Gerados: %d
            ================================================
            """.formatted(
                id,
                nomeSatelite,
                dataHora.format(
                        DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")
                ),
                sensoresAnalisados,
                alertasGerados
        );
    }
}
