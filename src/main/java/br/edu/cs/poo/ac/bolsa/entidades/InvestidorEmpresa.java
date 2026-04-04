package br.edu.cs.poo.ac.bolsa.entidades; //pacote

//imports já que esses tipos não são básicos do Java (como String e int por exemplo)
import java.math.BigDecimal; //para números grandes e com precisão
import java.time.LocalDate; //representa data

//Herança: Significa que InvestidorEmpresa herda tudo de Investidor — todos os atributos
// e métodos. É como se InvestidorEmpresa fosse um Investidor com informações
// extras (cnpj, faturamento).
public class InvestidorEmpresa extends Investidor {

    //atributos privados (são tipo gavetas privadas que guardam a
    // memoria de cada valor da classe)
    //obs: sem 'final' porque nas classes os valores podem alterar
    private String cnpj;
    private double faturamento;

    //construtor público da classe, quando é chamado ele preenche cada valor:
    //obs: nesse caso também são passados como parâmetros os
    // atributos da superclasse Investidor
    public InvestidorEmpresa(String nome, Endereco endereco,
                             LocalDate dataAbertura, BigDecimal bonus,
                             Contatos contatos, String cnpj,
                             double faturamento) {

        //inicializa os atributos da superclasse Investidor
        super(nome, endereco, dataAbertura, bonus, contatos);

        //inicializa os atributos da própria classe InvestidorEmpresa
        this.cnpj = cnpj;
        this.faturamento = faturamento;
    }

    //Métodos get públicos (são as "janelas" que permitem ler o que está nos atributos)
    //Métodos set públicos (permitem modificar o valor que está nos atributos)
    //obs: podem ser lidos e alterados por qualquer classe
    public String getCnpj() { return cnpj; }
    public void setCnpj(String cnpj) { this.cnpj = cnpj; }

    public double getFaturamento() {
        return faturamento;
    }
    public void setFaturamento(double faturamento) {
        this.faturamento = faturamento;
    }

    // dataAbertura é na verdade o dataCriacao da superclasse Investidor
    // como dataCriacao é protected, só é acessível aqui por ser subclasse
    // obs: no get ele retorna o get original da superclasse Investidor
    // (que já retorna a dataCriacao).
    // E no set ele só pega o set original da superclasse Investidor
    // (que já atualiza a dataCriacao).
    public LocalDate getDataAbertura() {
        return getDataCriacao();
    }
    public void setDataAbertura(LocalDate dataAbertura) {
        setDataCriacao(dataAbertura);
    }
}