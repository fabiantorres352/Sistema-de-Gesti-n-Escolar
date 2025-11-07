// Archivo: Profesor.java
/**
 * Clase concreta que representa a un profesor.
 * Hereda de MiembroDeLaComunidad.
 */
public class Profesor extends MiembroDeLaComunidad {
    
    private String materia;

    /**
     * Constructor para Profesor.
     */
    public Profesor(String nombre, int edad, String materia) {
        super(nombre, edad);
        this.materia = materia;
    }

    /**
     * Implementación del método abstracto presentarse().
     */
    @Override
    public void presentarse() {
        System.out.println("Buenos días, soy el profesor " + this.nombre + 
                           ", tengo " + this.edad + " años y enseño " + this.materia + ".");
    }
}