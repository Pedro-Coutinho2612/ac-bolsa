package br.edu.cs.poo.ac.bolsa.entidade; //pacote

import java.io.Serializable;

public enum FaixaRenda implements Serializable { //enum publico

    //possiveis constantes do enum:
    REGULAR(1, "Renda regular", 10000.00, 50000.00),
    DIFERENCIADA(2, "Renda diferenciada", 5000.01, 300000.00),
    PREMIUM(3, "Renda premium", 300000.01, 100000000.00);

    //atributos privados (são tipo gavetas privadas que guardam a memoria de cada valor da constante)
    //obs: com 'final' porque nos enums os valores são fixos
    private final int codigo;
    private final String descricao;
    private final double valorInicial;
    private final double valorFinal;

    //construtor privado do enum, quando a constante foi criada ele chama esse construtor e preenche os valores
    private FaixaRenda(int codigo, String descricao,
                       double valorInicial, double valorFinal) {
        this.codigo = codigo;
        this.descricao = descricao;
        this.valorInicial = valorInicial;
        this.valorFinal = valorFinal;
    }

    //Métodos get públicos (são as "janelas" que permitem ler o que está nos atributos)
    public int getCodigo() { return codigo; }
    public String getDescricao() { return descricao; }
    public double getValorInicial() { return valorInicial; }
    public double getValorFinal() { return valorFinal; }
}