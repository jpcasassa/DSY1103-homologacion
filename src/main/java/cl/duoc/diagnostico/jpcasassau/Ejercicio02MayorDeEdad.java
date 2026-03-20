package cl.duoc.diagnostico.jpcasassau;

public class Ejercicio02MayorDeEdad {
    public static void main(String[] args) {
        //Creamos las variables de nombre y edad
        String nombre = "Juan Pablo Casassa";
        int edad = 15;

        // usamos un if para verificar que se amayor de edad
        if (edad>18) {
            // si es mayor de edad
            // Imprimimos en pantalla que el usuario puede continuar con el proceso
            System.out.println("Bienvenido "+nombre);
            System.out.println("Puedes completa el trámite de forma autónoma");
        } else {
            // si es menor de edad
            // Imprimimos en pantalla que el usuario necesita un tutor para continuar
            System.out.println("Hola "+nombre);
            System.out.println("Debes asistir con tu tutor legal para completar el traámite.");
            System.out.println("Tu edad registrada: "+edad);
        }
    }
}