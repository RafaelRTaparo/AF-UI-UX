package testes;

// Importação das classes necessárias para manipular arquivos
// Ao trocar "import revisado.EstoqueArquivo;", por "import original.EstoqueArquivo;" é possível realizar o teste no código original
import java.io.FileWriter;
import java.io.IOException;
import revisado.EstoqueArquivo;

public class TesteEstoqueArquivo {

    // Método principal responsável por executar os testes
    public static void main(String[] args) {

        // Cria um objeto da classe EstoqueArquivo
        EstoqueArquivo estoque = new EstoqueArquivo();

        // Prepara o arquivo CSV com os produtos e suas quantidades
        prepararArquivoEstoque();

        // Exibe o título dos testes no console
        System.out.println("=== TESTES DO ESTOQUE ===");

        // Teste 1: Consultar produto existente
        // Consulta a quantidade do produto com código 001
        int quantidade = estoque.consultarQuantidade("001");

        // Exibe o resultado esperado e o resultado obtido
        System.out.println("\nTeste 1 - Consultar quantidade:");
        System.out.println("Esperado: 50");
        System.out.println("Obtido: " + quantidade);

        // Verifica se a quantidade encontrada é igual a 50
        // Se for igual, o teste é aprovado
        System.out.println(quantidade == 50 ? "APROVADO" : "REPROVADO");


        // Teste 2: Registrar saída válida
        // Tenta registrar a saída de 10 unidades do produto 001
        boolean saida = estoque.registrarSaida("001", 10);

        // Exibe o resultado esperado e o resultado obtido
        System.out.println("\nTeste 2 - Registrar saída válida:");
        System.out.println("Esperado: true");
        System.out.println("Obtido: " + saida);

        // Verifica se a saída foi registrada com sucesso
        System.out.println(saida ? "APROVADO" : "REPROVADO");


        // Teste 3: Registrar saída maior que o estoque
        // Tenta retirar 100 unidades de um produto que possui apenas 50
        boolean saidaInvalida = estoque.registrarSaida("001", 100);

        // Exibe o resultado esperado e o resultado obtido
        System.out.println("\nTeste 3 - Saída maior que o estoque:");
        System.out.println("Esperado: false");
        System.out.println("Obtido: " + saidaInvalida);

        // Verifica se o sistema impediu a saída inválida
        System.out.println(!saidaInvalida ? "APROVADO" : "REPROVADO");


        // Teste 4: Consultar produto inexistente
        // Tenta consultar um produto com código 999, que não existe no arquivo
        int inexistente = estoque.consultarQuantidade("999");

        // Exibe o resultado esperado e o resultado obtido
        System.out.println("\nTeste 4 - Produto inexistente:");
        System.out.println("Esperado: 0");
        System.out.println("Obtido: " + inexistente);

        // Verifica se o sistema retornou zero para o produto inexistente
        System.out.println(inexistente == 0 ? "APROVADO" : "REPROVADO");


        // Teste 5: Consultar última movimentação
        // Obtém o código do último produto movimentado
        String ultima = estoque.getUltimaMovimentacao();

        // Exibe o resultado esperado e o resultado obtido
        System.out.println("\nTeste 5 - Última movimentação:");
        System.out.println("Esperado: 001");
        System.out.println("Obtido: " + ultima);

        // Verifica se o código da última movimentação é 001
        System.out.println("001".equals(ultima) ? "APROVADO" : "REPROVADO");
    }

    // Método responsável por preparar o arquivo de estoque
    private static void prepararArquivoEstoque() {

        // Cria ou sobrescreve o arquivo estoque.csv
        try (FileWriter arquivo = new FileWriter("estoque.csv")) {

            // Insere os produtos e suas respectivas quantidades
            // Cada informação é separada por ponto e vírgula
            arquivo.write("001;50\n");
            arquivo.write("002;30\n");
            arquivo.write("003;100\n");

        // Trata possíveis erros durante a criação ou escrita do arquivo
        } catch (IOException e) {

            // Exibe uma mensagem caso ocorra algum problema
            System.out.println("Erro ao preparar arquivo: " + e.getMessage());
        }
    }
}