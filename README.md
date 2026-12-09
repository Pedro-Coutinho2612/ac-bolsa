# AC Bolsa

Sistema de controle de investimentos desenvolvido em Java para a disciplina de Programação Orientada a Objetos (POO) da CESAR School.

## Sobre o projeto

O AC Bolsa permite cadastrar e gerenciar investidores, ativos e títulos. Os investidores podem ser pessoa física ou pessoa jurídica, e cada tipo tem suas próprias regras de cadastro. Antes de qualquer inclusão ou alteração, o sistema valida os dados e retorna mensagens explicando o que está incorreto.

## Funcionalidades

- Cadastro de investidores pessoa física (por CPF) e pessoa jurídica (por CNPJ)
- Cadastro de ativos e títulos
- Operações de incluir, buscar, alterar e excluir
- Classificação automática do investidor pessoa física por faixa de renda

## Regras de validação

- CPF e CNPJ válidos
- Nome, endereço, contatos e data de criação obrigatórios
- Data de criação não pode ser futura
- E-mail em formato válido
- Pelo menos um telefone informado (fixo, celular ou WhatsApp), apenas com números
- Nome para contato obrigatório para pessoa jurídica
- Renda mínima de R$ 10.000 para pessoa física
- Faturamento mínimo de R$ 100.000 para pessoa jurídica
- Bônus maior ou igual a zero

## Estrutura

O código segue uma arquitetura em camadas, em que cada parte tem uma responsabilidade:

- `entidade`: classes de domínio, como investidores, endereço, contatos, ativos e títulos
- `dao`: classes de acesso a dados, responsáveis por salvar e buscar os objetos em
