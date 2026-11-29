package calculadoranotas;

public class CalculadoraNotas {

    public static double calcularPromedio(
            double nota1, double nota2, double nota3) {

        double promedio = (nota1 + nota2 + nota3) / 3;
        return promedio;
    }
    public static boolean verificarAprobacion(
        double promedio, double notaMinima) {

    if (promedio >= notaMinima) {
        return true;
    } else {
        return false;
    }
}
}