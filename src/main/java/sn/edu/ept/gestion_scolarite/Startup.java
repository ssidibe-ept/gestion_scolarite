package sn.edu.ept.gestion_scolarite;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;


@Component
public class Startup implements CommandLineRunner {

    @Value("${ept.serveur.mail.username}")
    private String username;

    private final Logger logger= LoggerFactory.getLogger(Startup.class);

    @Override
    public void run(String... args) throws Exception {
        logger.warn("username = " + username);

    }
}
