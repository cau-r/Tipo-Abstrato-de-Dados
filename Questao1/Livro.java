package Questao1;

public class Livro implements ILivro {
    private String titulo;
    public String editora;
    public Integer anoPublicacao;

    public Livro(String titulo, String editora, Integer anoPublicacao) {
        this.titulo = titulo;
        this.editora = editora;
        this.anoPublicacao = anoPublicacao;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getEditora() {
        return editora;
    }

    public void setEditora(String editora) {
        this.editora = editora;
    }

    public Integer getAnoPublicacao() {
        return anoPublicacao;
    }

    public void setAnoPublicacao(Integer anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }

    @Override
    public void Adicionar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'Adicionar'");
    }

    @Override
    public void Remover() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'Remover'");
    }

    @Override
    public void Alterar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'Alterar'");
    }

    @Override
    public void Listar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'Listar'");
    }

}
