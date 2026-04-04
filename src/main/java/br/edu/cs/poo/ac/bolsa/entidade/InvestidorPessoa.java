package br.edu.cs.poo.ac.bolsa.entidade; //pacote

//imports já que esses tipos não são básicos do Java (como String e int por exemplo)
import java.math.BigDecimal; //para números grandes e com precisão
import java.time.LocalDate; //representa data

import java.io.Serializable;

//Herança: Significa que InvestidorPessoa herda tudo de Investidor — todos os atributos
// e métodos. É como se InvestidorPessoa fosse um Investidor com informações
// extras (cpf, renda, faixaRenda).
public class InvestidorPessoa extends Investidor implements Serializable{

    //atributos privados (são tipo gavetas privadas que guardam a
    // memoria de cada valor da classe)
    //obs: sem 'final' porque nas classes os valores podem alterar
    private String cpf;
    private double renda;
    private FaixaRenda faixaRenda;

    // construtor padrão — necessário para o PersistenciaObjetos.jar reconstruir objetos do disco
    public InvestidorPessoa() {}

    //construtor público da classe, quando é chamado ele preenche cada valor:
    //obs: nesse caso também são passados como parâmetros os
    // atributos da superclasse Investidor
    public InvestidorPessoa(String nome, Endereco endereco,
                            LocalDate dataNascimento, BigDecimal bonus,
                            Contatos contatos, String cpf,
                            double renda, FaixaRenda faixaRenda) {

        //inicializa os atributos da superclasse Investidor
        super(nome, endereco, dataNascimento, bonus, contatos);

        //inicializa os atributos da própria classe InvestidorPessoa
        this.cpf = cpf;
        this.renda = renda;
        this.faixaRenda = faixaRenda;
    }

    //Métodos get públicos (são as "janelas" que permitem ler o que está nos atributos)
    //Métodos set públicos (permitem modificar o valor que está nos atributos)
    //obs: podem ser lidos e alterados por qualquer classe
    public String getCpf() {
        return cpf;
    }
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public double getRenda() {
        return renda;
    }
    public void setRenda(double renda) {
        this.renda = renda;
    }

    public FaixaRenda getFaixaRenda() {
        return faixaRenda;
    }
    public void setFaixaRenda(FaixaRenda faixaRenda) {
        this.faixaRenda = faixaRenda;
    }

    // dataNascimento é na verdade o dataCriacao da superclasse Investidor
    // como dataCriacao é protected, só é acessível aqui por ser subclasse
    // obs: no get ele retorna o get original da superclasse Investidor
    // (que já retorna a dataCriacao).
    // E no set ele só pega o set original da superclasse Investidor
    // (que já atualiza a dataCriacao).
    public LocalDate getDataNascimento() {
        return getDataCriacao();
    }
    public void setDataNascimento(LocalDate dataNascimento) {
        setDataCriacao(dataNascimento);
    }
}