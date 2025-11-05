import com.google.gson.Gson;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner leitura = new Scanner(System.in);
        ConsultaApi consulta = new ConsultaApi();
        Gson gson = new Gson();
        String minhaChaveApi = "8af76e37cdc33d3e7090e38b";

        int opcao = 0;
        String menu = """
                *************************************************
                Bem vindo ao Conversor de Moedas!
                
                Escolha uma das opcoes para converter sua moeda:
                
                1) Dolar (USD) = Reais (R$)
                2) Reais (R$) = Dólar (USD)
                3) Sair
                
                Digite a opção desejada:
                *************************************************
                """;

        while (opcao != 3) {
            System.out.println(menu);

            try {
                opcao = leitura.nextInt();

                if (opcao == 3) {
                    System.out.println("Programa finalizado.");
                    break;
                }

                String moedaOrigem = "";
                String moedaDestino = "";
                String simboloOrigem = "";
                String simboloDestino = "";

                switch (opcao) {
                    case 1:
                        moedaOrigem = "USD";
                        moedaDestino = "BRL";
                        simboloOrigem = "$";
                        simboloDestino = "R$";
                        break;
                    case 2:
                        moedaOrigem = "BRL";
                        moedaDestino = "USD";
                        simboloOrigem = "R$";
                        simboloDestino = "$";
                        break;


                    default:
                        System.out.println("Error, opcao invalida! Por favor, escolha um número de 1 a 3.");
                        continue;
                }

                System.out.println("Digite o valor que deseja converter (" + moedaOrigem + "):");
                double valorUsuario = leitura.nextDouble();

                String jsonResposta = consulta.buscaParDeMoedas(minhaChaveApi, moedaOrigem, moedaDestino);

                TaxaDeCambio taxa = gson.fromJson(jsonResposta, TaxaDeCambio.class);

                double taxaDeConversao = taxa.conversion_rate();

                double valorConvertido = valorUsuario * taxaDeConversao;

                System.out.println("-------------------------------------------------");
                System.out.printf("Valor de %s %.2f (%s) equivale a %s %.2f (%s)\n",
                        simboloOrigem, valorUsuario, moedaOrigem,
                        simboloDestino, valorConvertido, moedaDestino);
                System.out.println("-------------------------------------------------");
                System.out.println("Pressione Enter para continuar...");
                leitura.nextLine();
                leitura.nextLine();

            } catch (InputMismatchException e) {
                System.out.println("Erro: Entrada invalida. Por favor, digite apenas números.");
                leitura.next();
            } catch (Exception e) {
                System.out.println("Ocorreu um erro: " + e.getMessage());
            }
        }
    }
}