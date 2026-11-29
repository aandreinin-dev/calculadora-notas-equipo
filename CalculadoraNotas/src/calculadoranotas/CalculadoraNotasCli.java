package calculadoranotas;

import java.util.Scanner;

public class CalculadoraNotasCli {

    public static void iniciar() {
        Scanner entrada = new Scanner(System.in);
        int opcion = 0;

        while (opcion != 5) {
            System.out.println("\n=== Calculadora de Notas ===");
            System.out.println("1. Calcular promedio");
            System.out.println("2. Verificar si aprueba");
            System.out.println("3. Calcular nota necesaria");
            System.out.println("4. Clasificar desempeno");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = entrada.nextInt();

            if (opcion >= 1 && opcion <= 4) {
                System.out.println("Funcionalidad pendiente.");
            } else if (opcion == 5) {
                System.out.println("Programa finalizado.");
            } else {
                System.out.println("Opcion no valida.");
            }
        }

        entrada.close();
    }
}