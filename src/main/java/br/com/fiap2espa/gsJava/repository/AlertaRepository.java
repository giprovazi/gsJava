package br.com.fiap2espa.gsJava.repository;

import br.com.fiap2espa.gsJava.model.Alerta;
import br.com.fiap2espa.gsJava.util.NivelRisco;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AlertaRepository extends JpaRepository<Alerta, Long> {
    List<Alerta> findBySensorSateliteId(Long sateliteId);
    List<Alerta> findBySensorId(Long sensorId);
    List<Alerta> findByNivelRiscoOrderByLocalDateTimeDesc(NivelRisco nivelRisco);
}
