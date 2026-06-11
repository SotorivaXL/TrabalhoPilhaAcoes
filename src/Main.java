import java.util.Scanner;

public class Main {
    private static final int CAPACIDADE_PILHA = 5;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PilhaAcoes pilhaAcoes = new PilhaAcoes(CAPACIDADE_PILHA);
        int opcao;

        do {
            exibirMenu(pilhaAcoes);
            opcao = lerOpcao(scanner);

            switch (opcao) {
                case 1:
                    inserirAcao(scanner, pilhaAcoes);
                    break;
                case 2:
                    desfazerUltimaAcao(pilhaAcoes);
                    break;
                case 3:
                    listarAcoes(pilhaAcoes);
                    break;
                case 4:
                    System.out.println("Encerrando o sistema.");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 4);

        scanner.close();
    }

    private static void exibirMenu(PilhaAcoes pilhaAcoes) {
        System.out.println();
        System.out.println("=== SISTEMA DE CONTROLE DE AÇÕES ===");
        System.out.println("1 - Inserir uma ação");
        System.out.println("2 - Desfazer a última ação");
        System.out.println("3 - Listar ações disponíveis para desfazer");
        System.out.println("4 - Sair");
        System.out.print("Escolha uma opcão: ");
    }

    private static int lerOpcao(Scanner scanner) {
        String entrada = scanner.nextLine();

        try {
            return Integer.parseInt(entrada);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void inserirAcao(Scanner scanner, PilhaAcoes pilhaAcoes) {
        if (pilhaAcoes.estaCheia()) {
            System.out.println("Não foi possivel inserir a ação: a estrutura está cheia.");
            return;
        }

        System.out.print("Digite a descrição da ação: ");
        String descricao = scanner.nextLine().trim();

        if (descricao.isEmpty()) {
            System.out.println("A descrição da ação não pode ficar vazia.");
            return;
        }

        boolean inseriu = pilhaAcoes.inserir(new Acao(descricao));

        if (inseriu) {
            System.out.println("Ação registrada com sucesso.");
        } else {
            System.out.println("Não foi possível inserir a ação: a estrutura está cheia.");
        }
    }

    private static void desfazerUltimaAcao(PilhaAcoes pilhaAcoes) {
        Acao acaoDesfeita = pilhaAcoes.desfazer();

        if (acaoDesfeita == null) {
            System.out.println("Não há ações para desfazer.");
            return;
        }

        System.out.println("Última ação desfeita: " + acaoDesfeita.getDescricao());
    }

    private static void listarAcoes(PilhaAcoes pilhaAcoes) {
        System.out.println(pilhaAcoes.listarAcoesParaDesfazer());
    }
}
