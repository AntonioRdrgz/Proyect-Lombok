import java.time.LocalDate;
import java.time.Month;

void main() {
	
	Persona persona1 = Persona.builder()
			.nombre("Belen")
			.fechaNacimientoDate(LocalDate.of(1991, 2, 11))
			.build();
	
}