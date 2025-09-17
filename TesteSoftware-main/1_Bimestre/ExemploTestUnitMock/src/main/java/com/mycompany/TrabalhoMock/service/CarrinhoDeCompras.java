package com.mycompany.TrabalhoMock.service;

import com.mycompany.TrabalhoMock.model.Produto;
import java.util.ArrayList;
import java.util.List;

public class CarrinhoDeCompras {
    private List<ItemCarinho> itens;

    public CarrinhoDeCompras() {
        this.itens = new ArrayList<>();
    }

    public void adicionarProduto(Produto produto, int quantidade) {
        for (ItemCarinho item : itens) {
            if (item.getProduto().getId() == produto.getId()) {
                item.setQuantidade(item.getQuantidade() + quantidade);
                return;
            }
        }
        itens.add(new ItemCarinho(produto, quantidade));
    }

    public void removerProduto(int produtoId) {
        itens.removeIf(item -> item.getProduto().getId() == produtoId);
    }

    public double calcularTotal() {
        double total = 0;
        for (ItemCarinho item : itens) {
            total += item.getProduto().getPreco() * item.getQuantidade();
        }
        return total;
    }

    public List<ItemCarinho> getItens() {
        return itens;
    }
    
    public void limparCarinho() {
        itens.clear();
    }

    public static class ItemCarinho {
        private Produto produto;
        private int quantidade;

        public ItemCarinho(Produto produto, int quantidade) {
            this.produto = produto;
            this.quantidade = quantidade;
        }

        public Produto getProduto() { 
            return produto; }
        
        public void setProduto(Produto produto) { 
            this.produto = produto; }
        
        public int getQuantidade() { 
            return quantidade; }
        
        public void setQuantidade(int quantidade) { 
            this.quantidade = quantidade; }
    }
}