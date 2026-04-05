package br.edu.cs.poo.ac.bolsa.dao;

import br.edu.cs.poo.ac.bolsa.entidade.Ativo;

// classe responsável por salvar, buscar, alterar e excluir Ativos no disco
// herda de DAOGenerico que tem o cadastro (PersistenciaObjetos.jar)
public class DAOAtivo extends DAOGenerico {

    // construtor padrão — inicializa o cadastro dizendo qual tipo de objeto vai salvar
    public DAOAtivo() {
        inicializarCadastro(Ativo.class); // diz pro PersistenciaObjetos que vai salvar objetos do tipo Ativo
    }

    // busca um Ativo no disco pelo código
    // retorna o Ativo encontrado ou null se não existir
    public Ativo buscar(long codigo) {
        return (Ativo) cadastro.buscar("" + codigo); // converte o código pra String pra usar como chave
    }

    // inclui um Ativo no disco
    // retorna true se incluiu com sucesso, false se já existe um Ativo com mesmo código
    public boolean incluir(Ativo ativo) {
        if (buscar(ativo.getCodigo()) == null) { // verifica se já existe
            cadastro.incluir(ativo, "" + ativo.getCodigo()); // salva no disco usando o código como chave
            return true;
        }

        else {
            return false; // já existe, não inclui
        }
    }

    // altera um Ativo já existente no disco
    // retorna true se alterou com sucesso, false se não existe Ativo com esse código
    public boolean alterar(Ativo ativo) {
        if (buscar(ativo.getCodigo()) != null) { // verifica se existe
            cadastro.alterar(ativo, "" + ativo.getCodigo()); // atualiza no disco
            return true;
        }

        else {
            return false; // não existe, não altera
        }
    }

    // exclui um Ativo do disco pelo código
    // retorna true se excluiu com sucesso, false se não existe Ativo com esse código
    public boolean excluir(long codigo) {
        if (buscar(codigo) != null) { // verifica se existe
            cadastro.excluir("" + codigo); // remove do disco
            return true;
        }

        else {
            return false; // não existe, não exclui
        }
    }
}