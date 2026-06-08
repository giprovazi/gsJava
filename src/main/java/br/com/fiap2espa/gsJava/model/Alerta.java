package br.com.fiap2espa.gsJava.model;

import br.com.fiap2espa.gsJava.util.NivelRisco;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class Alerta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String mensagem;

    @Enumerated(EnumType.STRING)
    private NivelRisco nivelRisco;

    @Column(nullable = false)
    private LocalDateTime localDateTime;

    @ManyToOne
    @JoinColumn(name = "sensor_id")
    private Sensor sensor;
}
