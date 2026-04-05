package Polimorfismo.Produto.Estoque;

public class Celular extends Produto {
    public static final double IMPOSTO_POR_CENTO = 0.1;

    public Celular(String nome, double preco) {
        super(nome, preco);
    }

    @Override
    public double calcularImposto() {
        System.out.println("Calculando o imposto do celular");
        return  preco * IMPOSTO_POR_CENTO;
    }
}
