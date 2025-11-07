// Archivo: Estudiante.java
/**
 * Clase concreta que representa a un estudiante.
 * Hereda de MiembroDeLaComunidad.
 * Implementa el Encapsulamiento con _idEstudiante.
 */
public class Estudiante extends MiembroDeLaComunidad {
    
    private String grado;
    private final String _idEstudiante; // Atributo privado y final para encapsulamiento

    /**
     * Constructor completo para Estudiante.
     */
    public Estudiante(String nombre, int edad, String grado, String idEstudiante) {
        super(nombre, edad);
        this.grado = grado;
        this._idEstudiante = idEstudiante;
    }

    /**
     * Implementación del método abstracto presentarse().
     */
    @Override
    public void presentarse() {
        System.out.println("Hola, soy el estudiante " + this.nombre + 
                           ", tengo " + this.edad + " años y estoy en " + this.grado + ".");
    }

    /**
     * Getter público para el ID (Encapsulamiento).
     * Devuelve el ID con un prefijo, sin permitir modificación (no hay setter).
     */
    public String getIdEstudiante() {
        return "ID-EST-" + this._idEstudiante;
    }
}