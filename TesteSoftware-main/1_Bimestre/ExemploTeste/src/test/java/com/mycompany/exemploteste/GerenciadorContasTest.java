package com.mycompany.exemploteste;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GerenciadorContasTest {
    
    private GerenciadorContas gerenciador;
    
    public GerenciadorContasTest() {
    }
    
    @BeforeEach
    public void setUp() {
        gerenciador = new GerenciadorContas();
    }
    

    @Test
    public void testAbrirConta() {
        
        Conta conta  = new Conta("12334556700", 1000.0);
        gerenciador.abrirConta(conta);
        
        assertEquals(1, gerenciador.getContasAbertas().size());
        
        Conta contaCriada = gerenciador.getContasAbertas().get(0);
        assertEquals("12334556700", contaCriada.getCpf());
        assertEquals(1000.0, contaCriada.getValorInicial());
        assertTrue(contaCriada.getNumeroConta() > 0);
        
        
    }
    
}
