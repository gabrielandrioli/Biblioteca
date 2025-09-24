import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;


public class Biblioteca {

    public static final int ANO_PUBLICACAO_MINIMO = 1900;

    private final List<Livro> acervo;

    public Biblioteca() {
        this.acervo = new ArrayList<>();
    }

    public Livro adicionar(Livro livro) throws Exception {
        validarLivroParaCadastro(livro); 

        if (acervo.contains(livro)) { 
            throw new Exception("Livro duplicado: já existe um livro com mesmo título, autor e ano.");
        }

        acervo.add(livro); 
        return livro;
    }


    private void validarLivroParaCadastro(Livro livro) throws Exception {
        if (livro == null) throw new Exception("Livro não pode ser nulo");

        if (livro.getTitulo() == null || livro.getTitulo().trim().isEmpty())
            throw new Exception("Título não pode ser em branco");
        livro.setTitulo(livro.getTitulo().trim());

        if (livro.getAutor() == null || livro.getAutor().trim().isEmpty())
            throw new Exception("Autor não pode ser em branco");
        livro.setAutor(livro.getAutor().trim());

        int anoAtual = LocalDate.now().getYear();
        if (livro.getAnoPublicacao() < ANO_PUBLICACAO_MINIMO || livro.getAnoPublicacao() > anoAtual)
            throw new Exception("Ano de publicação deve estar entre " + ANO_PUBLICACAO_MINIMO + " e " + anoAtual);

        if (livro.getNumeroPaginas() <= 0)
            throw new Exception("Número de páginas deve ser maior que zero");
    }


    public void atualizar(int indice, Livro novoDados) throws Exception {
        if (indice < 0 || indice >= acervo.size())
            throw new Exception("Índice inválido");

        validarLivroParaCadastro(novoDados);

        for (int i = 0; i < acervo.size(); i++) {
            if (i == indice) continue;
            if (acervo.get(i).equals(novoDados)) {
                throw new Exception("Atualização criaria duplicidade com outro livro existente.");
            }
        }

        Livro corrente = acervo.get(indice);
        corrente.setTitulo(novoDados.getTitulo());
        corrente.setAutor(novoDados.getAutor());
        corrente.setAnoPublicacao(novoDados.getAnoPublicacao());
        corrente.setNumeroPaginas(novoDados.getNumeroPaginas());
    }


    public List<Livro> pesquisar() {
        return new ArrayList<>(acervo);
    }


    public List<Livro> pesquisar(String titulo) {
        return pesquisar(titulo, null);
    }


    public List<Livro> pesquisar(String titulo, String autor) {
        String t = titulo == null ? null : titulo.trim().toLowerCase();
        String a = autor == null ? null : autor.trim().toLowerCase();

        return acervo.stream()
                .filter(l -> (t == null || l.getTitulo().toLowerCase().contains(t)) &&
                             (a == null || l.getAutor().toLowerCase().contains(a)))
                .collect(Collectors.toList());
    }

    public List<Livro> pesquisarPorAno(int anoInicio, int anoFim) {
        return acervo.stream()
                .filter(l -> l.getAnoPublicacao() >= anoInicio && l.getAnoPublicacao() <= anoFim)
                .collect(Collectors.toList());
    }

  
    public Livro removerPorIndice(int indice) throws Exception {
        if (indice < 0 || indice >= acervo.size())
            throw new Exception("Índice inválido");
        return acervo.remove(indice);
    }

    public int contar() {
        return acervo.size();
    }

    public Livro getMaisAntigo() {
        return acervo.stream().min(Comparator.comparingInt(Livro::getAnoPublicacao)).orElse(null);
    }

    public Livro getMaisNovo() {
        return acervo.stream().max(Comparator.comparingInt(Livro::getAnoPublicacao)).orElse(null);
    }
}
