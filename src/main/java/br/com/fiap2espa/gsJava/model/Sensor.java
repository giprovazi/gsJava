package br.com.fiap2espa.gsJava.model;

import br.com.fiap2espa.gsJava.util.TipoSensor;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Sensor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private TipoSensor tipo;

    private Double valorAtual;

    @ManyToOne
    @JoinColumn(name = "satelite_id")
    private Satelite satelite;



}
