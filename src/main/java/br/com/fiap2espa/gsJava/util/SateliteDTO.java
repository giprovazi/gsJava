package br.com.fiap2espa.gsJava.util;

import br.com.fiap2espa.gsJava.model.Satelite;

public record SateliteDTO(
        String nome,
        Double altitude,
        String orbita,
        TipoSatelite tipoSatelite
) {
}
