package xyz.tumit.d0gcaf3;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;

@SpringBootApplication
@EnableConfigServer
public class D0gcaf3Application {

	public static void main(String[] args) {
		SpringApplication.run(D0gcaf3Application.class, args);
	}

}
