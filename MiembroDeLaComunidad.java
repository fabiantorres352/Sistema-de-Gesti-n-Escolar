// Archivo: MiembroDeLaComunidad.java
/**
 * Clase abstracta que representa a cualquier persona
 * dentro de la comunidad escolar. Implementa la Abstracción.
 */
public abstract class MiembroDeLaComunidad {
    
    // Atributos protegidos para que las subclases puedan acceder
    protected String nombre;
    protected int edad;

    /**
     * Constructor para inicializar los atributos nombre y edad.
     * @param nombre El nombre del miembro.
     * @param edad La edad del miembro.
     */
    public MiembroDeLaComunidad(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    /**
     * Método abstracto que obliga a las subclases a
     * implementar su propia forma de presentarse.
     */
    public abstract void presentarse();
}