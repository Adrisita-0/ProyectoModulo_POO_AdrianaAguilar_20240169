package ProyectoModulo_POO_AdrianaMontoya_20240169.AdrianaMontoya_20240169;


import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class AdrianaMontoya20240169Application {
	public static void main(String[] args) {
		 Dotenv dotenv = Dotenv.configure().ignoreIfMissing().load();
		dotenv.entries().forEach(entry -> System.setProperty(entry.getKey(),entry.getValue() )
		);
		SpringApplication.run(AdrianaMontoya20240169Application.class, args);
	}

}
