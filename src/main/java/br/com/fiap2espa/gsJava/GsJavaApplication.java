package br.com.fiap2espa.gsJava;

import br.com.fiap2espa.gsJava.menu.MenuPrincipal;
import br.com.fiap2espa.gsJava.service.AlertaService;
import br.com.fiap2espa.gsJava.service.MonitoramentoService;
import br.com.fiap2espa.gsJava.service.SateliteService;
import br.com.fiap2espa.gsJava.service.SensorService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class GsJavaApplication {

	public static void main(String[] args) {
		SpringApplication.run(GsJavaApplication.class, args);
	}

    @Bean
    CommandLineRunner executar(SateliteService sateliteService, SensorService sensorService, AlertaService alertaService, MonitoramentoService monitoramentoService) {
        return args -> {
            MenuPrincipal menu = new MenuPrincipal(sateliteService, sensorService, alertaService, monitoramentoService);
            menu.iniciar();
        };
    }
}
