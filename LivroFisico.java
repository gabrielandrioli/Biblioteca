
public final class LivroFisico extends Livro {

    public LivroFisico() { super(); }


    public LivroFisico(String titulo, String autor, int anoPublicacao, int numeroPaginas) {
        super(titulo, autor, anoPublicacao, numeroPaginas);
    }

    @Override
    public String getFormato() {
        return "Físico";
    }

  
    @Override
    public String toString() {
        return String.format("%s | Formato=%s | Ano=%d | Páginas=%d | Tempo desde publicação=%d anos",
                getTitulo(), getFormato(), getAnoPublicacao(), getNumeroPaginas(), calcularTempoPublicacao());
    }
}
