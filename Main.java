import java.util.List;
import java.util.Scanner;


public class Main {

    private static final Biblioteca biblioteca = new Biblioteca();
    private static final Scanner scan = new Scanner(System.in);

    public static void main(String[] args) {

        String menu = """
                === Sistema Biblioteca ===
                Escolha uma das opções abaixo:
                1 - Adicionar Livro
                2 - Listar Acervo
                3 - Pesquisar Livro
                4 - Remover Livro
                5 - Atualizar Livro
                6 - Contagem de Livros
                7 - Pesquisar por Ano (intervalo)
                8 - Livro mais antigo / mais novo
                0 - Sair
                """;

        int opcao;

        do {
            System.out.println(menu);
            opcao = Input.scanInt("Digite sua escolha: ", scan);
            switch (opcao) {
                case 1 -> { cadastrarLivro(); pause(); }
                case 2 -> { listarAcervo(); pause(); }
                case 3 -> { pesquisarLivro(); pause(); }
                case 4 -> { removerLivro(); pause(); }
                case 5 -> { atualizarLivro(); pause(); }
                case 6 -> { System.out.println("Total de livros: " + biblioteca.contar()); pause(); }
                case 7 -> { pesquisarPorAno(); pause(); }
                case 8 -> { mostrarMaisAntigoENovo(); pause(); }
                case 0 -> System.out.println("Volte Sempre!!!");
                default -> System.out.println("Opção Inválida!");
            }
        } while (opcao != 0);
    }


    private static void cadastrarLivro() {
        String tipo = Input.scanString("Deseja cadastrar livro (F)ísico ou (D)igital? ", scan);
        boolean fisico = tipo.trim().equalsIgnoreCase("F");

 
        String titulo = Input.scanString("Digite o Título: ", scan);
        String autor = Input.scanString("Digite o Autor: ", scan);
        int anoPublicacao = Input.scanInt("Digite o ano de publicação: ", scan);
        int numeroPaginas = Input.scanInt("Digite o número de páginas: ", scan);

        Livro livro = fisico
                ? new LivroFisico(titulo, autor, anoPublicacao, numeroPaginas)
                : new LivroDigital(titulo, autor, anoPublicacao, numeroPaginas);

        try {
            biblioteca.adicionar(livro);
            System.out.println("Livro adicionado com sucesso.");
        } catch (Exception e) {
            System.out.println("Erro ao adicionar livro: " + e.getMessage());
        }
    }

    private static void listarAcervo() {
        List<Livro> acervo = biblioteca.pesquisar();
        imprimirListaComIndices(acervo);
    }

    private static void pesquisarLivro() {
        String titulo = Input.scanString("Digite o título que procura (ou parte): ", scan);
        String pesquisaAutor = Input.scanString("Deseja pesquisar também por autor? (S/N) ", scan);

        List<Livro> livros;
        if (pesquisaAutor.trim().equalsIgnoreCase("S")) {
            String autor = Input.scanString("Digite o nome do autor: ", scan);
            livros = biblioteca.pesquisar(titulo, autor);
        } else {
            livros = biblioteca.pesquisar(titulo);
        }
        imprimirListaComIndices(livros);
    }

    private static void removerLivro() {
        listarAcervo();
        if (biblioteca.contar() == 0) return;

        int indice = Input.scanInt("Digite o índice do livro a remover: ", scan);
        try {
            Livro removido = biblioteca.removerPorIndice(indice - 1); // índice exibido começa em 1
            System.out.println("Removido: " + removido);
        } catch (Exception e) {
            System.out.println("Erro ao remover: " + e.getMessage());
        }
    }

    private static void atualizarLivro() {
        listarAcervo();
        if (biblioteca.contar() == 0) return;

        int indice = Input.scanInt("Digite o índice do livro a atualizar: ", scan);
        try {
         
            String titulo = Input.scanString("Digite o novo Título: ", scan);
            String autor = Input.scanString("Digite o novo Autor: ", scan);
            int anoPublicacao = Input.scanInt("Digite o novo ano de publicação: ", scan);
            int numeroPaginas = Input.scanInt("Digite o novo número de páginas: ", scan);

  
            Livro existente = biblioteca.pesquisar().get(indice - 1);
            Livro novo = existente.getFormato().equalsIgnoreCase("Físico")
                    ? new LivroFisico(titulo, autor, anoPublicacao, numeroPaginas)
                    : new LivroDigital(titulo, autor, anoPublicacao, numeroPaginas);

            biblioteca.atualizar(indice - 1, novo);
            System.out.println("Livro atualizado com sucesso.");
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("Índice inválido.");
        } catch (Exception e) {
            System.out.println("Erro ao atualizar: " + e.getMessage());
        }
    }

    private static void pesquisarPorAno() {
        int inicio = Input.scanInt("Digite o ano inicial: ", scan);
        int fim = Input.scanInt("Digite o ano final: ", scan);
        if (inicio > fim) {
            System.out.println("Intervalo inválido: ano inicial maior que ano final.");
            return;
        }
        List<Livro> resultado = biblioteca.pesquisarPorAno(inicio, fim);
        imprimirListaComIndices(resultado);
    }

    private static void mostrarMaisAntigoENovo() {
        Livro maisAntigo = biblioteca.getMaisAntigo();
        Livro maisNovo = biblioteca.getMaisNovo();
        if (maisAntigo == null) {
            System.out.println("Acervo vazio.");
            return;
        }
        System.out.println("Livro mais antigo: " + maisAntigo);
        System.out.println("Livro mais novo  : " + maisNovo);
    }

    // Exibe a lista numerada
    private static void imprimirListaComIndices(List<Livro> lista) {
        if (lista == null || lista.isEmpty()) {
            System.out.println("Nenhum Livro Encontrado");
        } else {
            System.out.println("Livros Encontrados:");
            for (int i = 0; i < lista.size(); i++) {
                System.out.printf("%d) %s%n", i + 1, lista.get(i).toString());
            }
        }
    }

    private static void pause() {
        System.out.println("Pressione Enter para continuar...");
        scan.nextLine();
    }
}
