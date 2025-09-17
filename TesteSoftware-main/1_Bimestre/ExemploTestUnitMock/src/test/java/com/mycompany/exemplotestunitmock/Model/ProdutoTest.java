package com.mycompany.exemplotestunitmock.Model;

import com.mycompany.TrabalhoMock.model.Produto;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProdutoTest {

    @Test
    public void testReduzirEstoqueComSucesso() {
        Produto produto = new Produto(1, "Notebook", 2500.0, 10);
        boolean resultado = produto.reduzirEstoque(3);
        
        assertTrue(resultado);
        assertEquals(7, produto.getEstoque());
    }

    @Test
    public void testReduzirEstoqueComFalha() {
        Produto produto = new Produto(1, "Notebook", 2500.0, 5);
        boolean resultado = produto.reduzirEstoque(8);
        
        assertFalse(resultado);
        assertEquals(5, produto.getEstoque());
    }
}