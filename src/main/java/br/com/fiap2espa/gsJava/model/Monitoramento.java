package br.com.fiap2espa.gsJava.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class Monitoramento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime dataHora;

    private Integer sensoresAnalisados;

    private Integer alertasGerados;


    @ManyToOne
    @JoinColumn(name = "satelite_id")
    private Satelite satelite;

}
