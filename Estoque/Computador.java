package Polimorfismo.Produto.Estoque;

public class Computador extends Produto{
    public static final double IMPOSTO_POR_CENTO = 0.15;
    
    public Computador(String nome, double preco) {
        super(nome, preco);
    }

    @Override
    public double calcularImposto() {
        System.out.println("Calculando o imposto do computador");
        return preco * IMPOSTO_POR_CENTO;
    }
}
