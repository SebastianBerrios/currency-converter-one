import java.util.Scanner;

public class conversor {
    public static void main(String[] args) {
        System.out.println("""
                -------------------------
                Monedas en el mercado
                PEN: Soles
                USD: Dolares
                CLP: Peso chileno
                ARS: Peso argentino
                EUR: Euro
                BRL: Real brasileño
                """);
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa la abreviatura de tu moneda actual: ");
        String cointCurrent = scanner.nextLine().toUpperCase();;
        System.out.println("Ingresa la abreviatura de la moneda a la que quieras convertir: ");
        String cointConverted = scanner.nextLine().toUpperCase();;
        System.out.println("Ingresa el monto que quieres convertir: ");
        double amountSelected = scanner.nextDouble();

        getRate getRate = new getRate();

        double rate = getRate.fetchRate(cointCurrent, cointConverted);

        System.out.println(amountSelected + " " + cointCurrent + " es igual a " + amountSelected * rate
                + " " + cointConverted);
        }



}
