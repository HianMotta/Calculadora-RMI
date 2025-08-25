import java.rmi.Naming;
import java.util.Scanner;

public class Cliente {
    public static void main(String[] args) {
        try {
            String servidorIP = "localhost";
            String url = "rmi://" + servidorIP + "/CalculadoraService";
            Calculadora calc = (Calculadora) Naming.lookup(url);
            Scanner sc = new Scanner(System.in);

            System.out.println("=== Cliente Calculadora RMI ===");
            System.out.println("Digite uma operação: soma, subtrai, multiplica, divide ou sair.");

            while (true) {
                System.out.print("\nOperação: ");
                String operacao = sc.nextLine().trim().toLowerCase();

                if (operacao.equals("sair")) {
                    System.out.println("Encerrando cliente...");
                    break;
                }

                System.out.print("Digite o primeiro número: ");
                double a = sc.nextDouble();
                System.out.print("Digite o segundo número: ");
                double b = sc.nextDouble();
                sc.nextLine();

                double resultado = 0;
                switch (operacao) {
                    case "soma":
                        resultado = calc.somar(a, b);
                        break;
                    case "subtrai":
                        resultado = calc.subtrair(a, b);
                        break;
                    case "multiplica":
                        resultado = calc.multiplicar(a, b);
                        break;
                    case "divide":
                        resultado = calc.dividir(a, b);
                        break;
                    default:
                        System.out.println("Operação inválida!");
                        continue;
                }
                System.out.println("Resultado: " + resultado);
            }

            sc.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
