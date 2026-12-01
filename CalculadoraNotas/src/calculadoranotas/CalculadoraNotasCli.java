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

            if (opcion == 1) {
                System.out.print("Ingrese la nota 1: ");
                double nota1 = entrada.nextDouble();

                System.out.print("Ingrese la nota 2: ");
                double nota2 = entrada.nextDouble();

                System.out.print("Ingrese la nota 3: ");
                double nota3 = entrada.nextDouble();

                if (nota1 >= 0 && nota1 <= 5
                        && nota2 >= 0 && nota2 <= 5
                        && nota3 >= 0 && nota3 <= 5) {

                    double promedio = CalculadoraNotas.calcularPromedio(
                            nota1, nota2, nota3);

                    System.out.println(
                            "El promedio del estudiante es: " + promedio);
                } else {
                    System.out.println(
                            "Las notas deben estar entre 0 y 5.");
                }

            } else if (opcion == 2) {
                System.out.print("Ingrese el promedio del estudiante: ");
                double promedio = entrada.nextDouble();

                System.out.print("Ingrese la nota minima para aprobar: ");
                double notaMinima = entrada.nextDouble();

    if (promedio >= 0 && promedio <= 5
            && notaMinima >= 0 && notaMinima <= 5) {

        boolean aprueba = CalculadoraNotas.verificarAprobacion(
                promedio, notaMinima);

        if (aprueba) {
            System.out.println("El estudiante aprueba la asignatura.");
        } else {
            System.out.println("El estudiante reprueba la asignatura.");
        }

    } else {
        System.out.println("Las notas deben estar entre 0 y 5.");
    }

} else if (opcion == 3) {
    System.out.print("Ingrese el promedio de las evaluaciones realizadas: ");
    double notaActual = entrada.nextDouble();

    System.out.print("Ingrese la nota minima para aprobar: ");
    double notaMinima = entrada.nextDouble();

    System.out.print("Ingrese el porcentaje faltante, ejemplo 40: ");
    double porcentajeFaltante = entrada.nextDouble();

    if (notaActual >= 0 && notaActual <= 5
            && notaMinima >= 0 && notaMinima <= 5
            && porcentajeFaltante > 0 && porcentajeFaltante <= 100) {

        double notaNecesaria = CalculadoraNotas.calcularNotaNecesaria(
                notaActual, notaMinima, porcentajeFaltante);

        if (notaNecesaria <= 0) {
            System.out.println("Con una nota de 0 ya alcanza para aprobar.");
        } else if (notaNecesaria > 5) {
            System.out.println("Necesita una nota de: " + notaNecesaria);
            System.out.println("No es posible aprobar con una nota maxima de 5.");
        } else {
            System.out.println("La nota necesaria es: " + notaNecesaria);
        }

    } else {
        System.out.println(
                "Las notas deben estar entre 0 y 5 y el porcentaje debe ser mayor que 0 y hasta 100.");
    }

} else if (opcion == 4) {
    System.out.print("Ingrese la nota para clasificar el desempeno: ");
    double nota = entrada.nextDouble();

    if (nota >= 0 && nota <= 5) {
        String desempeno = CalculadoraNotas.clasificarDesempeno(nota);

        System.out.println("Desempeno: " + desempeno);
    } else {
        System.out.println("La nota debe estar entre 0 y 5.");
    }

            } else if (opcion == 5) {
                System.out.println("Programa finalizado.");

            } else {
                System.out.println("Opcion no valida.");
            }
        }

        entrada.close();
    }
}