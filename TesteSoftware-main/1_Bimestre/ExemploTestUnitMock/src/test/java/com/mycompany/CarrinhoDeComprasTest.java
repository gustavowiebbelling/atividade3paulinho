package com.mycompany;
import com.mycompany.TrabalhoMock.model.Produto;

import com.mycompany.TrabalhoMock.service.CarrinhoDeCompras;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CarrinhoDeComprasTest {
    private CarrinhoDeCompras carinho;
    private Produto produto1;
    private Produto produto2;

    @BeforeEach
    public void setUp() {
        carinho = new CarrinhoDeCompras();
        produto1 = new Produto(1, "Notebook", 2500.0, 10);
        produto2 = new Produto(2, "Mouse", 50.0, 20);
    }

    @Test
    public void testAdicionarProduto() {
        carinho.adicionarProduto(produto1, 2);
        assertEquals(1, carinho.getItens().size());
        assertEquals(2, carinho.getItens().get(0).getQuantidade());
    }

    @Test
    public void testAdicionarProdutoExistente() {
        carinho.adicionarProduto(produto1, 2);
        carinho.adicionarProduto(produto1, 3);
        
        assertEquals(1, carinho.getItens().size());
        assertEquals(5, carinho.getItens().get(0).getQuantidade());
    }

    @Test
    public void testRemoverProduto() {
        carinho.adicionarProduto(produto1, 1);
        carinho.adicionarProduto(produto2, 1);
        
        carinho.removerProduto(1);
        
        assertEquals(1, carinho.getItens().size());
        assertEquals(2, carinho.getItens().get(0).getProduto().getId());
    }

    @Test
    public void testCalcularTotal() {
        carinho.adicionarProduto(produto1, 2);
        carinho.adicionarProduto(produto2, 3);
        
        double totalEsperado = (2500.0 * 2) + (50.0 * 3);
        assertEquals(totalEsperado, carinho.calcularTotal(), 0.001);
    }
}