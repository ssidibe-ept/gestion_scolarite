package sn.edu.ept.gestion_scolarite;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class GestionScolariteApplication {

	public static void main(String[] args) {
		SpringApplication.run(GestionScolariteApplication.class, args);
	}

}
