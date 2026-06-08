package br.com.fiap2espa.gsJava.util;

import br.com.fiap2espa.gsJava.model.Satelite;

public record SateliteResponseDTO(Long id, String nome, Double altitude, String orbita, TipoSatelite tipoSatelite) {
    public static SateliteResponseDTO fromEntity(Satelite satelite){
        return new SateliteResponseDTO(satelite.getId(), satelite.getNome(), satelite.getAltitude(), satelite.getOrbita(), satelite.getTipoSatelite());
    }

    @Override
    public String toString() {
        return """
            
            ================= SATÉLITE =================
            ID: %d
            Nome: %s
            Tipo: %s
            Altitude: %.2f km
            Órbita: %s
            ============================================
            """.formatted(
                id,
                nome,
                tipoSatelite,
                altitude,
                orbita
        );
    }
}
