package br.com.fiap2espa.gsJava.service;

import br.com.fiap2espa.gsJava.exception.RecursoNaoEncontradoException;
import br.com.fiap2espa.gsJava.model.Sensor;
import br.com.fiap2espa.gsJava.repository.SateliteRepository;
import br.com.fiap2espa.gsJava.repository.SensorRepository;
import br.com.fiap2espa.gsJava.util.SensorDTO;
import br.com.fiap2espa.gsJava.util.SensorResponseDTO;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.function.LongFunction;

@Service
public class SensorService {
    private final SensorRepository repository;
    private final SateliteRepository repositorySatelite;

    public SensorService(SensorRepository repository, SateliteRepository repositorySatelite){
        this.repository = repository;
        this.repositorySatelite = repositorySatelite;
    }

    public SensorResponseDTO cadastrar(SensorDTO sensordto){
        Sensor sensor = new Sensor();
        sensor.setNome(sensordto.nome());
        sensor.setTipo(sensordto.tipo());
        sensor.setSatelite(repositorySatelite.findById(sensordto.idSatelite()).orElseThrow(()-> new RecursoNaoEncontradoException("Satélite não encontrado")));

        Sensor sensorSalvo = repository.save(sensor);
        return SensorResponseDTO.fromEntity(sensorSalvo);
    }

    public List<SensorResponseDTO> listarTodos(){
        return repository.findAll().stream().map(SensorResponseDTO::fromEntity).toList();
    }

    public SensorResponseDTO buscarPorId(Long id){
        return SensorResponseDTO.fromEntity(repository.findById(id).orElseThrow(()-> new RecursoNaoEncontradoException("Sensor não encontrado")));
    }

    public SensorResponseDTO atualizar(Long id, SensorDTO sensorDTO){
        Sensor sensor = repository.findById(id).orElseThrow(()-> new RecursoNaoEncontradoException("Sensor não encontrado"));
        sensor.setNome(sensorDTO.nome());
        sensor.setTipo(sensorDTO.tipo());
        sensor.setSatelite(repositorySatelite.findById(sensorDTO.idSatelite()).orElseThrow(()-> new RecursoNaoEncontradoException("Satélite não encontrado")));

        Sensor sensorAtualizado = repository.save(sensor);
        return SensorResponseDTO.fromEntity(sensorAtualizado);
    }

    public void deletar(Long id){
        Sensor sensor = repository.findById(id).orElseThrow(()-> new RecursoNaoEncontradoException("Sensor não encontrado"));
        repository.delete(sensor);
    }
}
