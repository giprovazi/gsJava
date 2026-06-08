package br.com.fiap2espa.gsJava.util;

public record SensorDTO(
        String nome,
        TipoSensor tipo,
        Long idSatelite
) {
}
