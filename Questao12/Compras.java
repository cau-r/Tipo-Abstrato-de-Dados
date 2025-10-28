package Questao12;

import java.sql.Date;
import java.util.List;

public class Compras implements ICompras{
    private Date dataCompra;
    private List<List> itensComprados;
    private Double valorTotal;
    public Date getDataCompra() {
        return dataCompra;
    }
    public void setDataCompra(Date dataCompra) {
        this.dataCompra = dataCompra;
    }
    public List<List> getItensComprados() {
        return itensComprados;
    }
    public void setItensComprados(List<List> itensComprados) {
        this.itensComprados = itensComprados;
    }
    public Double getValorTotal() {
        return valorTotal;
    }
    public void setValorTotal(Double valorTotal) {
        this.valorTotal = valorTotal;
    }
    public Compras(Date dataCompra, List<List> itensComprados, Double valorTotal) {
        this.dataCompra = dataCompra;
        this.itensComprados = itensComprados;
        this.valorTotal = valorTotal;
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
    public void Listar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'Remover'");
    }

}
