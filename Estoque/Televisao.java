package Polimorfismo.Produto.Estoque;

public class Televisao extends Produto{
    public static final double IMPOSTO_POR_CENTO = 0.2;

    public Televisao(String nome, double preco) {
        super(nome, preco);
    }

    @Override
    public double calcularImposto() {
        System.out.println("Calculando o imposto da Televisão");
        return preco *IMPOSTO_POR_CENTO;
    }
}
