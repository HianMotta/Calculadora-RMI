import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class Servidor {
    public static void main(String[] args) {
        try {
            LocateRegistry.createRegistry(1099);
            Calculadora calc = new CalculadoraImpl();
            Naming.rebind("CalculadoraService", calc);
            System.out.println("Servidor pronto! Serviço Calculadora registrado como 'CalculadoraService'.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
