package tarea1._api;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class tarearestpdauf {

		@GetMapping("/")
		public String hola() {
			return "Hola, bienvenido a la API de PDAUF";
		}
}
