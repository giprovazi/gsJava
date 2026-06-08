package br.com.fiap2espa.gsJava.util;

import br.com.fiap2espa.gsJava.model.Sensor;

public record SensorResponseDTO(Long id, String nome, TipoSensor tipo, Double valorAtual, String nomeSatelite) {
    public static SensorResponseDTO fromEntity(Sensor sensor){
        return new SensorResponseDTO(sensor.getId(), sensor.getNome(), sensor.getTipo(), sensor.getValorAtual(), sensor.getSatelite().getNome());
    }

    @Override
    public String toString() {
        return """
            
            ================= SENSOR =================
            ID: %d
            Nome: %s
            Tipo: %s
            Valor Atual: %.2f
            Satélite: %s
            ==========================================
            """.formatted(
                id,
                nome,
                tipo,
                valorAtual,
                nomeSatelite
        );
    }
}
