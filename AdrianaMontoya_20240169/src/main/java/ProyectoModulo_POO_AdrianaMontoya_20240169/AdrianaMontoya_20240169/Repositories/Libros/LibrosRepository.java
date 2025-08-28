package ProyectoModulo_POO_AdrianaMontoya_20240169.AdrianaMontoya_20240169.Repositories.Libros;

import ProyectoModulo_POO_AdrianaMontoya_20240169.AdrianaMontoya_20240169.Entities.Libros.LibrosEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LibrosRepository extends JpaRepository<LibrosEntity,Long> {
}
