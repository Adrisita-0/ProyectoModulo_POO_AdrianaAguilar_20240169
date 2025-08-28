package ProyectoModulo_POO_AdrianaMontoya_20240169.AdrianaMontoya_20240169.Services.libros;


import ProyectoModulo_POO_AdrianaMontoya_20240169.AdrianaMontoya_20240169.Entities.Libros.LibrosEntity;
import ProyectoModulo_POO_AdrianaMontoya_20240169.AdrianaMontoya_20240169.Exception.Libros.ExceptionLibrosNoRegistrados;
import ProyectoModulo_POO_AdrianaMontoya_20240169.AdrianaMontoya_20240169.Exception.Libros.ExceptionLibrosNotFound;
import ProyectoModulo_POO_AdrianaMontoya_20240169.AdrianaMontoya_20240169.Models.DTO.Libros.LibrosDTO;
import ProyectoModulo_POO_AdrianaMontoya_20240169.AdrianaMontoya_20240169.Repositories.Libros.LibrosRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
public class LibrosService {

    @Autowired//Funciona para poder acceder a los metodos del crud
    private LibrosRepository repo;

    //Metodo para obtener los proveedores GET
    public List<LibrosDTO> getAllLibros(){
        List<LibrosEntity>librosEntities = repo.findAll();
        return librosEntities.stream().map(this::ConvertirADTOLibros).collect(Collectors.toList());
    }

    public LibrosDTO getLibros(Long id){
        LibrosEntity librosEntity = repo.findById(id).orElseThrow(() -> new ExceptionLibrosNotFound("No se encontro el ID"));
            return ConvertirADTOLibros(librosEntity);
    }


    //Metodo para insertar loa libros POST
    public  LibrosDTO insertLibros(LibrosDTO objLibrosDTO){
        if (objLibrosDTO == null){
            throw new IllegalArgumentException("Ningun Campo puede estar vacio");
        }
        try {
            //Primero se pasan los datos que vienen del front  a datos dto
            LibrosEntity librosEntity = ConvertirAEntityLibros(objLibrosDTO);
            //Ahora se guardan en la base de datos
            LibrosEntity SaveLibros = repo.save(librosEntity);
            //despues que se guardan en la base se retorna nuevamente como dto
            return  ConvertirADTOLibros(SaveLibros);
        }catch (Exception e){
            log.error("Error al ingresar el libro");
            throw  new ExceptionLibrosNoRegistrados("Error al ingresar el libro");
        }
    }

    //Metodo para actualizar los libros PUT
    public  LibrosDTO ActualizarLibros (Long id, LibrosDTO librosDTO){
        //Se verifica si existe el id
        LibrosEntity librosExistentes = repo.findById(id).orElseThrow(()-> new ExceptionLibrosNotFound("El id no se encontro"));
        //Entonces ahora se actualizan los campos
        librosExistentes.setTitulo(librosDTO.getTitulo());
        librosExistentes.setIsbn(librosDTO.getIsbn());
        librosExistentes.setAnio_publicacion(librosDTO.getAnio_publicacion());
        librosExistentes.setGenero(librosDTO.getGenero());
        //Entonces se actualizan los campos en la base
        LibrosEntity actualizarLibros = repo.save(librosExistentes);
       //Se convierte en DTO para mostrarlo en el front
        return ConvertirADTOLibros(actualizarLibros);
    }

    //Metodo de eliminar los libros DELETE
    public Boolean EliminarLibro(Long id){
        try {
            LibrosEntity librosExistentes = repo.findById(id).orElseThrow(()  -> new  ExceptionLibrosNotFound("No se encontro el id"));
            if (librosExistentes!= null){
                repo.delete(librosExistentes);
                return true;
            }else {
                System.out.println("No se encontro  el ID al eliminar ");
                return false;
            }
        }catch (EmptyResultDataAccessException e){
            throw new EmptyResultDataAccessException("No se encontro el ID",1);
        }
    }


    //Metodo para pasar todos los datos que vienen del backend a dtos dto para que se muestre en el front
    private LibrosDTO ConvertirADTOLibros(LibrosEntity librosEntity) {
        //Se accede a la clase LibrosDTO para asignar el valor a los atributos
        LibrosDTO objLibrosDTO = new LibrosDTO();

        objLibrosDTO.setId(objLibrosDTO.getId());
        objLibrosDTO.setTitulo(objLibrosDTO.getTitulo());
        objLibrosDTO.setAnio_publicacion(objLibrosDTO.getAnio_publicacion());
        objLibrosDTO.setGenero(objLibrosDTO.getGenero());
        return objLibrosDTO;

    }

    private  LibrosEntity ConvertirAEntityLibros ( LibrosDTO objLibrosDTO){
        LibrosEntity objEntity = new LibrosEntity();

        objEntity.setId(objLibrosDTO.getId());
        objEntity.setTitulo(objLibrosDTO.getTitulo());
        objEntity.setAnio_publicacion(objLibrosDTO.getAnio_publicacion());
        objEntity.setGenero(objLibrosDTO.getGenero());
        return objEntity;
    }

}
