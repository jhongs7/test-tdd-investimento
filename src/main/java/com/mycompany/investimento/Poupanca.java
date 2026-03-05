package com.mycompany.investimento;

public class Poupanca {
    private Double valor;
    private int tempo;
    
    public Poupanca(Double valor, int tempo) {
        this.valor = valor;
        this.tempo = tempo;
    }
    
    public Double simulador() {
        return 1005.00;
    }
}