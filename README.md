🏦 Sistema Bancário Simples

Um programa em Java para gerenciamento básico de contas bancárias, incluindo cadastro, depósito, saque, consulta de saldo e listagem de contas. Desenvolvido como exemplo de aplicação console com validações de entrada.

 Descrição

Este projeto simula um sistema bancário onde o usuário pode:
- Cadastrar múltiplas contas com nome, número da conta e saldo inicial.
- Operar em contas existentes (depósito, saque, consulta de saldo).
- Listar todas as contas cadastradas.
- Validações para evitar números de conta duplicados ou operações em contas inexistentes.

O programa é dividido em classes: `Main` (para cadastro inicial), `OperacoesService` (para operações) e `Conta` (modelo de dados).

🔥 Funcionalidades

- **Cadastro de Contas**:
  - Solicita o número de pessoas a cadastrar.
  - Para cada conta: nome do proprietário, número da conta (único), saldo inicial.
  - Validação para impedir números de conta duplicados.
- **Operações em Contas**:
  - Depósito: Adiciona valor ao saldo.
  - Saque: Subtrai valor do saldo (com verificação de saldo suficiente).
  - Consulta de Saldo: Exibe o saldo atual.
  - Listagem: Mostra todas as contas cadastradas.
- **Validações**:
  - Números de conta únicos no cadastro.
  - Verificação de existência da conta antes de operações.
  - Entradas inválidas (ex.: números não inteiros) são tratadas com mensagens de erro.

## Tecnologias Utilizadas

- **Linguagem**: Java (versao 21).
- **Bibliotecas**: 
  - `java.util.Scanner` para entrada do usuário.
  - `java.util.List` e `java.util.ArrayList` para armazenamento de contas.
  - IDE: IntelliJ IDEA

## Como Usar

### Pré-requisitos
- JDK (Java Development Kit) instalado (versão 8+).
- Git para clonar o repositório.

### Instalação e Execução
1. **Clone o repositório**:
   ```bash
   git clone https://github.com/seu-usuario/nome-do-repositorio.git
   cd nome-do-repositorio

## Exemplo de Execução

=== Cadastro ===
Quantas pessoas vão ser cadastradas? 2
Nome do proprietario: João
Numero da Conta: 123
Saldo: 100.0
Nome do proprietario: Maria
Numero da Conta: 456
Saldo: 200.0

Qual das contas vc quer operar? 123
=== Menu ===
[1] Depositar
[2] Sacar
[3] Consultar saldo
[4] Listar contas
[5] Sair do sistema
Escolha uma opção: 1
Valor a depositar: 50
Depósito feito com sucesso. Novo saldo: 150.0
