package BancoCofrinho;

public class Dolar extends Moeda {

    public Dolar(double valor) {
        super(valor);
    }
    public void info() {
        System.out.println("Dólar - US$ " + valor);
    }
    public double converter() {
        return valor * 5.0; 
    }
}