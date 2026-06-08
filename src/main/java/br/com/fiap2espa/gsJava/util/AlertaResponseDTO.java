package br.com.fiap2espa.gsJava.util;

import br.com.fiap2espa.gsJava.model.Alerta;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public record AlertaResponseDTO(Long id, String mensagem, NivelRisco nivelRisco, LocalDateTime localDateTime, String sensorNome, String sateliteNome) {
    public static AlertaResponseDTO fromEntity(Alerta alerta){
        return new AlertaResponseDTO(alerta.getId(), alerta.getMensagem(), alerta.getNivelRisco(), alerta.getLocalDateTime(), alerta.getSensor().getNome(), alerta.getSensor().getSatelite().getNome());
    }

    @Override
    public String toString() {
        return """
            
            ================= ALERTA =================
            ID: %d
            Mensagem: %s
            Nível de Risco: %s
            Data/Hora: %s
            Sensor: %s
            Satélite: %s
            ==========================================
            """.formatted(
                id,
                mensagem,
                nivelRisco,
                localDateTime.format(
                        DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")
                ),
                sensorNome,
                sateliteNome
        );
    }
}
