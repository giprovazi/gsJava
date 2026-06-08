package br.com.fiap2espa.gsJava.menu;


import br.com.fiap2espa.gsJava.service.AlertaService;
import br.com.fiap2espa.gsJava.service.MonitoramentoService;
import br.com.fiap2espa.gsJava.service.SateliteService;
import br.com.fiap2espa.gsJava.service.SensorService;
import br.com.fiap2espa.gsJava.util.*;

import java.util.List;
import java.util.Scanner;

public class MenuPrincipal {
    private final SateliteService sateliteService;
    private final SensorService sensorService;
    private final AlertaService alertaService;
    private final MonitoramentoService monitoramentoService;

    private final Scanner scanner = new Scanner(System.in);

    public MenuPrincipal(SateliteService sateliteService, SensorService sensorService, AlertaService alertaService, MonitoramentoService monitoramentoService) {
        this.sateliteService = sateliteService;
        this.sensorService = sensorService;
        this.alertaService = alertaService;
        this.monitoramentoService = monitoramentoService;
    }

    public void iniciar() {

        int opcao;

        do {

            exibirCabecalho();
            exibirMenuPrincipal();

            opcao = lerInteiro("Escolha uma opção: ");

            switch (opcao) {

                case 1 -> menuSatelites();

                case 2 -> menuSensores();

                case 3 -> menuAlertas();

                case 4 -> menuMonitoramento();

                case 0 -> {
                    System.out.println("\nEncerrando sistema...");
                    System.out.println("Obrigado por utilizar o Stack Society Orbital System!");
                }

                default -> System.out.println("\nOpção inválida!");
            }

        } while (opcao != 0);
    }

    private void exibirCabecalho() {

        System.out.println("""
                
                =========================================================
                           STACK SOCIETY ORBITAL SYSTEM
                =========================================================
                Tecnologia Espacial Aplicada a Desafios Reais
                Global Solution - FIAP
                =========================================================
                """);
    }

    private void exibirMenuPrincipal() {

        System.out.println("""
                MENU PRINCIPAL
                
                1 - Gerenciar Satélites
                2 - Gerenciar Sensores
                3 - Gerenciar Alertas
                4 - Central de Monitoramento
                
                0 - Encerrar Sistema
                """);
    }

    private void menuSatelites() {

        int opcao;

        do {

            System.out.println("""
                
                ================= SATÉLITES =================
                
                1 - Cadastrar Satélite
                2 - Listar Satélites
                3 - Buscar Satélite por ID
                4 - Atualizar Satélite
                5 - Remover Satélite
                
                0 - Voltar
                """);

            opcao = lerInteiro("Escolha uma opção: ");

            switch (opcao) {

                case 1 -> {

                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();

                    System.out.print("Altitude: ");
                    Double altitude = scanner.nextDouble();
                    scanner.nextLine();

                    System.out.print("Órbita: ");
                    String orbita = scanner.nextLine();


                    System.out.print("Tipo do satélite: ");
                    System.out.println("""
                    Tipos disponíveis:
                    - AMBIENTAL
                    - METEOROLOGICO
                    """);

                    String tipo = scanner.nextLine();

                    TipoSatelite tipoSatelite =
                            TipoSatelite.valueOf(tipo.toUpperCase());

                    SateliteDTO dto = new SateliteDTO(
                            nome,
                            altitude,
                            orbita,
                            tipoSatelite
                    );

                    System.out.println(
                            sateliteService.cadastrar(dto)
                    );
                }

                case 2 -> {

                    sateliteService.listarTodos()
                            .forEach(System.out::println);
                }

                case 3 -> {

                    Long id = lerLong("Digite o ID do satélite: ");

                    try {

                        System.out.println(
                                sateliteService.buscarPorId(id)
                        );

                    } catch (Exception e) {

                        System.out.println(e.getMessage());
                    }
                }

                case 4 -> {

                    Long id = lerLong("Digite o ID do satélite: ");

                    System.out.print("Novo nome: ");
                    String nome = scanner.nextLine();

                    System.out.print("Nova altitude: ");
                    Double altitude = scanner.nextDouble();
                    scanner.nextLine();

                    System.out.print("Nova órbita: ");
                    String orbita = scanner.nextLine();

                    System.out.print("Tipo do satélite: ");
                    System.out.println("""
                    Tipos disponíveis:
                    - AMBIENTAL
                    - METEOROLOGICO
                    """);

                    String tipo = scanner.nextLine();

                    TipoSatelite tipoSatelite =
                            TipoSatelite.valueOf(tipo.toUpperCase());

                    SateliteDTO dto = new SateliteDTO(
                            nome,
                            altitude,
                            orbita,
                            tipoSatelite
                    );

                    try {

                        System.out.println(
                                sateliteService.atualizar(id, dto)
                        );

                    } catch (Exception e) {

                        System.out.println(e.getMessage());
                    }
                }

                case 5 -> {

                    Long id = lerLong("Digite o ID do satélite: ");

                    try {

                        sateliteService.deletar(id);

                        System.out.println(
                                "Satélite removido com sucesso!"
                        );

                    } catch (Exception e) {

                        System.out.println(e.getMessage());
                    }
                }

                case 0 -> System.out.println("Retornando...");

                default -> System.out.println("Opção inválida!");
            }

        } while (opcao != 0);
    }

    private void menuSensores() {

        int opcao;

        do {

            System.out.println("""
            
            ================= SENSORES =================
            
            1 - Cadastrar Sensor
            2 - Listar Sensores
            3 - Buscar Sensor por ID
            4 - Atualizar Sensor
            5 - Remover Sensor
            
            0 - Voltar
            """);

            opcao = lerInteiro("Escolha uma opção: ");

            switch (opcao) {

                case 1 -> {

                    try {

                        System.out.print("Nome do sensor: ");
                        String nome = scanner.nextLine();

                        TipoSensor tipo = lerTipoSensor();

                        Long idSatelite =
                                lerLong("ID do Satélite: ");

                        SensorDTO dto = new SensorDTO(
                                nome,
                                tipo,
                                idSatelite
                        );

                        SensorResponseDTO sensor =
                                sensorService.cadastrar(dto);

                        System.out.println("\nSensor cadastrado:");
                        System.out.println(sensor);

                    } catch (Exception e) {

                        System.out.println(
                                "\nErro: " + e.getMessage()
                        );
                    }
                }

                case 2 -> {

                    try {

                        List<SensorResponseDTO> sensores =
                                sensorService.listarTodos();

                        if (sensores.isEmpty()) {

                            System.out.println(
                                    "\nNenhum sensor cadastrado."
                            );

                        } else {

                            sensores.forEach(System.out::println);
                        }

                    } catch (Exception e) {

                        System.out.println(
                                "\nErro: " + e.getMessage()
                        );
                    }
                }

                case 3 -> {

                    try {

                        Long id = lerLong("ID do Sensor: ");

                        SensorResponseDTO sensor = sensorService.buscarPorId(id);

                        System.out.println(sensor);

                    } catch (Exception e) {

                        System.out.println(
                                "\nErro: " + e.getMessage()
                        );
                    }
                }

                case 4 -> {

                    try {

                        Long id = lerLong("ID do Sensor: ");

                        System.out.print("Novo nome: ");
                        String nome = scanner.nextLine();

                        TipoSensor tipo = lerTipoSensor();

                        Long idSatelite =
                                lerLong("Novo ID do Satélite: ");

                        SensorDTO dto = new SensorDTO(
                                nome,
                                tipo,
                                idSatelite
                        );

                        SensorResponseDTO atualizado =
                                sensorService.atualizar(id, dto);

                        System.out.println(
                                "\nSensor atualizado:"
                        );

                        System.out.println(atualizado);

                    } catch (Exception e) {

                        System.out.println(
                                "\nErro: " + e.getMessage()
                        );
                    }
                }

                case 5 -> {

                    try {

                        Long id =
                                lerLong("ID do Sensor: ");

                        sensorService.deletar(id);

                        System.out.println(
                                "\nSensor removido com sucesso!"
                        );

                    } catch (Exception e) {

                        System.out.println(
                                "\nErro: " + e.getMessage()
                        );
                    }
                }

                case 0 -> System.out.println("Retornando...");

                default -> System.out.println("Opção inválida!");
            }

        } while (opcao != 0);
    }

    private void menuAlertas() {

        int opcao;

        do {

            System.out.println("""
                
                ================= CENTRAL DE ALERTAS =================
                
                1 - Visualizar Todos os Alertas
                2 - Buscar Alerta por ID
                3 - Visualizar Alertas por Satélite
                4 - Visualizar Alertas por Sensor
                5 - Visualizar Alertas Críticos
                
                0 - Voltar
                """);

            opcao = lerInteiro("Escolha uma opção: ");

            switch (opcao) {

                case 1 -> {

                    try {

                        var alertas = alertaService.listarTodos();

                        if (alertas.isEmpty()) {

                            System.out.println(
                                    "\nNenhum alerta encontrado."
                            );

                        } else {

                            alertas.forEach(System.out::println);
                        }

                    } catch (Exception e) {

                        System.out.println(
                                "\nErro: " + e.getMessage()
                        );
                    }
                }

                case 2 -> {

                    try {

                        Long id =
                                lerLong("ID do alerta: ");

                        System.out.println(
                                alertaService.buscarPorId(id)
                        );

                    } catch (Exception e) {

                        System.out.println(
                                "\nErro: " + e.getMessage()
                        );
                    }
                }

                case 3 -> {

                    try {

                        Long idSatelite =
                                lerLong("ID do satélite: ");

                        var alertas =
                                alertaService.buscarAlertasPorSatelite(idSatelite);

                        if (alertas.isEmpty()) {

                            System.out.println(
                                    "\nNenhum alerta encontrado para este satélite."
                            );

                        } else {

                            alertas.forEach(System.out::println);
                        }

                    } catch (Exception e) {

                        System.out.println(
                                "\nErro: " + e.getMessage()
                        );
                    }
                }

                case 4 -> {

                    try {

                        Long idSensor =
                                lerLong("ID do sensor: ");

                        var alertas =
                                alertaService.buscarAlertasPorSensor(idSensor);

                        if (alertas.isEmpty()) {

                            System.out.println(
                                    "\nNenhum alerta encontrado para este sensor."
                            );

                        } else {

                            alertas.forEach(System.out::println);
                        }

                    } catch (Exception e) {

                        System.out.println(
                                "\nErro: " + e.getMessage()
                        );
                    }
                }

                case 5 -> {

                    try {

                        var alertasCriticos =
                                alertaService.buscarAlertasCriticos();

                        if (alertasCriticos.isEmpty()) {

                            System.out.println(
                                    "\nNenhum alerta crítico encontrado."
                            );

                        } else {

                            alertasCriticos.forEach(System.out::println);
                        }

                    } catch (Exception e) {

                        System.out.println(
                                "\nErro: " + e.getMessage()
                        );
                    }
                }

                case 0 -> System.out.println("Retornando...");

                default -> System.out.println("Opção inválida!");
            }

        } while (opcao != 0);
    }

    private void menuMonitoramento() {

        int opcao;

        do {

            System.out.println("""
                
                ============ CENTRAL DE MONITORAMENTO ============
                
                1 - Iniciar Simulação de Monitoramento
                2 - Listar Todos Monitoramentos
                
                0 - Voltar
                """);

            opcao = lerInteiro("Escolha uma opção: ");

            switch (opcao) {

                case 1 -> {

                    try {

                        Long idSatelite =
                                lerLong("Informe o ID do satélite: ");

                        MonitoramentoResponseDTO monitoramento =
                                monitoramentoService.simularMonitoramento(
                                        idSatelite
                                );

                        System.out.println(
                                "\nMonitoramento executado com sucesso!\n"
                        );

                        System.out.println(monitoramento);

                    } catch (Exception e) {

                        System.out.println(
                                "\nErro: " + e.getMessage()
                        );
                    }
                }

                case 2 -> {
                    monitoramentoService.listarTodos().forEach(System.out::println);
                }

                case 0 -> System.out.println("Retornando...");

                default -> System.out.println("Opção inválida!");
            }

        } while (opcao != 0);
    }


    private int lerInteiro(String mensagem) {

        System.out.print(mensagem);

        while (!scanner.hasNextInt()) {

            System.out.print("Digite um número válido: ");
            scanner.next();
        }

        int valor = scanner.nextInt();
        scanner.nextLine();

        return valor;
    }

    private Long lerLong(String mensagem) {

        System.out.print(mensagem);

        while (!scanner.hasNextLong()) {

            System.out.print("Digite um valor válido: ");
            scanner.next();
        }

        Long valor = scanner.nextLong();
        scanner.nextLine();

        return valor;
    }

    private TipoSensor lerTipoSensor() {

        System.out.println("\nTipos disponíveis:");

        for (TipoSensor tipo : TipoSensor.values()) {
            System.out.println("- " + tipo);
        }

        System.out.print("Tipo: ");

        try {
            return TipoSensor.valueOf(
                    scanner.nextLine().toUpperCase()
            );
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Tipo de sensor inválido.");
        }
    }
}
