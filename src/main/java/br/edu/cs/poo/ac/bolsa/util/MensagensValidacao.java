package br.edu.cs.poo.ac.bolsa.util;

import java.util.ArrayList;
import java.util.List;

// classe que guarda uma lista de mensagens de erro de validação
public class MensagensValidacao {

    // lista interna que armazena as mensagens
    private List<String> mensagens = new ArrayList<String>();

    // adiciona uma mensagem de erro na lista
    public void adicionar(String mensagem) {
        mensagens.add(mensagem);
    }

    // junta outra lista de mensagens na lista atual
    public void adicionar(MensagensValidacao lista) {
        mensagens.addAll(lista.mensagens);
    }

    // retorna true se não houver nenhuma mensagem de erro (validação ok!)
    public boolean estaVazio() {
        return mensagens.isEmpty();
    }

    // retorna todas as mensagens como um array de Strings
    public String[] getMensagens() {
        String[] arr = new String[mensagens.size()];
        int i = 0;
        for (String string : mensagens) {
            arr[i] = string;
            i++;
        }
        return arr;
    }
}