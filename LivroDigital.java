
public final class LivroDigital extends Livro {


    public LivroDigital() { super(); }

    public LivroDigital(String titulo, String autor, int anoPublicacao, int numeroPaginas) {
        super(titulo, autor, anoPublicacao, numeroPaginas);
    }

    @Override
    public String getFormato() {
        return "Digital";
    }

    @Override
    public String toString() {
        return String.format("%s | Formato=%s | Ano=%d | Páginas=%d | Tempo desde publicação=%d anos",
                getTitulo(), getFormato(), getAnoPublicacao(), getNumeroPaginas(), calcularTempoPublicacao());
    }
}
