import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class CalculadoraImpl extends UnicastRemoteObject implements Calculadora {

    protected CalculadoraImpl() throws RemoteException {
        super();
    }

    @Override
    public double somar(double a, double b) throws RemoteException {
        double resultado = a + b;
        System.out.println("Cliente solicitou SOMA: " + a + " + " + b + " = " + resultado);
        return resultado;
    }

    @Override
    public double subtrair(double a, double b) throws RemoteException {
        double resultado = a - b;
        System.out.println("Cliente solicitou SUBTRAÇÃO: " + a + " - " + b + " = " + resultado);
        return resultado;
    }

    @Override
    public double multiplicar(double a, double b) throws RemoteException {
        double resultado = a * b;
        System.out.println("Cliente solicitou MULTIPLICAÇÃO: " + a + " * " + b + " = " + resultado);
        return resultado;
    }

    @Override
    public double dividir(double a, double b) throws RemoteException {
        if (b == 0) throw new RemoteException("Erro: divisão por zero!");
        double resultado = a / b;
        System.out.println("Cliente solicitou DIVISÃO: " + a + " / " + b + " = " + resultado);
        return resultado;
    }
}
