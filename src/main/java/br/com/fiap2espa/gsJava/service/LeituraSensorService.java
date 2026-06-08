package br.com.fiap2espa.gsJava.service;

import br.com.fiap2espa.gsJava.exception.RecursoNaoEncontradoException;
import br.com.fiap2espa.gsJava.model.LeituraSensor;
import br.com.fiap2espa.gsJava.model.Monitoramento;
import br.com.fiap2espa.gsJava.model.Sensor;
import br.com.fiap2espa.gsJava.repository.LeituraSensorRepository;
import br.com.fiap2espa.gsJava.repository.SensorRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
public class LeituraSensorService {
    private final LeituraSensorRepository repository;
    private final SensorRepository repositorySensor;

    public LeituraSensorService(LeituraSensorRepository repository, SensorRepository repositorySensor) {
        this.repository = repository;
        this.repositorySensor = repositorySensor;
    }

    public LeituraSensor gerarLeitura(Long sensorId, Monitoramento monitoramento){
        Random random = new Random();
        Sensor sensor = repositorySensor.findById(sensorId).orElseThrow(()-> new RecursoNaoEncontradoException("Sensor não encontrado"));
        LeituraSensor leituraSensor = new LeituraSensor();
        leituraSensor.setDataHora(LocalDateTime.now());

        double valor;

        switch (sensor.getTipo()) {

            case TEMPERATURA ->
                    valor = random.nextDouble(15, 50);

            case UMIDADE ->
                    valor = random.nextDouble(20, 100);

            case CO2 ->
                    valor = random.nextDouble(300, 1000);

            case FOCO_CALOR ->
                    valor = random.nextDouble(0, 100);

            case NIVEL_AGUA ->
                    valor = random.nextDouble(0, 120);

            default ->
                    valor = random.nextDouble(0, 100);
        }

        leituraSensor.setValor(valor);

        leituraSensor.setSensor(sensor);
        leituraSensor.setMonitoramento(monitoramento);
        LeituraSensor leituraSensorSave = repository.save(leituraSensor);

        return leituraSensorSave;
    }
}
