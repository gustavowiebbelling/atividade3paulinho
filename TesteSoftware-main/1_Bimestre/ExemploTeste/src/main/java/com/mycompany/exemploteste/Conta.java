package com.mycompany.exemploteste;

public class Conta {
    
    private int numeroConta;
    private String cpf;
    private double valorInicial;

    public Conta(String cpf, double valorInicial) {
        this.cpf = cpf;
        this.valorInicial = valorInicial;
    }


    public int getNumeroConta() {
        return numeroConta;
    }

    public void setNumeroConta(int numeroConta) {
        this.numeroConta = numeroConta;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public double getValorInicial() {
        return valorInicial;
    }

    public void setValorInicial(double valorInicial) {
        this.valorInicial = valorInicial;
    }
    
    
    
}
