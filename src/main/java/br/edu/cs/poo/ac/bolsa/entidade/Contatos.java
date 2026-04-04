package br.edu.cs.poo.ac.bolsa.entidade; //pacote

import java.io.Serializable;

public class Contatos implements Serializable { //classe publica

    //atributos privados (são tipo gavetas privadas que guardam a memoria de cada valor da classe)
    //obs: sem 'final' porque nas classes os valores podem alterar
    private String email;
    private String telefoneFixo;
    private String telefoneCelular;
    private String numeroWhatsApp;
    private String nomeParaContato;

    // construtor padrão — necessário para o PersistenciaObjetos.jar reconstruir objetos do disco
    public Contatos() {}

    //construtor publico da classe, quando é chamado ele preenche cada valor:
    public Contatos(String email, String telefoneFixo, String telefoneCelular,
                    String numeroWhatsApp, String nomeParaContato) {
        this.email = email;
        this.telefoneFixo = telefoneFixo;
        this.telefoneCelular = telefoneCelular;
        this.numeroWhatsApp = numeroWhatsApp;
        this.nomeParaContato = nomeParaContato;
    }

    //Métodos get públicos (são as "janelas" que permitem ler o que está nos atributos)
    //Métodos set públicos (permitem modificar o valor que está nos atributos)
    //podem ser lidos e alterados por qualquer classe
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefoneFixo() {
        return telefoneFixo;
    }
    public void setTelefoneFixo(String telefoneFixo) {
        this.telefoneFixo = telefoneFixo;
    }

    public String getTelefoneCelular() {
        return telefoneCelular;
    }
    public void setTelefoneCelular(String telefoneCelular) {
        this.telefoneCelular = telefoneCelular;
    }

    public String getNumeroWhatsApp() {
        return numeroWhatsApp;
    }
    public void setNumeroWhatsApp(String numeroWhatsApp) {
        this.numeroWhatsApp = numeroWhatsApp;
    }

    public String getNomeParaContato() {
        return nomeParaContato;
    }
    public void setNomeParaContato(String nomeParaContato) {
        this.nomeParaContato = nomeParaContato;
    }
}