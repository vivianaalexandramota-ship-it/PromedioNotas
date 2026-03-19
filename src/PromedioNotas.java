public class PromedioNotas {

       public static double calcularPromedio(double nota1, double nota2, double nota3) {
        double promedio = (nota1 + nota2 + nota3) / 3;
        return promedio;
    }

    public static void main(String[] args) {

        double n1 = 8.5;
        double n2 = 9.0;
        double n3 = 7.5;

        double resultado = calcularPromedio(n1, n2, n3);

        System.out.println("El promedio es: " + resultado);
    }
}