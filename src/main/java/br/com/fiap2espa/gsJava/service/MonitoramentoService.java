package br.com.fiap2espa.gsJava.service;

import br.com.fiap2espa.gsJava.exception.RecursoNaoEncontradoException;
import br.com.fiap2espa.gsJava.model.LeituraSensor;
import br.com.fiap2espa.gsJava.model.Monitoramento;
import br.com.fiap2espa.gsJava.model.Satelite;
import br.com.fiap2espa.gsJava.model.Sensor;
import br.com.fiap2espa.gsJava.repository.MonitoramentoRepository;
import br.com.fiap2espa.gsJava.repository.SateliteRepository;
import br.com.fiap2espa.gsJava.repository.SensorRepository;
import br.com.fiap2espa.gsJava.util.MonitoramentoResponseDTO;
import br.com.fiap2espa.gsJava.util.NivelRisco;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MonitoramentoService {
    private final MonitoramentoRepository repository;
    private final SateliteRepository repositorySatelite;
    private final SensorRepository repositorySensor;
    private final LeituraSensorService leituraSensorService;
    private final AlertaService alertaService;

    public MonitoramentoService(MonitoramentoRepository repository, SateliteRepository repositorySatelite, SensorRepository repositorySensor, LeituraSensorService leituraSensorService, AlertaService alertaService) {
        this.repository = repository;
        this.repositorySatelite = repositorySatelite;
        this.repositorySensor = repositorySensor;
        this.leituraSensorService = leituraSensorService;
        this.alertaService = alertaService;
    }

    public MonitoramentoResponseDTO simularMonitoramento(Long idSatelite) {

        Satelite satelite = repositorySatelite.findById(idSatelite).orElseThrow(() -> new RecursoNaoEncontradoException("Satélite não encontrado"));

        List<Sensor> sensores = repositorySensor.findBySateliteId(idSatelite);

        if (sensores.isEmpty()) {
            throw new RecursoNaoEncontradoException(
                    "Nenhum sensor cadastrado para este satélite"
            );
        }

        Monitoramento monitoramento = new Monitoramento();

        monitoramento.setSatelite(satelite);
        monitoramento.setDataHora(LocalDateTime.now());

        monitoramento = repository.save(monitoramento);

        int alertasGerados = 0;


        for (Sensor sensor : sensores) {

            LeituraSensor leitura =
                    leituraSensorService.gerarLeitura(
                            sensor.getId(),
                            monitoramento
                    );

            Double valor = leitura.getValor();

            switch (sensor.getTipo()) {

                case FOCO_CALOR -> {

                    if (valor > 90) {

                        alertaService.gerarAlerta(
                                "Incêndio de grande proporção detectado",
                                NivelRisco.CRITICO,
                                sensor.getId()
                        );

                        alertasGerados++;

                    } else if (valor > 70) {

                        alertaService.gerarAlerta(
                                "Possível foco de incêndio detectado",
                                NivelRisco.ALTO,
                                sensor.getId()
                        );

                        alertasGerados++;
                    }
                }

                case TEMPERATURA -> {

                    if (valor > 48) {

                        alertaService.gerarAlerta(
                                "Temperatura extremamente elevada",
                                NivelRisco.CRITICO,
                                sensor.getId()
                        );

                        alertasGerados++;

                    } else if (valor > 40) {

                        alertaService.gerarAlerta(
                                "Temperatura acima do normal",
                                NivelRisco.ALTO,
                                sensor.getId()
                        );

                        alertasGerados++;
                    }
                }

                case CO2 -> {

                    if (valor > 900) {

                        alertaService.gerarAlerta(
                                "Emissão crítica de CO₂ detectada",
                                NivelRisco.CRITICO,
                                sensor.getId()
                        );

                        alertasGerados++;

                    } else if (valor > 700) {

                        alertaService.gerarAlerta(
                                "Nível elevado de CO₂",
                                NivelRisco.ALTO,
                                sensor.getId()
                        );

                        alertasGerados++;
                    }
                }

                case UMIDADE -> {

                    if (valor < 20) {

                        alertaService.gerarAlerta(
                                "Risco severo de seca",
                                NivelRisco.CRITICO,
                                sensor.getId()
                        );

                        alertasGerados++;

                    } else if (valor < 35) {

                        alertaService.gerarAlerta(
                                "Baixa umidade detectada",
                                NivelRisco.MEDIO,
                                sensor.getId()
                        );

                        alertasGerados++;
                    }
                }

                case NIVEL_AGUA -> {

                    if (valor > 110) {

                        alertaService.gerarAlerta(
                                "Enchente iminente detectada",
                                NivelRisco.CRITICO,
                                sensor.getId()
                        );

                        alertasGerados++;

                    } else if (valor > 90) {

                        alertaService.gerarAlerta(
                                "Risco de enchente detectado",
                                NivelRisco.ALTO,
                                sensor.getId()
                        );

                        alertasGerados++;
                    }
                }

                case DESMATAMENTO -> {

                    if (valor > 85) {

                        alertaService.gerarAlerta(
                                "Desmatamento crítico identificado",
                                NivelRisco.CRITICO,
                                sensor.getId()
                        );

                        alertasGerados++;

                    } else if (valor > 70) {

                        alertaService.gerarAlerta(
                                "Possível área de desmatamento identificada",
                                NivelRisco.ALTO,
                                sensor.getId()
                        );

                        alertasGerados++;
                    }
                }
            }
        }

        monitoramento.setSensoresAnalisados(sensores.size());
        monitoramento.setAlertasGerados(alertasGerados);

        monitoramento = repository.save(monitoramento);

        return MonitoramentoResponseDTO.fromEntity(monitoramento);
    }

    public List<MonitoramentoResponseDTO> listarTodos(){
        return repository.findAll().stream().map(MonitoramentoResponseDTO::fromEntity).toList();
    }
}
