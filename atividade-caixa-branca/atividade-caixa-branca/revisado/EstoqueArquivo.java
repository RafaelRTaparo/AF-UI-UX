package revisado;

// Importação das classes necessárias para manipular arquivos
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class EstoqueArquivo {

    // Nome do arquivo que armazena as quantidades dos produtos
    private static final String ARQUIVO_ESTOQUE = "estoque.csv";

    // Nome do arquivo que registra as movimentações do estoque
    private static final String ARQUIVO_MOVIMENTACOES = "movimentacoes.txt";

    // Armazena o código do último produto movimentado
    private String ultimaMovimentacao = "";

    // Método responsável por consultar a quantidade de um produto
    public int consultarQuantidade(String codigo) {

        // Inicializa a quantidade como zero
        int quantidade = 0;

        // Abre o arquivo de estoque para leitura
        // O try-with-resources fecha o arquivo automaticamente
        try (BufferedReader leitor = new BufferedReader(
                new FileReader(ARQUIVO_ESTOQUE))) {

            String linha;

            // Percorre todas as linhas do arquivo
            while ((linha = leitor.readLine()) != null) {

                // Separa os dados utilizando o ponto e vírgula
                // Exemplo: 001;50
                String[] colunas = linha.split(";");

                // Verifica se existem pelo menos duas informações
                // e se o código do produto corresponde ao informado
                if (colunas.length >= 2 && colunas[0].equals(codigo)) {

                    // Converte a quantidade de texto para número inteiro
                    quantidade = Integer.parseInt(colunas[1]);

                    // Interrompe a busca após encontrar o produto
                    break;
                }
            }

        // Trata erros relacionados à leitura do arquivo
        } catch (IOException e) {
            System.out.println("Erro ao consultar estoque: " + e.getMessage());

        // Trata erros quando a quantidade não é um número válido
        } catch (NumberFormatException e) {
            System.out.println("Quantidade inválida no arquivo.");
        }

        // Retorna a quantidade encontrada
        // Se o produto não existir, retorna zero
        return quantidade;
    }

    // Método responsável por registrar a saída de produtos do estoque
    public boolean registrarSaida(String codigo, int quantidade) {

        // Verifica se o código é nulo, vazio ou se a quantidade é inválida
        if (codigo == null || codigo.trim().isEmpty() || quantidade <= 0) {
            return false;
        }

        // Consulta a quantidade disponível do produto
        int disponivel = consultarQuantidade(codigo);

        // Verifica se existe quantidade suficiente para realizar a saída
        if (quantidade > disponivel) {
            return false;
        }

        // Abre o arquivo de movimentações no modo de adição
        // O true permite adicionar registros sem apagar os anteriores
        try (FileWriter escrita = new FileWriter(
                ARQUIVO_MOVIMENTACOES, true)) {

            // Registra o código do produto e a quantidade retirada
            escrita.write(codigo + ";" + quantidade + "\n");

            // Atualiza o código da última movimentação realizada
            ultimaMovimentacao = codigo;

            // Retorna true indicando que o registro foi realizado
            return true;

        // Trata possíveis erros durante a gravação do arquivo
        } catch (IOException e) {
            System.out.println("Erro ao registrar movimentação: " + e.getMessage());

            // Retorna false caso ocorra algum erro
            return false;
        }
    }

    // Método que retorna o código do último produto movimentado
    public String getUltimaMovimentacao() {

        // Devolve o valor armazenado na variável ultimaMovimentacao
        return ultimaMovimentacao;
    }
}