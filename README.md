# Projeto Controle de Estoque — Refatoração Java
< Este projeto foi desenvolvido como atividade acadêmica para analisar, melhorar e testar um sistema de controle de estoque em Java. Durante o desenvolvimento, foram trabalhados conceitos de leitura e escrita de arquivos, tratamento de erros, refatoração de código, testes, organização e qualidade de software.

# 1. Identificação do Projeto

- **Projeto:** Controle de Estoque
- **Contexto:** Sistema de gerenciamento de produtos e movimentações.
- **Aluno:** Rafael Reis Táparo
- **RA:** 250891
- **Curso:** Análise e Desenvolvimento de Sistemas
- **Disciplina:** UX/UI e Testes de Software
- **Professor:** Daniel Ohata
- **Semestre:** 2026.2

## 1.1 Visão Geral

O projeto Controle de Estoque foi desenvolvido em Java com o objetivo de consultar a quantidade de produtos e registrar saídas de mercadorias.

A aplicação utiliza arquivos externos para armazenar as informações. O arquivo `estoque.csv` contém os códigos e as quantidades dos produtos, enquanto o arquivo `movimentacoes.txt` registra as saídas realizadas.

O projeto também tem como finalidade demonstrar a aplicação de técnicas de refatoração, organização do código, tratamento de exceções e realização de testes para verificar o funcionamento do sistema.

## 1.2 Problema Identificado

O código inicial do sistema apresentava oportunidades de melhoria relacionadas à organização, legibilidade e manutenção, dificultando a compreensão de algumas partes do programa.

Também foi identificada a necessidade de melhorar a validação das informações e o tratamento de erros durante a leitura e escrita dos arquivos.

Por isso, foi realizada uma refatoração com o objetivo de tornar o código mais organizado, legível e fácil de compreender e testar.

## 1.3 Objetivos

### Objetivo geral

Refatorar o sistema de controle de estoque desenvolvido em Java, melhorando a organização do código, corrigindo possíveis problemas e realizando testes para verificar seu funcionamento e facilitar futuras manutenções.

### Objetivos técnicos

- Aplicar técnicas de refatoração para melhorar a organização do código.
- Separar as responsabilidades dos métodos.
- Melhorar a legibilidade e compreensão do programa.
- Implementar validações para entradas inválidas.
- Utilizar tratamento de exceções durante a manipulação de arquivos.
- Realizar leitura e escrita de informações em arquivos externos.
- Criar testes para verificar o funcionamento dos métodos.
- Comparar o comportamento do código original e refatorado.
- Identificar possíveis problemas e melhorias no sistema.

# 2. Instruções de Execução

Para executar o projeto, é necessário possuir o Java JDK instalado e configurado no computador, além de um editor de código, como o Visual Studio Code.

## 2.1 Estrutura do Projeto

O projeto está organizado da seguinte maneira:

```text
atividade-caixa-branca/
│
├── original/
│   └── EstoqueArquivo.java
│
├── revisado/
│   └── EstoqueArquivo.java
│
├── testes/
│   └── TesteEstoqueArquivo.java
│
├── evidencias/
│   ├── teste original/
│   └── teste revisado/
│
└── README.md
```

- `original/`: contém a versão inicial do código.
- `revisado/`: contém a versão refatorada do sistema.
- `testes/`: contém a classe utilizada para executar os testes.
- `evidencias/`: armazena imagens e registros das etapas do projeto.
- `README.md`: apresenta a documentação do projeto.

## 2.2 Como Executar

1. Abra a pasta principal do projeto no Visual Studio Code.
2. Abra o terminal integrado.
3. Verifique se o Java está instalado utilizando:

```bash
java -version
```

4. Na pasta principal do projeto, compile os arquivos Java:

```bash
javac -d bin original/EstoqueArquivo.java revisado/EstoqueArquivo.java testes/TesteEstoqueArquivo.java
```

5. Execute a classe de testes:

```bash
java -cp bin testes.TesteEstoqueArquivo
```

A pasta `bin` será criada automaticamente para armazenar os arquivos compilados.

## 2.3 Execução dos Testes

Ao executar a classe `TesteEstoqueArquivo`, o programa prepara automaticamente o arquivo `estoque.csv` com dados de exemplo e realiza cinco testes para verificar:

- Consulta de produto existente;
- Registro de saída válida;
- Tentativa de saída maior que o estoque disponível;
- Consulta de produto inexistente;
- Consulta da última movimentação registrada.

Os resultados são apresentados no terminal, indicando se cada teste foi aprovado ou reprovado.

# 3. Análise Estática

A análise estática foi realizada com o objetivo de identificar possíveis problemas no código antes da execução do sistema.

Foram avaliados aspectos como:

- Organização e legibilidade do código;
- Nomes de classes e variáveis;
- Tratamento de exceções;
- Validação de dados;
- Utilização de estruturas de repetição;
- Possíveis erros de programação;
- Organização da arquitetura.

Os resultados estão registrados na planilha **PLANO_DE_TESTE.xlsx**, na aba **CAIXA BRANCA (ESTÁTICO)**.

### Principais pontos avaliados

| Verificação | Resultado | Observação |
|---|---|---|
| Documentação JavaDoc | Não | Foram identificadas oportunidades para documentar classes e métodos. |
| Nomes de classes e variáveis | Sim | Os nomes permitem compreender suas responsabilidades. |
| Estruturas de repetição | Sim | O laço `while` possui condição de encerramento. |
| Possíveis erros de referência nula | Não identificado na versão revisada | O método `registrarSaida()` valida o código antes de utilizá-lo. |
| Variáveis não inicializadas | Não identificado | As variáveis utilizadas possuem inicialização. |
| Arquitetura definida | Não avaliado | Não foi identificada uma arquitetura formal documentada. |
| Tratamento de exceções | Sim | São tratados erros de leitura, escrita e conversão numérica. |

A análise ajudou a identificar pontos de melhoria e orientou as alterações realizadas durante a refatoração.

# 4. Grafos de Fluxo de Controle

Foram elaborados dois grafos de fluxo de controle utilizando a ferramenta Draw.io, representando o funcionamento do sistema antes e depois da refatoração.

- **Grafo 1 – Código Original:** representa o fluxo de execução da classe `EstoqueArquivo` antes das melhorias.
- **Grafo 2 – Código Refatorado:** representa o fluxo de execução após a implementação das correções.

Os dois grafos apresentam os principais caminhos de execução dos métodos:

- `consultarQuantidade()`;
- `registrarSaida()`;
- `getUltimaMovimentacao()`.

## 4.1 Grafo do Código Original

O primeiro grafo representa o funcionamento dos métodos antes da refatoração, incluindo as condições de busca de produtos, registro de saídas e retorno da última movimentação.

**Inserir imagem do grafo original:**

```text
diagramas/grafo-original.png
```

## 4.2 Grafo do Código Refatorado

O segundo grafo apresenta o fluxo após as melhorias, incluindo as validações de entrada, o tratamento de exceções e o fechamento automático dos arquivos.

**Inserir imagem do grafo refatorado:**

```text
diagramas/grafo-refatorado.png
```

## 4.3 Convenções Utilizadas

| Elemento | Significado |
|---|---|
| Oval | Início ou fim do método |
