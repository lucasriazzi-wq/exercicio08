// Nome: Lucas Riazzi Silva Oliveira
// Matrícula: 1261944618

import java.util.Scanner;

public class exercicio08 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double celsius;
        double farenheit;
        double kelvin;

        System.out.println("\nPrograma para converter a temperatura de Celsius para Farenheit e Kelvin\n");

        System.out.print("Digite o valor da temperatura em Celsius: ");
        celsius = input.nextDouble();

        farenheit = (celsius * 9 / 5) + 32;
        kelvin = celsius + 273.15;

        System.out.println("\nO valor dessa temperatura em Farenheit é " + farenheit + " °F");
        System.out.println("\nO valor dessa temperatura em Kelvin é " + kelvin + " K\n");

        input.close();
    }
}
