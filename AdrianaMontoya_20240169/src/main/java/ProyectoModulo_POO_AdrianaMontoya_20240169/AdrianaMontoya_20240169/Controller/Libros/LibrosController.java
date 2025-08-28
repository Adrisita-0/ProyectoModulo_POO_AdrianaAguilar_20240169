package ProyectoModulo_POO_AdrianaMontoya_20240169.AdrianaMontoya_20240169.Controller.Libros;

import ProyectoModulo_POO_AdrianaMontoya_20240169.AdrianaMontoya_20240169.Exception.Libros.ExceptionDuplicateData;
import ProyectoModulo_POO_AdrianaMontoya_20240169.AdrianaMontoya_20240169.Exception.Libros.ExceptionLibrosNotFound;
import ProyectoModulo_POO_AdrianaMontoya_20240169.AdrianaMontoya_20240169.Models.DTO.Libros.LibrosDTO;
import ProyectoModulo_POO_AdrianaMontoya_20240169.AdrianaMontoya_20240169.Services.libros.LibrosService;
import jakarta.servlet.http.HttpServletRequest;


import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/Libros")
public class LibrosController {

    @Autowired
    private LibrosService access;
    //Es para acceder a los metodos del service

    @GetMapping("/getLibros")
    public List<LibrosDTO>getAllLibros(){return  access.getAllLibros();}

    @GetMapping("/getLibros/{id}")
    public LibrosDTO getLibros(@PathVariable Long id){ return access.getLibros(id);}

    @PostMapping("/insertLibros")
    public ResponseEntity<Map<String, Object>> registerLibros
            (@Valid @RequestBody LibrosDTO librosDTO, BindingResult bindingResult  , HttpServletRequest request){
        if (bindingResult.hasErrors()){
            Map<String,String >ValidationErros = new HashMap<>();
            bindingResult.getFieldErrors().forEach(error ->
                    ValidationErros.put(error.getField(),error.getDefaultMessage()
                    ));
            return ResponseEntity.badRequest().body(Map.of("status","ERROR_DE_VALIDACION","errors",ValidationErros));
        }
        try {
            LibrosDTO reply = access.insertLibros(librosDTO);
            if (reply== null){
                // Se crea la respuesta con codigo (400) de BAD REQUEST
                return ResponseEntity.badRequest().body(Map.of("status","Inserción incorrecta",
                        "errrorType","VALIDATION_ERROR",
                        "message","Datos del libro invalidos"
                ));
            }else{
                return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("status","Success","data",reply
                ));
            }
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of("status","error"
                    ,"message","Error al registrar el libro",
                    "detail",e.getMessage()
            ));
        }
    }

    @PutMapping("/updateLibros/{id}")
    public ResponseEntity<?>updateLibros(@PathVariable Long id, @Valid @RequestBody LibrosDTO LibrosDTO, BindingResult bindingResult){
        if (bindingResult.hasErrors()){
            Map<String,String >ValidationErros = new HashMap<>();
            bindingResult.getFieldErrors().forEach(error ->
                    ValidationErros.put(error.getField(),error.getDefaultMessage()
                    ));
            return ResponseEntity.badRequest().body(Map.of("status","ERROR_DE_VALIDACION","errors",ValidationErros));
        }
        try {
            LibrosDTO LibrosUpdate = access.ActualizarLibros(id,LibrosDTO);
            // Muestra el mensaje OK (200)
            return ResponseEntity.ok(LibrosUpdate);
        }catch (ExceptionLibrosNotFound e){
            return ResponseEntity.notFound().build();
        }catch (ExceptionDuplicateData e){
            // Muestra el rror (409)
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error","datos duplicados","campo",e.getDuplicateField()));
        }
    }



    @DeleteMapping("/deleteLibros/{id}")
    public ResponseEntity<Map<String,Object>> EliminarLibro(@PathVariable Long id ){
        try {
            if (!access.EliminarLibro(id)){
                // Muestrar el error (404)
                return ResponseEntity.status(HttpStatus.NOT_FOUND).header("X-Mensajes-error","libro no encontrado")
                        .body(Map.of("mensaje","libro no encontrado","timestamp",
                                Instant.now().toString()));
            }
            // Muestra el mensaje de OK (200)
            return ResponseEntity.ok().body(Map.of("status","Proceso completo",
                    "message","libro eliminado correctamente"
            ));
        }catch (Exception e){
            return ResponseEntity.internalServerError().body(Map.of("status","error","message","error al eliminar el libro","detail",e.getMessage()
            ));
        }
    }
}


