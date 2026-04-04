package br.edu.cs.poo.ac.bolsa.entidade; //pacote

import java.io.Serializable;

//imports já que esses tipos não são básicos do Java (como String e int por exemplo)
import java.math.BigDecimal; //para números grandes e com precisão
import java.time.LocalDate; //representa data

public class Investidor implements Serializable { //classe pública

    //atributos privados (são tipo gavetas privadas que guardam a
    // memoria de cada valor da classe)
    //obs: sem 'final' porque nas classes os valores podem alterar
    private String nome;
    private Endereco endereco; //Composição: a classe Investidor
    // recebeu como atributo um objeto de outra classe (a classe Endereco)
    private LocalDate dataCriacao;
    private BigDecimal bonus = BigDecimal.ZERO; //definido como zero no início (entrega 4)
    private Contatos contatos; //Composição: a classe Investidor
    // recebeu como atributo um objeto de outra classe (a classe Contatos)

    // construtor padrão — necessário para o PersistenciaObjetos.jar reconstruir objetos do disco
    public Investidor() {}

    //construtor público da classe, quando é chamado ele preenche cada valor:
    public Investidor(String nome, Endereco endereco,
                      LocalDate dataCriacao, BigDecimal bonus,
                      Contatos contatos) {
        this.nome = nome;
        this.endereco = endereco;
        this.dataCriacao = dataCriacao;
        this.bonus = bonus;
        this.contatos = contatos;
    }

    //Métodos get públicos (são as "janelas" que permitem ler o que está nos atributos)
    //Métodos set públicos (permitem modificar o valor que está nos atributos)
    //obs: podem ser lidos e alterados por qualquer classe
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public Endereco getEndereco() { return endereco; }
    public void setEndereco(Endereco endereco) { this.endereco = endereco; }

    public Contatos getContatos() { return contatos; }
    public void setContatos(Contatos contatos) { this.contatos = contatos; }

    //Métodos get protegidos (são as "janelas" que permitem ler o que está nos atributos)
    //Métodos set protegidos (permitem modificar o valor que está nos atributos)
    //obs: só pode ser acessada por Investidor e suas subclasses
    //(como as subclasses InvestidorPessoa e InvestidorEmpresa)
    protected LocalDate getDataCriacao() { return dataCriacao; }
    protected void setDataCriacao(LocalDate dataCriacao) { this.dataCriacao = dataCriacao; }

    //Metodo só getter para bonus: ninguém altera diretamente, só
    // pelos métodos creditarBonus e debitarBonus
    public BigDecimal getBonus() { return bonus; }

    // calcula a idade em anos: ano atual menos o ano da dataCriacao
    // obs: não tem atributo 'idade' — é calculado na hora pra sempre estar atualizado
    public int getIdade() {
        return LocalDate.now().getYear() - dataCriacao.getYear();
    }

    // soma valor ao bonus
    // recebe parâmetro pois precisa saber quanto vai creditar
    // ignora se o valor for nulo (proteção contra nulo)
    public void creditarBonus(BigDecimal valor) {
        if (valor == null) return;
        this.bonus = this.bonus.add(valor); // .add() no lugar de + pois
        // BigDecimal é objeto, não tipo primitivo
    }

    // subtrai valor do bonus
    // recebe parâmetro pois precisa saber quanto vai debitar
    // ignora se o valor for nulo (proteção contra nulo)
    public void debitarBonus(BigDecimal valor) {
        if (valor == null) return;
        this.bonus = this.bonus.subtract(valor); // .subtract() no lugar de - pois
        // BigDecimal é objeto, não tipo primitivo
    }
}