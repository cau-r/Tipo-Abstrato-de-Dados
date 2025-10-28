package Questao9;

public class Pedidos implements IPedido{

    private String nome;
    private String itemPedido;
    private Double quantidade;
    private Double valorTotal;
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getItemPedido() {
        return itemPedido;
    }
    public void setItemPedido(String itemPedido) {
        this.itemPedido = itemPedido;
    }
    public Double getQuantidade() {
        return quantidade;
    }
    public void setQuantidade(Double quantidade) {
        this.quantidade = quantidade;
    }
    public Double getValorTotal() {
        return valorTotal;
    }
    public void setValorTotal(Double valorTotal) {
        this.valorTotal = valorTotal;
    }
    public Pedidos(String nome, String itemPedido, Double quantidade, Double valorTotal) {
        this.nome = nome;
        this.itemPedido = itemPedido;
        this.quantidade = quantidade;
        this.valorTotal = valorTotal;
    }
    @Override
    public void FazerPedido() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'FazerPedido'");
    }
    @Override
    public void ExcluirPedido() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'ExcluirPedido'");
    }
    @Override
    public void AtualizarPedido() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'AtualizarPedido'");
    }
    @Override
    public void ListarItens() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'ListarItens'");
    }

}
