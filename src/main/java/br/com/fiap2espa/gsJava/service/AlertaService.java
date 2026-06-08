package br.com.fiap2espa.gsJava.service;

import br.com.fiap2espa.gsJava.exception.RecursoNaoEncontradoException;
import br.com.fiap2espa.gsJava.model.Alerta;
import br.com.fiap2espa.gsJava.model.Sensor;
import br.com.fiap2espa.gsJava.repository.AlertaRepository;
import br.com.fiap2espa.gsJava.repository.SensorRepository;
import br.com.fiap2espa.gsJava.util.AlertaResponseDTO;
import br.com.fiap2espa.gsJava.util.NivelRisco;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.function.LongFunction;

@Service
public class AlertaService {
    private final AlertaRepository repository;
    private final SensorRepository repositorySensor;

    public AlertaService(AlertaRepository repository, SensorRepository repositorySensor){
        this.repository = repository;
        this.repositorySensor = repositorySensor;
    }

    public List<AlertaResponseDTO> listarTodos(){
        return repository.findAll().stream().map(AlertaResponseDTO::fromEntity).toList();
    }

    public AlertaResponseDTO buscarPorId(Long id){
        return AlertaResponseDTO.fromEntity(repository.findById(id).orElseThrow(()-> new RecursoNaoEncontradoException("Alerta não encontrado")));
    }

    public List<AlertaResponseDTO> buscarAlertasPorSatelite(Long id){

        return repository.findBySensorSateliteId(id)
                .stream()
                .map(AlertaResponseDTO::fromEntity)
                .toList();
    }

    public List<AlertaResponseDTO> buscarAlertasPorSensor(Long id){
        return repository.findBySensorId(id)
                .stream()
                .map(AlertaResponseDTO::fromEntity)
                .toList();
    }

    public List<AlertaResponseDTO> buscarAlertasCriticos(){
        return repository
                .findByNivelRiscoOrderByLocalDateTimeDesc(
                        NivelRisco.CRITICO
                )
                .stream()
                .map(AlertaResponseDTO::fromEntity)
                .toList();
    }

    public AlertaResponseDTO gerarAlerta(String mensagem, NivelRisco nivelRisco, Long sensorId) {

        Sensor sensor = repositorySensor.findById(sensorId)
                .orElseThrow(() ->
                        new RecursoNaoEncontradoException(
                                "Sensor não encontrado"
                        ));

        Alerta alerta = new Alerta();

        alerta.setMensagem(mensagem);
        alerta.setNivelRisco(nivelRisco);
        alerta.setLocalDateTime(LocalDateTime.now());
        alerta.setSensor(sensor);

        repository.save(alerta);

        return AlertaResponseDTO.fromEntity(alerta);
    }


}
