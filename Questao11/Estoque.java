package Questao11;

public class Estoque implements IEstoque{
    private String nome;
    private Integer codigo;
    private Double quantAtual;
    private Double precoUnitario;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getCodigo() {
        return codigo;
    }

    public void setCodigo(Integer codigo) {
        this.codigo = codigo;
    }

    public Double getQuantAtual() {
        return quantAtual;
    }

    public void setQuantAtual(Double quantAtual) {
        this.quantAtual = quantAtual;
    }

    public Double getPrecoUnitario() {
        return precoUnitario;
    }

    public void setPrecoUnitario(Double precoUnitario) {
        this.precoUnitario = precoUnitario;
    }

    public Estoque(String nome, Integer codigo, Double quantAtual, Double precoUnitario) {
        this.nome = nome;
        this.codigo = codigo;
        this.quantAtual = quantAtual;
        this.precoUnitario = precoUnitario;
    }

    @Override
    public void Adicionar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'Adicionar'");
    }

    @Override
    public void Excluir() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'Excluir'");
    }

    @Override
    public void Atualizar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'Atualizar'");
    }

    @Override
    public void Remover() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'Remover'");
    }

}
