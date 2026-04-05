package br.edu.cs.poo.ac.bolsa.dao;

import br.edu.cs.poo.ac.bolsa.entidade.InvestidorPessoa;

// classe responsável por salvar, buscar, alterar e excluir InvestidorPessoa no disco
// herda de DAOGenerico que tem o cadastro (PersistenciaObjetos.jar)
public class DAOInvestidorPessoa extends DAOGenerico {

    // construtor padrão — inicializa o cadastro dizendo qual tipo de objeto vai salvar
    public DAOInvestidorPessoa() {
        inicializarCadastro(InvestidorPessoa.class); // vai salvar/ler objetos do tipo InvestidorPessoa
    }

    // busca uma InvestidorPessoa no disco pelo cpf
    // retorna o objeto encontrado ou null se não existir
    public InvestidorPessoa buscar(String cpf) {
        return (InvestidorPessoa) cadastro.buscar(cpf); // cpf já é String, não precisa converter
    }

    // inclui uma InvestidorPessoa no disco
    // recebe o objeto inteiro pois precisa salvar todos os dados
    // retorna true se incluiu com sucesso, false se já existe uma pessoa com mesmo cpf
    public boolean incluir(InvestidorPessoa pessoa) {
        if (buscar(pessoa.getCpf()) == null) { // verifica se já existe pelo cpf
            cadastro.incluir(pessoa, pessoa.getCpf()); // salva no disco usando o cpf como chave
            return true;
        }

        else {
            return false; // já existe, não inclui
        }
    }

    // altera uma InvestidorPessoa já existente no disco
    // recebe o objeto inteiro pois substitui o objeto salvo pelo novo
    // retorna true se alterou com sucesso, false se não existe pessoa com esse cpf
    public boolean alterar(InvestidorPessoa pessoa) {
        if (buscar(pessoa.getCpf()) != null) { // verifica se existe pelo cpf
            cadastro.alterar(pessoa, pessoa.getCpf()); // substitui o objeto inteiro no disco
            return true;
        }

        else {
            return false; // não existe, não altera
        }
    }

    // exclui uma InvestidorPessoa do disco pelo cpf
    // recebe só o cpf pois não precisa do objeto inteiro pra excluir — só precisa saber qual excluir
    // retorna true se excluiu com sucesso, false se não existe pessoa com esse cpf
    public boolean excluir(String cpf) {
        if (buscar(cpf) != null) { // verifica se existe
            cadastro.excluir(cpf); // remove do disco
            return true;
        }

        else {
            return false; // não existe, não exclui
        }
    }
}