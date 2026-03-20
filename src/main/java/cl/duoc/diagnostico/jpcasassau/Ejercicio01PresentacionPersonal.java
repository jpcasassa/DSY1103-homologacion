package cl.duoc.diagnostico.jpcasassau;

public class Ejercicio01PresentacionPersonal {
    //Primero creamos el metodo main, 1 por ejercicio
    public static void main(String[] args) {

        // Definimos las variables
        String nombre = "Juan Pablo Casassa Urra";
        int edad = 36;
        String carrera = "Ingeniería en Informática";
        int semestre = 3;
        boolean tieneExperienciaLaboral = false;

        // Creamos el operador ternario para el bolean
        String resultado = tieneExperienciaLaboral ? "Sí" : "No";

        //Creamos los print para mostrar en pantalla los datos de la forma solicitada
        System.out.println("=== Tarjeta de Presentación ===");
        System.out.println("Nombre   : " + nombre);
        System.out.println("Edad     : " + edad);
        System.out.println("Carrera  : " + carrera);
        System.out.println("Semestre : " + semestre);
        System.out.println("Experiencia Laboral: " + resultado);
    }
}
