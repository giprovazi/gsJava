package br.com.fiap2espa.gsJava.model;

import br.com.fiap2espa.gsJava.util.TipoSatelite;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@AllArgsConstructor
@NoArgsConstructor
public class Satelite {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private Double altitude;

    @Column(nullable = false)
    private String orbita;

    @Enumerated(EnumType.STRING)
    private TipoSatelite tipoSatelite;

    public String coletarDados(){
        return "Dados sendo coletados...";
    };


}
