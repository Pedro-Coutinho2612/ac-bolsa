package br.edu.cs.poo.ac.bolsa.negocio;

//imports já que esses tipos não são básicos do Java
import java.math.BigDecimal; //para números grandes e com precisão
import java.time.LocalDate; //representa data

import br.edu.cs.poo.ac.bolsa.entidade.Contatos;
import br.edu.cs.poo.ac.bolsa.entidade.Endereco;
import br.edu.cs.poo.ac.bolsa.entidade.InvestidorEmpresa;
import br.edu.cs.poo.ac.bolsa.entidade.InvestidorPessoa;

// classe que representa os dados comuns de qualquer investidor
// serve como "ponte" entre InvestidorEmpresa e InvestidorPessoa
// o InvestidorMediator usa ela pra validar os dados em comum dos dois tipos
public class DadosInvestidor {

    // atributos privados — são os dados em comum entre InvestidorEmpresa e InvestidorPessoa
    private String nome;
    private Endereco endereco;   // Composição
    private LocalDate dataCriacao;
    private BigDecimal bonus;
    private Contatos contatos;   // Composição
    private boolean ehInvestidorEmpresa; // flag que identifica o tipo do investidor

    // construtor padrão — necessário para o PersistenciaObjetos.jar
    public DadosInvestidor() {}

    // construtor que recebe um InvestidorEmpresa ou InvestidorPessoa
    // e extrai os dados em comum pra esse objeto
    public DadosInvestidor(InvestidorEmpresa ie, InvestidorPessoa ip) {
        if (ie != null) {
            // se for empresa, pega os dados do InvestidorEmpresa
            this.nome = ie.getNome();
            this.endereco = ie.getEndereco();
            this.dataCriacao = ie.getDataAbertura(); // dataAbertura = dataCriacao da empresa
            this.bonus = ie.getBonus();
            this.contatos = ie.getContatos();
            this.ehInvestidorEmpresa = true;
        } else if (ip != null) {
            // se for pessoa, pega os dados do InvestidorPessoa
            this.nome = ip.getNome();
            this.endereco = ip.getEndereco();
            this.dataCriacao = ip.getDataNascimento(); // dataNascimento = dataCriacao da pessoa
            this.bonus = ip.getBonus();
            this.contatos = ip.getContatos();
            this.ehInvestidorEmpresa = false;
        }
    }

    // retorna true se for InvestidorEmpresa, false se for InvestidorPessoa
    public boolean ehInvestidorEmpresa() {
        return ehInvestidorEmpresa;
    }

    // getters e setters públicos dos atributos
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public Endereco getEndereco() { return endereco; }
    public void setEndereco(Endereco endereco) { this.endereco = endereco; }

    public LocalDate getDataCriacao() { return dataCriacao; }
    public void setDataCriacao(LocalDate dataCriacao) { this.dataCriacao = dataCriacao; }

    public BigDecimal getBonus() { return bonus; }
    public void setBonus(BigDecimal bonus) { this.bonus = bonus; }

    public Contatos getContatos() { return contatos; }
    public void setContatos(Contatos contatos) { this.contatos = contatos; }
}