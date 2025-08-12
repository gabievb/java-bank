# 🏦 Sistema Bancário em Java

Este é um aplicativo bancário de interface simples, utilizando linha de comando, desenvolvido em Java como "Desafio de projeto" do Bootcamp "Java e IA para iniciantes" da DIO. O projeto simula operações bancárias básicas, incluindo gerenciamento de contas, transações e um sistema de investimento exclusivo.

---

## 📋 Especificações:

O programa oferece uma variedade de funcionalidades bancárias:

-   **👤 Gerenciamento de contas:**
    - Criação de contas com múltiplas chaves Pix.
    - Depósitos em contas.
    - Saques em contas.
    - Transferência de dinheiro entre contas.
    - Visualização detalhada do histórico da conta.
-   **📈 Sistema de investimento:**
    - Criação de investimentos, podendo incluir taxas de impostos ou rendimentos específicas.
    - Vinculação de investimento a uma conta e criação de "Carteira de Investimentos".
    - Invistimento do dinheiro da conta principal na carteira de investimentos.
    - Retirada de fundos da carteira de investimentos de volta para a conta principal.
    - Simulação do crescimento do investimento atualizando todas as carteiras de investimentos com base em sua taxa de rendimento.
-   **📄 Listas:**
    - Lista de todas as contas criadas.
    - Lista de todos os tipos de investimento.
    - Lista de todas as carteiras de investimento ativas.

---

## 🛠️ Sobre o projeto:

Este sistema bancário foi construido com o Java 21 e o Gradle (inclui um wrapper Gradle `gradlew`).

**💡 Principais Conceitos:**

O projeto é construído em torno de alguns conceitos-chave de modelagem:

Em vez de representar fundos como um tipo numérico simples (`double` ou `BigDecimal`), este projeto utiliza uma abordagem mais granular. O saldo de uma conta é determinado por uma `List<Money>`.
- **`Money`**: Cada objeto `Money` representa uma unidade monetária (por exemplo, um centavo). Ele contém um histórico completo de auditoria (`MoneyAudit`) de todas as transações das quais participou.
- **`Wallet`**: Uma classe abstrata que contém uma `List<Money>`. Ela fornece a mecânica básica para adicionar e remover fundos.
- `AccountWallet`: Representa uma conta bancária padrão, identificada por chaves PIX.
- `InvestmentWallet`: Representa a carteira de investimentos de um usuário, vinculada a uma `AccountWallet` e a um tipo específico de `Investimento`.

Este design permite um registro de transações detalhado e imutável para cada unidade monetária no sistema.

**🏛️ Estrutura:**

O projeto é organizado nos seguintes pacotes:

-   `br.com.dio`
    - `Main.java`: Este é o ponto de entrada do aplicativo, contendo a entrada do usuário e o menu principal.
-   `model`
    - Contém todos os modelos de domínio principais, como `Wallet`, `AccountWallet`, `InvestmentWallet`, `Money`, `Investment`, etc..
-   `repository`
    - Atua como uma camada de acesso a dados (na memória). Gerencia as coleções de `AccountWallet`s e `Investment`s e contém a lógica de negócios para as operações.
-   `exceptions`
    - Classes de exceção personalizadas para lidar com cenários de erro específicos (por exemplo, `AccountNotFoundException`, `NotEnoughFundsException`).

---

## 📖 Como utilizar:

Ao executar o aplicativo, você verá um menu:

```
Olá, seja bem-vindo ao DIO Bank!
Selecione uma das opções:
1 - Criar conta
2 - Criar um investimento
...
14 - Sair
> 1
Informe as chaves pix(separadas por ';'):
teste@gmail.com
Informe o valor inicial de depósito:
10000
Conta criada: Wallet{service=ACCOUNT, money= R$100,0}AccountWallet{pix=[teste@gmail.com]}
```
