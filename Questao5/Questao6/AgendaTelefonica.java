package Questao5.Questao6;

import java.sql.Date;

public class AgendaTelefonica implements IAgendaTelefonica{
    private String pessoa;
    private String ddd;
    private String numero;
    private Date dataCadastro;
    public String getPessoa() {
        return pessoa;
    }
    public void setPessoa(String pessoa) {
        this.pessoa = pessoa;
    }
    public String getDdd() {
        return ddd;
    }
    public void setDdd(String ddd) {
        this.ddd = ddd;
    }
    public String getNumero() {
        return numero;
    }
    public void setNumero(String numero) {
        this.numero = numero;
    }
    public Date getDataCadastro() {
        return dataCadastro;
    }
    public void setDataCadastro(Date dataCadastro) {
        this.dataCadastro = dataCadastro;
    }
    public AgendaTelefonica(String pessoa, String ddd, String numero, Date dataCadastro) {
        this.pessoa = pessoa;
        this.ddd = ddd;
        this.numero = numero;
        this.dataCadastro = dataCadastro;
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
