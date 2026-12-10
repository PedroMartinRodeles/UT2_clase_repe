package edu.daw.ut2_clase_repe;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Ut2ClaseRepeApplication {

    public static void main(String[] args) {
        SpringApplication.run(Ut2ClaseRepeApplication.class, args);
        // ↑ Inicia el servidor Tomcat embebido
        // ↑ Escanea componentes (@Controller, @Service, @Repository)
        // ↑ Configura Spring automáticamente
    }
}
