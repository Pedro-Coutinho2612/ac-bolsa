package br.edu.cs.poo.ac.bolsa.dao;

import br.edu.cs.poo.ac.bolsa.entidade.Titulo;

// classe responsável por salvar, buscar, alterar e excluir Titulo no disco
// herda de DAOGenerico que tem o cadastro (PersistenciaObjetos.jar)
public class DAOTitulo extends DAOGenerico {

    // construtor padrão — inicializa o cadastro dizendo qual tipo de objeto vai salvar
    public DAOTitulo() {
        inicializarCadastro(Titulo.class); // vai salvar/ler objetos do tipo Titulo
    }

    // busca um Titulo no disco pelo numero
    // retorna o objeto encontrado ou null se não existir
    public Titulo buscar(String numero) {
        return (Titulo) cadastro.buscar(numero); // numero já é String, não precisa converter
    }

    // inclui um Titulo no disco
    // recebe o objeto inteiro pois precisa salvar todos os dados
    // retorna true se incluiu com sucesso, false se já existe um titulo com mesmo numero
    public boolean incluir(Titulo titulo) {
        if (buscar(titulo.getNumero()) == null) { // verifica se já existe pelo numero
            cadastro.incluir(titulo, titulo.getNumero()); // salva no disco usando o numero como chave
            return true;
        }

        else {
            return false; // já existe, não inclui
        }
    }

    // altera um Titulo já existente no disco
    // recebe o objeto inteiro pois substitui o objeto salvo pelo novo
    // retorna true se alterou com sucesso, false se não existe titulo com esse numero
    public boolean alterar(Titulo titulo) {
        if (buscar(titulo.getNumero()) != null) { // verifica se existe pelo numero
            cadastro.alterar(titulo, titulo.getNumero()); // substitui o objeto inteiro no disco
            return true;
        }

        else {
            return false; // não existe, não altera
        }
    }

    // exclui um Titulo do disco pelo numero
    // recebe só o numero pois não precisa do objeto inteiro pra excluir — só precisa saber qual excluir
    // retorna true se excluiu com sucesso, false se não existe titulo com esse numero
    public boolean excluir(String numero) {
        if (buscar(numero) != null) { // verifica se existe
            cadastro.excluir(numero); // remove do disco
            return true;
        }

        else {
            return false; // não existe, não exclui
        }
    }
}