// Archivo: SistemaEscolar.java
import java.util.ArrayList;
import java.util.List;

/**
 * Clase principal para demostrar el Polimorfismo.
 */
public class SistemaEscolar {
    
    public static void main(String[] args) {
        
        // 1. Crear una lista de la clase base: List<MiembroDeLaComunidad>
        List<MiembroDeLaComunidad> miembros = new ArrayList<>();

        // 2. Añadir instancias de las clases concretas a la lista (Polimorfismo)
        
        // Estudiantes
        Estudiante est1 = new Estudiante("Ana López", 15, "10mo Grado", "2023001");
        Estudiante est2 = new Estudiante("Luis García", 12, "7mo Grado", "2023002");
        
        // Profesor
        Profesor prof1 = new Profesor("Dr. Javier Solís", 45, "Matemáticas");
        
        miembros.add(est1);
        miembros.add(est2);
        miembros.add(prof1);
        
        System.out.println("--- 👥 Lista de Miembros de la Comunidad Escolar ---");
        
        // 3. Iterar y llamar al método presentarse() (Polimorfismo en acción)
        for (MiembroDeLaComunidad miembro : miembros) {
            
            miembro.presentarse(); // Se llama a la implementación correcta según el tipo de objeto real

            // (Opcional) Impr