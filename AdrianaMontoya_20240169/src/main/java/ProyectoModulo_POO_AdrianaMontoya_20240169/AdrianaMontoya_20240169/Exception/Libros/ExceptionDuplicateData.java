package ProyectoModulo_POO_AdrianaMontoya_20240169.AdrianaMontoya_20240169.Exception.Libros;

import lombok.Getter;

public class ExceptionDuplicateData extends RuntimeException {
    @Getter
    private String duplicateField;
    public ExceptionDuplicateData(String message,String duplicateField) {
        super(message);
        this.duplicateField = duplicateField;
    }
    public ExceptionDuplicateData(String duplicateField){
        this.duplicateField = duplicateField;
    }


}
