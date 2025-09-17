package com.mycompany.exemplotestunitmock.service;

import com.mycompany.TrabalhoMock.model.Produto;
import com.mycompany.TrabalhoMock.service.CarrinhoDeCompras;
import com.mycompany.TrabalhoMock.service.DescontoService;
import com.mycompany.TrabalhoMock.service.PagamentoService;
import com.mycompany.TrabalhoMock.service.NotaFiscalService;
import com.mycompany.TrabalhoMock.service.VendasService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.ArgumentMatchers.anyDouble;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class VendasServiceTest {
    @Mock private DescontoService descontoService;
    @Mock private PagamentoService pagamentoService;
    @Mock private NotaFiscalService notaFiscalService;
    
    private VendasService vendasService;
    private CarrinhoDeCompras carrinho;
    private Produto produto;

    @BeforeEach
    public void setUp() {
        vendasService = new VendasService(descontoService, pagamentoService, notaFiscalService);
        carrinho = new CarrinhoDeCompras();
        produto = new Produto(1, "Notebook", 2500.0, 10);
    }

    @Test
    public void testVendaComSucesso() {
        carrinho.adicionarProduto(produto, 2);
        
        when(descontoService.aplicarDesconto(5000.0)).thenReturn(4500.0);
        when(pagamentoService.processarPagamento(4500.0)).thenReturn(true);
        
        boolean resultado = vendasService.realizarVenda(carrinho);
        
        assertTrue(resultado);
        assertEquals(8, produto.getEstoque());
        verify(notaFiscalService, times(1)).emitirNota(eq(4500.0), anyList());
    }

    @Test
    public void testVendaComFalhaNoPagamento() {
        carrinho.adicionarProduto(produto, 2);
        
        when(descontoService.aplicarDesconto(5000.0)).thenReturn(4500.0);
        when(pagamentoService.processarPagamento(4500.0)).thenReturn(false);
        
        boolean resultado = vendasService.realizarVenda(carrinho);
        
        assertFalse(resultado);
        assertEquals(10, produto.getEstoque());
        verify(notaFiscalService, never()).emitirNota(anyDouble(), anyList());
    }

    @Test
    public void testVendaComEstoqueInsuficiente() {
        carrinho.adicionarProduto(produto, 15);
        
        boolean resultado = vendasService.realizarVenda(carrinho);
        
        assertFalse(resultado);
        verify(pagamentoService, never()).processarPagamento(anyDouble());
        verify(notaFiscalService, never()).emitirNota(anyDouble(), anyList());
    }

    @Test
    public void testVendaComExcecaoNoPagamento() {
        carrinho.adicionarProduto(produto, 2);
        
        when(descontoService.aplicarDesconto(5000.0)).thenReturn(4500.0);
        when(pagamentoService.processarPagamento(4500.0)).thenThrow(new RuntimeException("Erro no processamento"));
        
        boolean resultado = vendasService.realizarVenda(carrinho);
        
        assertFalse(resultado);
        assertEquals(10, produto.getEstoque());
        verify(notaFiscalService, never()).emitirNota(anyDouble(), anyList());
    }
}