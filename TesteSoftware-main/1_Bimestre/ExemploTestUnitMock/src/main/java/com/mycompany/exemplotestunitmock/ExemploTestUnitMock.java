package com.mycompany.exemplotestunitmock;

import com.mycompany.TrabalhoMock.model.Produto;
import com.mycompany.TrabalhoMock.service.CarrinhoDeCompras;
import com.mycompany.TrabalhoMock.service.DescontoService;
import com.mycompany.TrabalhoMock.service.PagamentoService;
import com.mycompany.TrabalhoMock.service.NotaFiscalService;
import com.mycompany.TrabalhoMock.service.VendasService;

public class ExemploTestUnitMock {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE VENDAS ===");
        
        Produto produto1 = new Produto(1, "Notebook Dell", 3500.0, 5);
        Produto produto2 = new Produto(2, "Mouse Sem Fio", 80.0, 15);
        Produto produto3 = new Produto(3, "Teclado Mecânico", 250.0, 8);
        
        CarrinhoDeCompras carinho = new CarrinhoDeCompras();
        carinho.adicionarProduto(produto1, 1);
        carinho.adicionarProduto(produto2, 2);
        carinho.adicionarProduto(produto3, 1);
        
        System.out.println("Itens no carrinho:");
        for (CarrinhoDeCompras.ItemCarinho item : carinho.getItens()) {
            System.out.println("- " + item.getQuantidade() + "x " + item.getProduto().getNome() + 
                             " (R$" + item.getProduto().getPreco() + " cada)");
        }
        
        System.out.println("Total: R$" + carinho.calcularTotal());
        
        DescontoService descontoService = valor -> {
            double desconto = valor > 1000 ? valor * 0.1 : 0; 
            return valor - desconto;
        };
        
        PagamentoService pagamentoService = valor -> {
            System.out.println("Processando pagamento de R$" + valor);
            return true; 
        };
        
        NotaFiscalService notaFiscalService = (valor, produtos) -> {
            System.out.println("\n=== NOTA FISCAL ===");
            System.out.println("Valor total: R$" + valor);
            System.out.println("Produtos:");
            for (Produto p : produtos) {
                System.out.println("- " + p.getNome());
            }
            System.out.println("===================");
        };

        VendasService vendasService = new VendasService(descontoService, pagamentoService, notaFiscalService);
        boolean vendaRealizada = vendasService.realizarVenda(carinho);
        
        System.out.println("\nVenda realizada com sucesso: " + vendaRealizada);
        
        if (vendaRealizada) {
            System.out.println("\nEstoques atualizados:");
            System.out.println("- " + produto1.getNome() + ": " + produto1.getEstoque() + " unidades");
            System.out.println("- " + produto2.getNome() + ": " + produto2.getEstoque() + " unidades");
            System.out.println("- " + produto3.getNome() + ": " + produto3.getEstoque() + " unidades");
        }
    }
}