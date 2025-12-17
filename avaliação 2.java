import java.util.Scanner;

public class ConversorTemperatura {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double celsius, fahrenheit, kelvin;

        System.out.print("Digite a temperatura em graus Celsius (°C): ");
        celsius = scanner.nextDouble();
        
        fahrenheit = (celsius * 9/5) + 32;
        kelvin = celsius + 273.15;

        System.out.printf("Temperatura em Celsius: %.1f °C\n", celsius);
        System.out.printf("Temperatura em Fahrenheit: %.1f °F\n", fahrenheit);
        System.out.printf("Temperatura em Kelvin: %.2f K\n", kelvin);
        
        scanner.close();
    }
}