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
    public static double calcularNotaNecesaria(
        double notaActual, double notaMinima, double porcentajeFaltante) {

    double pesoFaltante = porcentajeFaltante / 100;
    double pesoRealizado = 1 - pesoFaltante;

    double notaNecesaria =
            (notaMinima - notaActual * pesoRealizado) / pesoFaltante;

    return notaNecesaria;
}
    
public static String clasificarDesempeno(double nota) {

    if (nota < 3) {
        return "Bajo";
    } else if (nota < 4) {
        return "Basico";
    } else if (nota < 4.5) {
        return "Alto";
    } else {
        return "Superior";
    }
}
   

}