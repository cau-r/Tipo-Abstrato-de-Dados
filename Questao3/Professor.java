package Questao3;

public class Professor implements IProfessor{
    private String nome;
    private Integer codDisciplina;
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public Integer getCodDisciplina() {
        return codDisciplina;
    }
    public void setCodDisciplina(Integer codDisciplina) {
        this.codDisciplina = codDisciplina;
    }
    public Professor(String nome, Integer codDisciplina) {
        this.nome = nome;
        this.codDisciplina = codDisciplina;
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
