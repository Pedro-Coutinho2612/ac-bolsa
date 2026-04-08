package br.edu.cs.poo.ac.bolsa.negocio;

import br.edu.cs.poo.ac.bolsa.dao.DAOAtivo;
import br.edu.cs.poo.ac.bolsa.entidade.Ativo;
import br.edu.cs.poo.ac.bolsa.util.MensagensValidacao;

// MEDIATOR = camada de negócio
// Fica entre a tela (que o usuário vê) e o DAO (que salva no disco)
// Responsabilidade: VALIDAR os dados antes de mandar para o DAO salvar
// Fluxo: Tela → AtivoMediator (valida) → DAOAtivo (salva no disco)
public class AtivoMediator {

    // SINGLETON — garante que só existe UMA instância dessa classe no programa inteiro
    // Por quê? Não faz sentido ter dois gerenciadores de Ativo ao mesmo tempo
    private static AtivoMediator instancia;

    // o DAO é o "braço" que acessa o disco — o Mediator usa ele para salvar/buscar
    private DAOAtivo dao = new DAOAtivo();

    // construtor privado — ninguém cria AtivoMediator com "new" de fora
    // a única forma de obter a instância é pelo método getInstancia()
    private AtivoMediator() {}

    // método estático que retorna a única instância do AtivoMediator
    // se ainda não existir, cria uma. Se já existir, retorna a mesma.
    public static AtivoMediator getInstancia() {
        if (instancia == null) {
            instancia = new AtivoMediator(); // cria pela primeira vez
        }
        return instancia; // retorna sempre a mesma instância
    }

    // VALIDAÇÃO — método privado que verifica se os dados do Ativo estão corretos
    // retorna um MensagensValidacao com os erros encontrados
    // se não houver erros, MensagensValidacao estará vazio (msgs.estaVazio() == true)
    private MensagensValidacao validar(Ativo ativo) {
        MensagensValidacao msgs = new MensagensValidacao(); // começa sem erros

        // proteção contra null — se o objeto inteiro for nulo, não tem nem como validar
        if (ativo == null) {
            msgs.adicionar("Ativo é obrigatório.");
            return msgs; // retorna logo, não adianta continuar validando
        }

        // código deve ser maior que zero (0 ou negativo não faz sentido como identificador)
        if (ativo.getCodigo() <= 0)
            msgs.adicionar("Código deve ser maior que zero.");

        // descrição é obrigatória — null ou só espaços em branco é considerado vazio
        if (ativo.getDescricao() == null || ativo.getDescricao().trim().isEmpty())
            msgs.adicionar("Descrição é obrigatória.");

        // valorMínimo deve ser maior que zero E menor ou igual ao valorMáximo
        if (ativo.getValorMinimoAplicacao() <= 0 ||
                ativo.getValorMinimoAplicacao() > ativo.getValorMaximoAplicacao())
            msgs.adicionar("Valor mínimo de aplicação inválido.");

        // valorMáximo deve ser maior que zero E maior ou igual ao valorMínimo
        if (ativo.getValorMaximoAplicacao() <= 0 ||
                ativo.getValorMaximoAplicacao() < ativo.getValorMinimoAplicacao())
            msgs.adicionar("Valor máximo de aplicação inválido.");

        // taxaMínima deve ser >= 0 E menor ou igual à taxaMáxima
        if (ativo.getTaxaMensalMinima() < 0 ||
                ativo.getTaxaMensalMinima() > ativo.getTaxaMensalMaxima())
            msgs.adicionar("Taxa mensal mínima inválida.");

        // taxaMáxima deve ser >= 0 E maior ou igual à taxaMínima
        if (ativo.getTaxaMensalMaxima() < 0 ||
                ativo.getTaxaMensalMaxima() < ativo.getTaxaMensalMinima())
            msgs.adicionar("Taxa mensal máxima inválida.");

        // faixaMinimaPermitida é obrigatória — define quem pode investir nesse ativo
        if (ativo.getFaixaMinimaPermitida() == null)
            msgs.adicionar("Faixa mínima permitida é obrigatória.");

        // prazo deve ser maior que zero (0 ou negativo não faz sentido como prazo)
        if (ativo.getPrazoEmMeses() <= 0)
            msgs.adicionar("Prazo em meses deve ser maior que zero.");

        return msgs; // retorna todas as mensagens de erro encontradas (ou vazio se tudo ok)
    }

    // INCLUIR — valida e salva um novo Ativo no disco
    public MensagensValidacao incluir(Ativo ativo) {
        MensagensValidacao msgs = validar(ativo); // valida primeiro

        if (msgs.estaVazio()) { // só salva se não houver erros
            if (!dao.incluir(ativo)) // tenta incluir no disco
                msgs.adicionar("Ativo já existente."); // se retornou false, já existe
        }

        return msgs;
    }

    // ALTERAR — valida e atualiza um Ativo já existente no disco
    public MensagensValidacao alterar(Ativo ativo) {
        MensagensValidacao msgs = validar(ativo); // valida primeiro

        if (msgs.estaVazio()) { // só altera se não houver erros
            if (!dao.alterar(ativo)) // tenta alterar no disco
                msgs.adicionar("Ativo não existente."); // se retornou false, não existe
        }

        return msgs;
    }

    // EXCLUIR — remove um Ativo do disco pelo código
    // não recebe o objeto inteiro — só precisa do código para saber qual excluir
    public MensagensValidacao excluir(long codigo) {
        MensagensValidacao msgs = new MensagensValidacao();

        if (codigo <= 0) { // valida o código antes de tentar excluir
            msgs.adicionar("Código deve ser maior que zero.");
            return msgs;
        }

        if (!dao.excluir(codigo)) // tenta excluir no disco
            msgs.adicionar("Ativo não existente."); // se retornou false, não existe

        return msgs;
    }

    // BUSCAR — procura um Ativo no disco pelo código
    // retorna o Ativo encontrado ou null se não existir ou código inválido
    public Ativo buscar(long codigo) {
        if (codigo <= 0) return null; // código inválido — nem tenta buscar
        return dao.buscar(codigo); // delega a busca para o DAO
    }
}