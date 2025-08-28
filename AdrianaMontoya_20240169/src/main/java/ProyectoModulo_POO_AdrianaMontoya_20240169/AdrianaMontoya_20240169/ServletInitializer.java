package ProyectoModulo_POO_AdrianaMontoya_20240169.AdrianaMontoya_20240169;

import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

public class ServletInitializer extends SpringBootServletInitializer {

	@Override
	protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
		return application.sources(AdrianaMontoya20240169Application.class);
	}

}
