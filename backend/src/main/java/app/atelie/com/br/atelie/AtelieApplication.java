package app.atelie.com.br.atelie;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import app.atelie.PrimeiroPdf;

@SpringBootApplication
public class AtelieApplication {

	public static void main(String[] args) {
		SpringApplication.run(AtelieApplication.class, args);

		new PrimeiroPdf("alou testando"); //Instancia primeiro relatorio
	}

}
