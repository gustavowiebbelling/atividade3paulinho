package com.mycompany.exemploteste;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalcularTest {
    
    private Calcular calc;
    
    public CalcularTest() {
    }

    @BeforeEach
    public void setUp() {
        calc = new Calcular();
    }

    @org.junit.jupiter.api.Test
    public void testSomeMethod() {
        
        assertEquals(4 ,calc.somarValores(2, 2));
        assertEquals(6 ,calc.somarValores(3, 3));
        assertEquals(4 ,calc.somarValores(3, 1));
        
    }
    
}
