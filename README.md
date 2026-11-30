# Projeto Controle de Estoque

Este projeto foi desenvolvido como atividade acadêmica para analisar, melhorar e testar um sistema de controle de estoque em Java. Durante o desenvolvimento, foram trabalhados conceitos de leitura e escrita de arquivos, tratamento de erros, refatoração de código, testes, organização e qualidade de software.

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
├── evidencias/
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
├── Grafo Original.PNG
├── Grafo Revisado.PNG
├── Grafos.drawio
├── PLANO_DE_TESTE.xlsx
└── README.md
```

O projeto está organizado da seguinte maneira:

original/: contém a versão inicial do código.

revisado/: contém a versão refatorada do sistema.

testes/: contém a classe responsável pela execução dos testes.

evidencias/: armazena imagens e registros das etapas do projeto.

Grafo Original.PNG: imagem do grafo de fluxo de controle do código original.

Grafo Revisado.PNG: imagem do grafo de fluxo de controle do código revisado.

Grafos.drawio: arquivo editável contendo os diagramas desenvolvidos no Draw.io.

PLANO_DE_TESTE.xlsx: planilha utilizada para registrar as análises e os testes realizados.

README.md: documentação do projeto.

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
| Documentação | Sim | O Código foi comentado durante sua criação |
| Nomes de classes e variáveis | Sim | Os nomes permitem compreender suas responsabilidades. |
| Estruturas de repetição | Sim | O laço `while` possui condição de encerramento. |
| Possíveis erros de referência nula | Não identificado na versão revisada | O método `registrarSaida()` valida o código antes de utilizá-lo. |
| Variáveis não inicializadas | Não | As variáveis utilizadas possuem inicialização. |
| Arquitetura definida | Não | Não foi identificada uma arquitetura formal documentada. |
| Tratamento de exceções | Sim | São tratados erros de leitura, escrita e conversão numérica. |

A análise ajudou a identificar pontos de melhoria e orientou as alterações realizadas durante a refatoração.

# 4. Grafos de Fluxo de Controle

Foram elaborados dois grafos de fluxo de controle utilizando a ferramenta Draw.io, representando o funcionamento do sistema antes e depois da refatoração.

- **Grafo 1 – Código Original:** representa o fluxo de execução da classe `EstoqueArquivo` antes das melhorias.
- **Grafo 2 – Código Refatorado:** representa o fluxo de execução após a implementação das correções.

Os dois grafos apresentam os principais caminhos de execução dos métodos:

- `consultarQuantidade()`;
- `registrarSaida()`;

## 4.1 Grafo do Código Original

O primeiro grafo representa o funcionamento dos métodos antes da refatoração, incluindo as condições de busca de produtos, registro de saídas e retorno da última movimentação.

<img width="1108" height="575" alt="image" src="https://github.com/user-attachments/assets/142c0a8f-ca46-4f41-9cba-cecfb534fe5c" />

## 4.2 Grafo do Código Refatorado

O segundo grafo apresenta o fluxo após as melhorias, incluindo as validações de entrada, o tratamento de exceções e o fechamento automático dos arquivos.

<img width="1107" height="436" alt="Grafo Revisado" src="https://github.com/user-attachments/assets/af72e5f0-be7a-4315-90be-55cbb3e84529" />

## 4.3 Convenções Utilizadas

| Elemento | Significado |
|---|---|
| Oval | Início ou fim do método |
| Retângulo | Processo ou instrução |
| Losango | Decisão ou condição |
| Seta | Direção do fluxo de execução |
| Sim/Não | Resultado de uma condição |
| Caminho de exceção | Representa o tratamento de um erro |

Os grafos permitem visualizar as decisões existentes no código e compreender como o fluxo foi alterado após a refatoração.

# 5. Cálculo da Complexidade Ciclomática V(G)

A complexidade ciclomática representa a quantidade de caminhos linearmente independentes existentes em um método. Ela ajuda a identificar quantos caminhos básicos precisam ser considerados durante os testes.

Para realizar o cálculo, foi utilizada a fórmula:

**V(G) = D + 1**

Onde:

- `V(G)`: complexidade ciclomática;
- `D`: quantidade de pontos de decisão;
- `1`: caminho inicial do método.

Foram consideradas as condições individuais dos operadores lógicos `&&` e `||` como decisões separadas. Os tratamentos de exceção foram representados nos grafos, mas não foram contabilizados como decisões independentes neste cálculo.

## 5.1 Código Original

| Método | Decisões | Cálculo | V(G) |
|---|---:|---|---:|
| `consultarQuantidade()` | 2 | 2 + 1 | 3 |
| `registrarSaida()` | 1 | 1 + 1 | 2 |
| **Total** | **3** | | **5** |

## 5.2 Código Refatorado

| Método | Decisões | Cálculo | V(G) |
|---|---:|---|---:|
| `consultarQuantidade()` | 3 | 3 + 1 | 4 |
| `registrarSaida()` | 4 | 4 + 1 | 5 |
| **Total** | **7** | | **9** |

## 5.3 Comparação

O aumento da complexidade ocorreu devido à inclusão de novas validações e verificações no código revisado. Essas condições tornam o sistema mais seguro, mas também aumentam a quantidade de caminhos independentes que precisam ser considerados durante os testes.

# 6. Caminhos Básicos

Os caminhos básicos representam sequências independentes de execução que permitem testar diferentes possibilidades do sistema.

## 6.1 Código Original

**Método `consultarQuantidade()`:**

- Caminho 1: Não existe próxima linha no arquivo e o método retorna zero.
- Caminho 2: Existem linhas, mas o produto não é encontrado.
- Caminho 3: O produto é encontrado, sua quantidade é convertida e retornada.

**Método `registrarSaida()`:**

- Caminho 1: A quantidade solicitada está disponível, a movimentação é registrada e o método retorna `true`.
- Caminho 2: A quantidade solicitada é maior que a disponível e o método retorna `false`.

**Método `getUltimaMovimentacao()`:**

- Caminho 1: Retorna o código da última movimentação armazenada.

## 6.2 Código Refatorado

**Método `consultarQuantidade()`:**

- Caminho 1: Não existe próxima linha no arquivo.
- Caminho 2: A linha não possui pelo menos duas colunas.
- Caminho 3: O produto não corresponde ao código informado.
- Caminho 4: O produto é encontrado e sua quantidade é convertida.

Também existem caminhos de tratamento para erros de leitura e conversão numérica, representados nos grafos.

**Método `registrarSaida()`:**

- Caminho 1: O código informado é nulo.
- Caminho 2: O código informado está vazio.
- Caminho 3: A quantidade informada é menor ou igual a zero.
- Caminho 4: A quantidade solicitada é maior que a disponível.
- Caminho 5: A saída é válida e a movimentação é registrada.

Também existe um caminho de tratamento para falhas durante a gravação do arquivo.

**Método `getUltimaMovimentacao()`:**

- Caminho 1: Retorna o código da última movimentação armazenada.

# 7. Matriz de Casos de Teste e Resultados

Foi desenvolvida uma classe de teste chamada `TesteEstoqueArquivo.java`, que realiza comparações entre os resultados esperados e obtidos.

Os testes foram realizados para verificar as principais funcionalidades do sistema.

| ID | Caso de teste | Entrada | Resultado esperado | Resultado obtido | Status |
|---|---|---|---|---|---|
| CT01 | Consultar produto existente | Código `001` | `50` | `50` | Aprovado |
| CT02 | Registrar saída válida | Código `001`, quantidade `10` | `true` | `true` | Aprovado |
| CT03 | Saída maior que o estoque | Código `001`, quantidade `100` | `false` | `false` | Aprovado |
| CT04 | Consultar produto inexistente | Código `999` | `0` | `0` | Aprovado |
| CT05 | Consultar última movimentação | Após CT02 | `001` | `001` | Aprovado |

Os resultados são apresentados no console com as mensagens `APROVADO` ou `REPROVADO`, facilitando a identificação de possíveis problemas.

Os testes apresentados verificam os cenários implementados na classe `TesteEstoqueArquivo`.

# 8. Correções Implementadas e Comparação Antes/Depois

Durante a refatoração, foram identificados problemas no código original e implementadas melhorias para aumentar a segurança, a organização e a legibilidade.

| Problema identificado | Código original | Código refatorado |
|---|---|---|
| Fechamento de arquivos | Não garantia o fechamento dos arquivos. | Utiliza `try-with-resources`. |
| Tratamento de erros | Ignorava as exceções de entrada e saída. | Apresenta mensagens de erro. |
| Validação do código | Não verificava código nulo ou vazio. | Verifica se o código é válido. |
| Validação da quantidade | Não impedia quantidades negativas ou iguais a zero. | Impede quantidades menores ou iguais a zero. |
| Verificação das colunas | Acessava as posições sem verificar o tamanho do vetor. | Verifica se existem pelo menos duas colunas. |
| Conversão numérica | Não tratava valores inválidos na conversão. | Trata `NumberFormatException`. |
| Organização dos arquivos | Utilizava os nomes dos arquivos diretamente nos métodos. | Centraliza os nomes em constantes. |

As alterações contribuíram para deixar o código mais organizado, legível e preparado para futuras manutenções.

# 9. Limitações do Sistema

Apesar das melhorias realizadas, o sistema ainda apresenta algumas limitações:

- O sistema utiliza arquivos CSV e TXT para armazenar as informações, não possuindo banco de dados.
- O registro de uma saída é armazenado em `movimentacoes.txt`, mas não atualiza automaticamente a quantidade no arquivo `estoque.csv`.
- Não existe uma interface gráfica para interação com o usuário.
- O sistema não possui autenticação ou controle de acesso.
- A última movimentação é armazenada apenas em memória, sendo perdida quando o objeto ou a aplicação é reiniciado.
- Os testes implementados verificam alguns cenários principais, mas ainda não cobrem todas as situações possíveis.

Essas limitações podem ser consideradas em futuras versões do projeto.

# 10. Conclusão

O desenvolvimento do projeto Controle de Estoque permitiu aplicar conhecimentos de programação Java e boas práticas de desenvolvimento de software.

Durante a atividade, foram realizadas melhorias no código por meio da refatoração, organização dos métodos, validação de informações e tratamento de exceções.

Também foram desenvolvidos testes para verificar o funcionamento das principais operações do sistema, permitindo identificar se os resultados obtidos estavam de acordo com os resultados esperados.

A análise estática, a construção dos grafos de fluxo de controle e o cálculo da complexidade ciclomática contribuíram para compreender melhor a estrutura do programa e a importância dos testes na identificação de possíveis falhas.

Com isso, foi possível compreender a importância da refatoração e dos testes para melhorar a qualidade, a organização e a manutenção de um software.

# 11. Referências

- Códigos-fonte original fornecido pelo professor e refatorado desenvolvido durante a atividade.
- Material didático disponibilizado pelo professor na disciplina.
- Draw.io. Ferramenta utilizada para elaboração dos diagramas de fluxo de controle. Disponível em: https://www.drawio.com/

# 12. Uso de Inteligência Artificial

A Inteligência Artificial foi utilizada como ferramenta de apoio durante o desenvolvimento do projeto, principalmente para auxiliar na compreensão do código Java original e na realização da refatoração da classe `EstoqueArquivo`.

A IA foi utilizada para:

- **Análise do código:** ajudar a identificar possíveis erros, problemas de organização e pontos que poderiam ser melhorados.
- **Refatoração:** auxiliar na melhoria da estrutura do código, incluindo o tratamento de exceções, validações e fechamento adequado dos arquivos.
- **Documentação:** ajudar na elaboração e organização do arquivo README.md, explicando as funcionalidades e os objetivos do projeto.
- **Testes:** auxiliar na elaboração de cenários de teste para verificar o funcionamento dos métodos.
- **Diagramas:** apoiar a compreensão do fluxo de execução dos métodos para a criação dos diagramas no Draw.io.

A utilização da IA teve como objetivo facilitar o desenvolvimento, esclarecer dúvidas e apoiar o aprendizado dos conceitos trabalhados na atividade. Todo o conteúdo gerado foi analisado e adaptado conforme as necessidades do projeto, servindo como apoio, e não como substituição do aluno.
