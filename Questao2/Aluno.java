package Questao2;

public class Aluno implements IAluno{
    private String nome;
    private Integer semestre;
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public Integer getSemestre() {
        return semestre;
    }
    public void setSemestre(Integer semestre) {
        this.semestre = semestre;
    }
    public Aluno(String nome, Integer semestre) {
        this.nome = nome;
        this.semestre = semestre;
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
