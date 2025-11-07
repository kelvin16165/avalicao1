import java.util.Scanner;

public class segundaatividadedaprimeiraavalicao {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        //solicita a temperatura em celsius
        System.out.println("digite a temperatura em celsius: ");
        double celsius = input.nextDouble();;

        //converta para fahrenheit e kelvin
        double fahrenheit = (celsius * 9.0 / 5.0) + 32;;
        double kelvin = celsius + 273.15;

        //Exibe os valores
        System.out.println("temperatura em celsius: " + celsius + "°C");
        System.out.println("temperatura em fahrenheit:" + fahrenheit + "°F");
        System.out.println("temperatura em kelvin:" + kelvin + "K");
    }
}
