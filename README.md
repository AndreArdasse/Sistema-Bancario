# 🏦 Sistema Bancário

Projeto em **Java** que modela um sistema bancário simples usando os pilares da **Programação Orientada a Objetos** (herança, polimorfismo, encapsulamento e abstração). O sistema representa contas bancárias com operações de depósito e saque, e dois tipos especializados de conta: **Conta Corrente** (com cheque especial) e **Conta Poupança** (com rendimento).

> ⚠️ **Status:** projeto em desenvolvimento. Veja a seção [Status e próximos passos](#-status-e-próximos-passos).

## 📋 Sumário

- [Funcionalidades](#-funcionalidades)
- [Modelo de classes](#-modelo-de-classes)
- [Estrutura do projeto](#-estrutura-do-projeto)
- [Como executar](#-como-executar)
- [Conceitos de POO aplicados](#-conceitos-de-poo-aplicados)
- [Status e próximos passos](#-status-e-próximos-passos)

## ✨ Funcionalidades

- **Depósito** com validação de valor positivo.
- **Saque** com validação de valor positivo e de saldo suficiente.
- **Conta Corrente** com limite de cheque especial.
- **Conta Poupança** com taxa de rendimento.
- Tratamento de erros com `IllegalArgumentException` e mensagens claras.

## 🧩 Modelo de classes

```
            ┌──────────────────────────┐
            │     Conta (abstract)     │
            ├──────────────────────────┤
            │ - numero: int            │
            │ - titular: String        │
            │ # saldo: double          │
            ├──────────────────────────┤
            │ + depositar(valor)       │
            │ ~ sacar(valor)           │
            └────────────┬─────────────┘
                         │ extends
          ┌──────────────┴───────────────┐
          │                              │
┌─────────▼──────────────┐   ┌───────────▼────────────┐
│     ContaCorrente      │   │     ContaPoupanca      │
├────────────────────────┤   ├────────────────────────┤
│ - limiteChequeEspecial │   │ - taxaRendimento       │
├────────────────────────┤   ├────────────────────────┤
│ + sacar(valor)         │   │ + aplicarRendimento()  │
└────────────────────────┘   └────────────────────────┘
```

| Classe | Descrição |
| --- | --- |
| `Conta` | Classe abstrata base. Guarda número, titular e saldo, e implementa `depositar` e `sacar` com as validações. |
| `ContaCorrente` | Estende `Conta`. Possui `limiteChequeEspecial` e sobrescreve `sacar` para considerar o limite. |
| `ContaPoupanca` | Estende `Conta`. Possui `taxaRendimento` e o método `aplicarRendimento`. |
| `Main` | Ponto de entrada da aplicação. |

## 📁 Estrutura do projeto

```
Sistema-Bancario/
└── src/
    ├── Conta.java
    ├── ContaCorrente.java
    ├── ContaPoupanca.java
    └── Main.java
```

## 🚀 Como executar

### Pré-requisitos

- [JDK](https://adoptium.net/) 11 ou superior instalado.

### Passos

```bash
# 1. Clone o repositório
git clone https://github.com/<seu-usuario>/Sistema-Bancario.git
cd Sistema-Bancario

# 2. Compile os arquivos
javac -d out src/*.java

# 3. Execute
java -cp out Main
```

> Substitua `<seu-usuario>` pelo seu usuário do GitHub. Você também pode abrir a pasta no IntelliJ IDEA, Eclipse ou VS Code e executar a classe `Main` diretamente.

## 🎓 Conceitos de POO aplicados

- **Abstração:** `Conta` é abstrata e define o comportamento comum a todas as contas.
- **Herança:** `ContaCorrente` e `ContaPoupanca` reaproveitam atributos e métodos de `Conta`.
- **Polimorfismo:** `ContaCorrente` sobrescreve `sacar` com uma regra própria (`@Override`).
- **Encapsulamento:** atributos `private`/`protected`, acessados por meio de métodos.

## 🛠️ Status e próximos passos

O projeto está em fase inicial. Itens planejados:

- [ ] Implementar a classe `Main` com exemplos de uso e/ou menu interativo.
- [ ] Concluir `ContaCorrente.sacar` (atualizar o saldo após o saque considerando o cheque especial).
- [ ] Implementar `ContaPoupanca.aplicarRendimento`.
- [ ] Adicionar getters (ex.: `getSaldo`, `getTitular`) e método de consulta de saldo.
- [ ] Adicionar transferência entre contas.
- [ ] Criar testes unitários (JUnit).
- [ ] Criar uma exceção própria para saldo insuficiente.

## 🤝 Contribuindo

Sugestões e melhorias são bem-vindas! Abra uma *issue* ou envie um *pull request*.

## 👤 Autor

Feito por **André Ardasse** — [GitHub](https://github.com/AndreArdasse)
