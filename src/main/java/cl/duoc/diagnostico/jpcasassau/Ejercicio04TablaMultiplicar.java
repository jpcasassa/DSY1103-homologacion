package cl.duoc.diagnostico.jpcasassau;

public class Ejercicio04TablaMultiplicar {
    // Primero llamamos al meotodo main
    public static void main(String[] args) {

        // Definimos la variable del numero a multiplicar e iniciamos la variable suma
        int numero = 3;
        int suma = 0;

        System.out.println("=== Tabla del " + numero + " ===");

        for (int i = 1; i <= 12; i++) {

            int resultado = numero * i;

            // Imprime el alineado
            System.out.println(numero + " x " + i + " = " + resultado);

            // Acumular suma
            suma += resultado;
        }

        System.out.println("Suma total de la tabla: " + suma);
    }
}