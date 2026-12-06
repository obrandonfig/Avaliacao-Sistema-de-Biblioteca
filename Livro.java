class Livro {

    private String titulo;
    private String autor;
    private boolean disponivel;

    public Livro(String titulo, String autor) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("O título do livro é obrigatório.");
        }
        if (autor == null || autor.trim().isEmpty()) {
            throw new IllegalArgumentException("O autor do livro é obrigatório.");
        }
        this.titulo = titulo.trim();
        this.autor = autor.trim();
        this.disponivel = true;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public String getSituacao() {
        return disponivel ? "Disponível" : "Emprestado";
    }

    public void emprestar() {
        if (!disponivel) {
            throw new IllegalStateException(
                "O livro \"" + titulo + "\" já está emprestado.");
        }
        disponivel = false;
    }

    public void devolver() {
        if (disponivel) {
            throw new IllegalStateException(
                "O livro \"" + titulo + "\" já está disponível, não há devolução a registrar.");
        }
        disponivel = true;
    }

    @Override
    public String toString() {
        return titulo + " - " + autor + " [" + getSituacao() + "]";
    }
}
