package br.edu.cs.poo.ac.bolsa.dao;

import br.edu.cs.poo.ac.bolsa.entidade.InvestidorEmpresa;

// classe responsável por salvar, buscar, alterar e excluir InvestidorEmpresa no disco
// herda de DAOGenerico que tem o cadastro (PersistenciaObjetos.jar)
public class DAOInvestidorEmpresa extends DAOGenerico {

    // construtor padrão — inicializa o cadastro dizendo qual tipo de objeto vai salvar
    public DAOInvestidorEmpresa() {
        inicializarCadastro(InvestidorEmpresa.class); // vai salvar/ler objetos do tipo InvestidorEmpresa
    }

    // busca uma InvestidorEmpresa no disco pelo cnpj
    // retorna o objeto encontrado ou null se não existir
    public InvestidorEmpresa buscar(String cnpj) {
        return (InvestidorEmpresa) cadastro.buscar(cnpj); // cnpj já é String, não precisa converter
    }

    // inclui uma InvestidorEmpresa no disco
    // recebe o objeto inteiro pois precisa salvar todos os dados
    // retorna true se incluiu com sucesso, false se já existe uma empresa com mesmo cnpj
    public boolean incluir(InvestidorEmpresa empresa) {
        if (buscar(empresa.getCnpj()) == null) { // verifica se já existe pelo cnpj
            cadastro.incluir(empresa, empresa.getCnpj()); // salva no disco usando o cnpj como chave
            return true;
        }

        else {
            return false; // já existe, não inclui
        }
    }

    // altera uma InvestidorEmpresa já existente no disco
    // recebe o objeto inteiro pois substitui o objeto salvo pelo novo
    // retorna true se alterou com sucesso, false se não existe empresa com esse cnpj
    public boolean alterar(InvestidorEmpresa empresa) {
        if (buscar(empresa.getCnpj()) != null) { // verifica se existe pelo cnpj
            cadastro.alterar(empresa, empresa.getCnpj()); // substitui o objeto inteiro no disco
            return true;
        }

        else {
            return false; // não existe, não altera
        }
    }

    // exclui uma InvestidorEmpresa do disco pelo cnpj
    // recebe só o cnpj pois não precisa do objeto inteiro pra excluir — só precisa saber qual excluir
    // retorna true se excluiu com sucesso, false se não existe empresa com esse cnpj
    public boolean excluir(String cnpj) {
        if (buscar(cnpj) != null) { // verifica se existe
            cadastro.excluir(cnpj); // remove do disco
            return true;
        }

        else {
            return false; // não existe, não exclui
        }
    }
}