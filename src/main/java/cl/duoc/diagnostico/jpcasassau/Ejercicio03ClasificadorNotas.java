package cl.duoc.diagnostico.jpcasassau;

public class Ejercicio03ClasificadorNotas {
    public static void main(String[] args) {

        String nombreAlumno = "Juan Pablo Casassa";
        double nota = 6.5;

        String clasificacion = "";
        String mensaje = "";

        // Realizamos un if para validar que la nota sea mayor que 1.0 y menor que 7.0
        if (nota < 1.0 || nota > 7.0) {
            // Imprimimos nota inválida si la nota esta fuera del rango
            System.out.println("Nota inválida.");
        }
        // Validamos que la nota sea mayor o igual que 6.0
        else if (nota >= 6.0) {
            // Si es mayor o igual que 6.0 pero menor o igual que 7.0 mostramos el siguiente print
            clasificacion = "Excelente";
            mensaje = "¡Felicitaciones! Rendimiento sobresaliente.";
        }
        // validamos que la nota sea mayor o igual que 5.0
        else if (nota >= 5.0) {
            // Si la nota es mayor o igual que 5.0 y menor o igual que 5.9 imprimmos
            clasificacion = "Bueno";
            mensaje = "Buen trabajo, sigue así.";
        }
        // validamos que la nota sea mayor o igual que 4.0
        else if (nota >= 4.0) {
            // Si la nota es mayor o igual que 4.0 y menor o igual que 4.9 imprimimos
            clasificacion = "Suficiente";
            mensaje = "Aprobado, pero puedes mejorar.";
        } else {
            // si es menor que 4.0 mostramos lo siguiente
            clasificacion = "Reprobado";
            mensaje = "No aprobaste. Debes rendir el examen de repetición.";
        }

        // Con estos print mostramos los resultaodos por pantalla
        if (nota >= 1.0 && nota <= 7.0) {
            System.out.println("Alumno  : " + nombreAlumno);
            System.out.println("Nota    : " + nota);
            System.out.println("Estado  : " + clasificacion);
            System.out.println("Mensaje : " + mensaje);
        }
    }
}