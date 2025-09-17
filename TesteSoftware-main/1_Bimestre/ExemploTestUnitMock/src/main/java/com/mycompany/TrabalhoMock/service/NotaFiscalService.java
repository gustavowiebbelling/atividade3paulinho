package com.mycompany.TrabalhoMock.service;

import com.mycompany.TrabalhoMock.model.Produto;
import java.util.List;

public interface NotaFiscalService {
    void emitirNota(double valor, List<Produto> produtos);
}