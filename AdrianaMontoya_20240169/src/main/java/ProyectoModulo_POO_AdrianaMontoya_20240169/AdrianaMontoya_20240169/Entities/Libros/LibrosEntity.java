package ProyectoModulo_POO_AdrianaMontoya_20240169.AdrianaMontoya_20240169.Entities.Libros;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;

@Entity
@Getter @Setter @ToString @EqualsAndHashCode
@Table(name = "LIBROS")
public class LibrosEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE ,generator = "SEQ_LIBROS")
    @SequenceGenerator(name = "SEQ_LIBROS",sequenceName = "SEQ_PROVIDER",allocationSize = 1)


    @Column(name = "id")
    private Long id;

    @Column(name ="TITULO")
    private String titulo;

    @Column(name = "ISBN",unique = true)
    private String isbn;

    @Column(name = "ANIO_PUBLICACION")
    private LocalDate anio_publicacion;

    @Column(name = "GENERO")
    private String genero;


}
