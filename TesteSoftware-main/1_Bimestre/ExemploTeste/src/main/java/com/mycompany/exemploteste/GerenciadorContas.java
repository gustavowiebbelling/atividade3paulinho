package com.mycompany.exemploteste;

import java.util.ArrayList;

public class GerenciadorContas {
    
    private ArrayList<Conta> listaContasAbertas = new ArrayList<>();
    
    public void abrirConta(Conta conta){
        if(conta.getCpf() != null){
            conta.setNumeroConta((int) (Math.random() * 1000));
            
            listaContasAbertas.add(conta);
                   
        }
    }
    
    public ArrayList<Conta> getContasAbertas(){
        return listaContasAbertas;
    }
    
}
