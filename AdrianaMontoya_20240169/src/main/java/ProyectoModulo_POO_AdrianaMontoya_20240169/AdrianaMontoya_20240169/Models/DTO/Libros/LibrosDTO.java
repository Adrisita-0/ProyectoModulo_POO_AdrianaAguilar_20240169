package ProyectoModulo_POO_AdrianaMontoya_20240169.AdrianaMontoya_20240169.Models.DTO.Libros;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
@Getter
@Setter
@EqualsAndHashCode
public class LibrosDTO {

    private Long id;

    @NotBlank(message = "El nombre del libro es obligatorio")
    private String titulo;

    @Size(max= 100)
    private String isbn;

        @NotBlank(message = "El año de publicacion es obligatorio")
    private LocalDate anio_publicacion;


   @Size(max=50)
    private String genero;

   private Long autorId;

}
