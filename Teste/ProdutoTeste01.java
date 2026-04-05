package Polimorfismo.Produto.Teste;

import Polimorfismo.Produto.Estoque.Celular;
import Polimorfismo.Produto.Estoque.Computador;
import Polimorfismo.Produto.Estoque.Produto;
import Polimorfismo.Produto.Estoque.Televisao;
import Polimorfismo.Produto.Servico.CalcularImposto;

public class ProdutoTeste01 {
    public static void main(String[] args) {
        Produto notebook = new Computador("Lenovo Loq", 4500);
        Produto tv = new Televisao("Samsung 55\"", 2400);
        Produto celular = new Celular("S26Ultra", 6000);
        
        CalcularImposto.calcularImposto(notebook);
        CalcularImposto.calcularImposto(tv);
        CalcularImposto.calcularImposto(celular);
    }
}
