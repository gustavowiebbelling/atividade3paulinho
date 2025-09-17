package com.mycompany.TrabalhoMock.service;

import com.mycompany.TrabalhoMock.model.Produto;
import java.util.ArrayList;
import java.util.List;

public class VendasService {
    private DescontoService descontoService;
    private PagamentoService pagamentoService;
    private NotaFiscalService notaFiscalService;

    public VendasService(DescontoService descontoService, 
                       PagamentoService pagamentoService, 
                       NotaFiscalService notaFiscalService) {
        this.descontoService = descontoService;
        this.pagamentoService = pagamentoService;
        this.notaFiscalService = notaFiscalService;
    }

    public boolean realizarVenda(CarrinhoDeCompras carinho) {
        double total = carinho.calcularTotal();
        double totalComDesconto = descontoService.aplicarDesconto(total);
        
        for (CarrinhoDeCompras.ItemCarinho item : carinho.getItens()) {
            if (item.getProduto().getEstoque() < item.getQuantidade()) {
                return false;
            }
        }
        
        try {
            boolean pagamentoAprovado = pagamentoService.processarPagamento(totalComDesconto);
            
            if (pagamentoAprovado) {
                for (CarrinhoDeCompras.ItemCarinho item : carinho.getItens()) {
                    item.getProduto().reduzirEstoque(item.getQuantidade());
                }

                List<Produto> produtos = new ArrayList<>();
                for (CarrinhoDeCompras.ItemCarinho item : carinho.getItens()) {
                    produtos.add(item.getProduto());
                }
                notaFiscalService.emitirNota(totalComDesconto, produtos);
                
                return true;
            }
        } catch (RuntimeException e) {
            System.out.println("Erro no pagamento: " + e.getMessage());
            return false;
        }
        
        return false;
    }
}