import java.util.Scanner;

public class ColetaOpcao {
    private final Scanner sc = new Scanner(System.in);

    public int coletaIntScan() {
        while (true) {
            String line = sc.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (Exception e) {
                System.out.print("Número inválido. Tente de novo: ");
            }
        }
    }

    public Double coletaDouScan() {
        while (true) {
            String s = sc.nextLine().trim().replace(',', '.');
            try {
                return Double.parseDouble(s);
            } catch (Exception e) {
                System.out.print("Valor inválido. Tente de novo: ");
            }
        }
    }

    public String coletaStringScan() {
        return sc.nextLine().trim();
    }
}
