package Questao5;

public class ContaBancaria implements IContaBancaria{
    private Integer conta;
    private Integer digConta;
    private Integer agencia;
    private Integer numAgencia;
    private String banco;
    private String titular;
    public Integer getConta() {
        return conta;
    }
    public void setConta(Integer conta) {
        this.conta = conta;
    }
    public Integer getDigConta() {
        return digConta;
    }
    public void setDigConta(Integer digConta) {
        this.digConta = digConta;
    }
    public Integer getAgencia() {
        return agencia;
    }
    public void setAgencia(Integer agencia) {
        this.agencia = agencia;
    }
    public Integer getNumAgencia() {
        return numAgencia;
    }
    public void setNumAgencia(Integer numAgencia) {
        this.numAgencia = numAgencia;
    }
    public String getBanco() {
        return banco;
    }
    public void setBanco(String banco) {
        this.banco = banco;
    }
    public String getTitular() {
        return titular;
    }
    public void setTitular(String titular) {
        this.titular = titular;
    }
    public ContaBancaria(Integer conta, Integer digConta, Integer agencia, Integer numAgencia, String banco,
            String titular) {
        this.conta = conta;
        this.digConta = digConta;
        this.agencia = agencia;
        this.numAgencia = numAgencia;
        this.banco = banco;
        this.titular = titular;
    }
    @Override
    public void VisualizarSaldo() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'VisualizarSaldo'");
    }
    @Override
    public void Depositar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'Depositar'");
    }
    @Override
    public void Sacar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'Sacar'");
    }
    @Override
    public void Atualizar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'Atualizar'");
    }


}
