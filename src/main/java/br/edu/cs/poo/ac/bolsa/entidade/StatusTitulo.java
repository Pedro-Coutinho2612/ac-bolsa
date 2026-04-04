package br.edu.cs.poo.ac.bolsa.entidade; //pacote

import java.io.Serializable;

public enum StatusTitulo implements Serializable { //enum publico, como o professor pediu

    //possiveis constantes do enum:
    ATIVO(1, "Titulo ativo"),
    CANCELADO(2, "Titulo cancelado"),
    VENCIDO(3, "Titulo vencido");

    //atributos privados (são tipo gavetas privadas que guardam a memoria de cada valor da constante)
    //obs: com 'final' porque nos enums os valores são fixos
    private final int codigo;
    private final String descricao;

    //construtor privado do enum, quando a constante foi criada ele chama esse construtor e preenche os valores
    private StatusTitulo(int codigo, String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    //Métodos get públicos (são as "janelas" que permitem ler o que está nos atributos)
    public int getCodigo() {
        return codigo;
    }
    public String getDescricao() {
        return descricao;
    }
}