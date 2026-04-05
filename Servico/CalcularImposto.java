package Polimorfismo.Produto.Servico;

import Polimorfismo.Produto.Estoque.Produto;

public class CalcularImposto {
    
    public static void calcularImposto(Produto produto) {
        System.out.println("Relatório de imposto");
        double imposto = produto.calcularImposto();
        System.out.println("Produto: " + produto.getNome());
        System.out.println("Preço: " + produto.getPreco());
        System.out.println("Imposto a ser pago: " + imposto);
        System.out.println("====================");
    }
}
