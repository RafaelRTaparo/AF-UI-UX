# Projeto Controle de Estoque — Refatoração Java
> Este projeto foi desenvolvido como atividade acadêmica para analisar, melhorar e testar um sistema de controle de estoque em Java. Durante o desenvolvimento, foram trabalhados conceitos de leitura e escrita de arquivos, tratamento de erros, refatoração de código, testes, organização e qualidade de software.

# 1. Identificação do Projeto

Projeto: Controle de Estoque

Contexto: Sistema de gerenciamento de produtos e movimentações.

Aluno: Rafael Reis Táparo

RA: 250891

Curso: Análise e Desenvolvimento de Sistemas

Disciplina: UX/UI e Testes de Software

Professor: Daniel Ohata

Semestre: 2026.2

# 2. Visão Geral

O projeto Controle de Estoque foi desenvolvido em Java com o objetivo de consultar a quantidade de produtos e registrar saídas de mercadorias.

A aplicação utiliza arquivos externos para armazenar as informações. O arquivo estoque.csv contém os códigos e as quantidades dos produtos, enquanto o arquivo movimentacoes.txt registra as saídas realizadas.

O projeto também tem como finalidade demonstrar a aplicação de técnicas de refatoração, organização do código, tratamento de exceções e realização de testes para verificar o funcionamento do sistema.

# 3. Problema

O código inicial do sistema apresentava oportunidades de melhoria relacionadas à organização, legibilidade e manutenção, dificultando a compreensão de algumas partes do programa.

Também foi identificada a necessidade de melhorar a validação das informações e o tratamento de erros durante a leitura e escrita dos arquivos.

Por isso, foi realizada uma refatoração com o objetivo de tornar o código mais organizado, legível e fácil de compreender e testar.

# 4. Objetivo

# 4.1 Objetivo Geral

Refatorar o sistema de controle de estoque desenvolvido em Java, melhorando a organização do código, corrigindo possíveis problemas e realizando testes para garantir seu funcionamento e facilitar futuras manutenções.

# 4.2 Objetivos Técnicos

Aplicar técnicas de refatoração para melhorar a organização do código.

Separar as responsabilidades dos métodos.

Melhorar a legibilidade e compreensão do programa.

Implementar validações para entradas inválidas.

Utilizar tratamento de exceções durante a manipulação de arquivos.

Realizar leitura e escrita de informações em arquivos externos.

Criar testes para verificar o funcionamento dos métodos.

Comparar o comportamento do código original e refatorado.

Identificar possíveis problemas e melhorias no sistema.

# 5. Escopo Funcional

| ID   | Funcionalidade                  | Descrição                                                        | Status |
|------|---------------------------------|------------------------------------------------------------------|--------|
| RF01 | Consultar estoque               | Consulta a quantidade de um produto pelo seu código.            | Implementado |
| RF02 | Localizar produto               | Procura o produto no arquivo `estoque.csv`.                      | Implementado |
| RF03 | Registrar saída                 | Registra a retirada de produtos no arquivo `movimentacoes.txt`.  | Implementado |
| RF04 | Validar quantidade              | Impede saídas com quantidade igual ou menor que zero.            | Implementado |
| RF05 | Validar disponibilidade         | Impede saídas maiores que a quantidade disponível.              | Implementado |
| RF06 | Validar código                  | Impede registros com código nulo ou vazio.                       | Implementado |
| RF07 | Consultar última movimentação   | Retorna o código do último produto movimentado.                   | Implementado |
| RF08 | Tratar erros                    | Trata erros durante a leitura e escrita dos arquivos.            | Implementado |

# 6. Requisitos Não Funcionais

| ID   | Requisito                  | Descrição                                                        | Status |
|------|----------------------------|------------------------------------------------------------------|--------|
| RNF01 | Linguagem de programação  | O sistema deve ser desenvolvido utilizando a linguagem Java.     | Atendido |
| RNF02 | Organização do código      | O código deve ser organizado em classes e métodos.                | Atendido |
| RNF03 | Tratamento de erros        | O sistema deve tratar erros durante a leitura e escrita dos arquivos. | Atendido |
| RNF04 | Armazenamento de dados     | Os dados devem ser armazenados em arquivos de texto, como CSV e TXT. | Atendido |
| RNF05 | Legibilidade               | O código deve possuir nomes claros e organização que facilite sua compreensão. | Atendido |
| RNF06 | Manutenção                 | O código deve permitir futuras alterações e melhorias.           | Atendido |

# 7. Tecnologias Utilizadas

| Tecnologia | Descrição |
|---|---|
| Visual Studio Code | Ambiente utilizado para editar e executar o código Java. |
| Java | Linguagem utilizada para desenvolver o sistema. |
| Git | Ferramenta utilizada para controlar as versões do projeto. |
| GitHub | Plataforma utilizada para armazenar o repositório remoto. |
| Arquivo CSV | Utilizado para armazenar os dados dos produtos e suas quantidades. |
| Arquivo TXT | Utilizado para registrar as movimentações do estoque. |
| Markdown | Linguagem utilizada para estruturar o arquivo README.md. |

# 8. Estrutura do Projeto

atividade-caixa-branca/
│
├── src/
│   ├── original/
│   │   └── EstoqueArquivo.java
│   │
│   ├── revisado/
│   │   └── EstoqueArquivo.java
│   │
│   └── testes/
│       └── TesteEstoqueArquivo.java
│
├── evidencias/
│   ├── teste original/
│   ├── teste revisado/
│  
│
└── README.md

O projeto foi organizado em pastas para facilitar a identificação dos arquivos e manter uma estrutura simples.

src/: contém os arquivos principais do código-fonte.

original/: contém a versão inicial do código.

revisado/: contém a versão refatorada do sistema.

testes/: contém a classe utilizada para executar os testes.

EstoqueArquivo.java: possui os métodos responsáveis pela consulta e registro de saídas.

TesteEstoqueArquivo.java: executa os testes e compara os resultados esperados com os obtidos.

evidencias/: contém imagens e registros das etapas do projeto.

README.md: apresenta as informações gerais, objetivos, funcionalidades e resultados do projeto.

# 9. Funcionalidades Implementadas

Consulta de estoque

Realiza a leitura do arquivo estoque.csv para localizar um produto pelo código e retornar sua quantidade disponível.

# Exemplo:

001;50

002;30

003;100

Ao consultar o produto 001, o sistema retorna a quantidade 50.

# Registro de saída

Permite registrar a retirada de produtos, informando o código e a quantidade desejada.

# Exemplo:

001;10

Esse registro indica a saída de 10 unidades do produto 001.

# Validação de quantidade

O sistema verifica se a quantidade informada é válida. Não permite registrar saídas com quantidades iguais ou menores que zero.

# Validação de estoque disponível

Antes de registrar uma saída, o sistema consulta a quantidade disponível e verifica se existe estoque suficiente.

# Tratamento de erros

O sistema utiliza tratamento de exceções para lidar com possíveis problemas durante a leitura e escrita dos arquivos.

Entre os erros tratados estão:

IOException: problemas durante a manipulação dos arquivos.

NumberFormatException: quantidade armazenada em formato numérico inválido.

# 10. Testes do Sistema

Foi desenvolvida uma classe de teste chamada TesteEstoqueArquivo.java, que realiza comparações entre os resultados esperados e obtidos.

Os testes foram realizados para verificar as principais funcionalidades do sistema.

| Teste | Descrição | Resultado Esperado |
|---|---|---|
| Teste 1 | Consultar produto existente | `50` |
| Teste 2 | Registrar saída válida | `true` |
| Teste 3 | Registrar saída maior que o estoque | `false` |
| Teste 4 | Consultar produto inexistente | `0` |
| Teste 5 | Consultar última movimentação | `001` |

Os resultados são apresentados no console com as mensagens APROVADO ou REPROVADO, facilitando a identificação de possíveis problemas.

# 11. Instruções de Execução

Para executar o projeto, é necessário possuir o Java JDK instalado e configurado no computador, além de um editor de código, como o Visual Studio Code.

# Estrutura do Projeto

O projeto está organizado em três pacotes principais:

original: contém a versão original da classe EstoqueArquivo.

revisado: contém a versão refatorada da classe EstoqueArquivo.

testes: contém a classe TesteEstoqueArquivo, responsável pela execução dos testes.

# Como Executar

Abra a pasta do projeto no Visual Studio Code.

Abra o terminal integrado.

Verifique se o Java está instalado utilizando o comando:

java -version

Na pasta principal do projeto, compile os arquivos Java:

javac -d bin src/original/EstoqueArquivo.java src/revisado/EstoqueArquivo.java src/testes/TesteEstoqueArquivo.java

Execute a classe de testes:

java -cp bin testes.TesteEstoqueArquivo

# Execução dos Testes

Ao executar a classe TesteEstoqueArquivo, o programa prepara automaticamente o arquivo estoque.csv com dados de exemplo e realiza cinco testes para verificar:

Consulta de produto existente;

Registro de saída válida;

Tentativa de saída maior que o estoque disponível;

Consulta de produto inexistente;

Consulta da última movimentação registrada.

Os resultados são apresentados no terminal, indicando se cada teste foi aprovado ou reprovado.

# 12. Conclusão

O desenvolvimento do projeto Controle de Estoque permitiu aplicar conhecimentos de programação Java e boas práticas de desenvolvimento de software.

Durante a atividade, foram realizadas melhorias no código por meio da refatoração, organização dos métodos, validação de informações e tratamento de exceções.

Também foram desenvolvidos testes para verificar o funcionamento das principais operações do sistema, permitindo identificar se os resultados obtidos estavam de acordo com os resultados esperados.

Com isso, foi possível compreender a importância da refatoração e dos testes para melhorar a qualidade, a organização e a manutenção de um software.

# Referências
- Códigos-fonte original e refatorado desenvolvidos durante a atividade.
- Material didático disponibilizado pelo professor na disciplina.
- Draw.io. Ferramenta utilizada para elaboração dos diagramas de fluxo de controle: https://www.drawio.com/

# Uso de Inteligência Artificial 

A Inteligência Artificial foi utilizada como ferramenta de apoio durante o desenvolvimento do projeto, principalmente para auxiliar na compreensão do código Java original e na realização da refatoração da classe EstoqueArquivo.

A IA foi utilizada para:
- Análise do código: ajudar a identificar possíveis erros, problemas de organização e pontos que poderiam ser melhorados.
- Refatoração: auxiliar na melhoria da estrutura do código, incluindo o tratamento de exceções, validações e fechamento adequado dos arquivos.
- Documentação: ajudar na elaboração e organização do arquivo README.md, explicando as funcionalidades e os objetivos do projeto.
- Testes: auxiliar na elaboração de cenários de teste para verificar o funcionamento dos métodos.
- Diagramas: apoiar a compreensão do fluxo de execução dos métodos para a criação dos diagramas no Draw.io.
A utilização da IA teve como objetivo facilitar o desenvolvimento, esclarecer dúvidas e apoiar o aprendizado dos conceitos trabalhados na atividade. Todo o conteúdo gerado foi analisado e adaptado conforme as necessidades do projeto, servindo como apoio, e não como substituição do aprendizado e da participação do aluno.
