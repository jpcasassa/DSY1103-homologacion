package cl.duoc.diagnostico.jpcasassau;

public class Ejercicio05ContadorRegresivo {

    public static void main(String[] args) {

        // === PARTE A: Validación con do-while ===

        int[] valoresPrueba = {-5, 0, 10};
        int indice = 0;
        int valorIngresado;
        int intentos = 0;

        do {
            valorIngresado = valoresPrueba[indice];
            indice++;

            if (valorIngresado <= 0) {
                intentos++;
                System.out.println("Valor inválido. Intento #" + intentos + ". Ingresa un número mayor a 0.");
            }

        } while (valorIngresado <= 0);

        System.out.println("Valor aceptado: " + valorIngresado);

        // === PARTE B: Cuenta regresiva con while ===

        int contador = valorIngresado;

        System.out.println("Iniciando cuenta regresiva desde " + contador + "...");

        while (contador >= 0) {
            System.out.println(contador);
            contador--; // baja de 1 en 1
        }

        System.out.println("¡Despegue! 🚀");
    }
}