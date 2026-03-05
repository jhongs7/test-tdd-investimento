# Projeto TDD - Investimento em Poupança

Este é um projeto acadêmico desenvolvido para praticar a metodologia 
Test-Driven Development (TDD) utilizando Java e JUnit no ambiente NetBeans.

## Sobre o Projeto

O programa simula um investimento em poupança com taxa de 0,5% ao mês. 
O desenvolvimento seguiu o ciclo clássico do TDD:

1. Escrita do teste (que inicialmente falha)
2. Implementação do código mínimo para passar no teste
3. Refatoração e melhoria do código

## Tecnologias Utilizadas

- Java
- JUnit 4
- NetBeans IDE
- Git e GitHub

## Estrutura do Projeto
investimento/
├── src/
│ └── com/
│ └── mycompany/
│ └── investimento/
│ ├── Poupanca.java
│ └── TestePoupanca.java
└── README.md

## Como Executar os Testes

1. Abra o projeto no NetBeans
2. Navegue até o arquivo `TestePoupanca.java`
3. Clique com o botão direito e selecione "Run File" (ou pressione Shift + F6)
4. O resultado esperado é uma barra verde indicando que os testes passaram

## Funcionamento da Aplicação

A classe `Poupanca` realiza o cálculo de juros compostos com base em dois parâmetros:

- **valor**: montante inicial investido
- **tempo**: período em meses

O método `simulador()` retorna o valor total após o período com os juros aplicados.

### Exemplos de Cálculo

| Valor Inicial | Período | Retorno |
|---------------|---------|---------|
| R$ 1.000,00 | 1 mês | R$ 1.005,00 |
| R$ 1.000,00 | 3 meses | R$ 1.015,08 |
| R$ 500,00 | 6 meses | R$ 515,19 |

## Testes Implementados

### Teste para 1 mês
```java
@Test
public void testInvest() {
    Double valor = 1000.00;
    int tempo = 1;
    Double retorno = 1005.00;
    
    Poupanca poup = new Poupanca(valor, tempo);
    assertEquals(retorno, poup.simulador());
}

@Test
public void testInvest3Meses() {
    Double valor = 1000.00;
    int tempo = 3;
    Double retorno = 1015.075125;
    
    Poupanca poup = new Poupanca(valor, tempo);
    assertEquals(retorno, poup.simulador(), 0.0001);
}
