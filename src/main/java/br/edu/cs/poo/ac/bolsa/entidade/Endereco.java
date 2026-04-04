package br.edu.cs.poo.ac.bolsa.entidade; //pacote

import java.io.Serializable;

public class Endereco implements Serializable { //classe publica

    //atributos privados (são tipo gavetas privadas que guardam a memoria de cada valor da classe)
    //obs: sem 'final' porque nas classes os valores podem alterar
    private String logradouro;
    private String cep;
    private String numero;
    private String complemento;
    private String pais;
    private String estado;
    private String cidade;

    // construtor padrão — necessário para o PersistenciaObjetos.jar reconstruir objetos do disco
    public Endereco() {}

    //construtor publico da classe, quando é chamado ele preenche cada valor:
    public Endereco(String logradouro, String cep, String numero,
                    String complemento, String pais,
                    String estado, String cidade) {
        this.logradouro = logradouro;
        this.cep = cep;
        this.numero = numero;
        this.complemento = complemento;
        this.pais = pais;
        this.estado = estado;
        this.cidade = cidade;
    }

    //Métodos get públicos (são as "janelas" que permitem ler o que está nos atributos)
    //Métodos set públicos (permitem modificar o valor que está nos atributos)
    //podem ser lidos e alterados por qualquer classe
    public String getLogradouro() {
        return logradouro;
    }
    public void setLogradouro(String logradouro) {
        this.logradouro = logradouro;
    }

    public String getCep() {
        return cep;
    }
    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getNumero() {
        return numero;
    }
    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getComplemento() {
        return complemento;
    }
    public void setComplemento(String complemento) {
        this.complemento = complemento;
    }

    public String getPais() {
        return pais;
    }
    public void setPais(String pais) {
        this.pais = pais;
    }

    public String getEstado() {
        return estado;
    }
    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getCidade() {
        return cidade;
    }
    public void setCidade(String cidade) {
        this.cidade = cidade;
    }
}