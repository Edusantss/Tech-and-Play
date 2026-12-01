package Concessionaria;

public class Venda {
    private Veiculo veiculo;
    private  Cliente cliente;
    private String dataVenda;
    private double valorVenda;
    private String formaPagamento;
    private int numeroVenda;
    private String statusPagamento;

    public Venda(Veiculo veiculo, Cliente cliente, String dataVenda, double valorVenda, String formaPagamento, int numeroVenda, String statusPagamento) {
        this.veiculo = veiculo;
        this.cliente = cliente;
        this.dataVenda = dataVenda;
        this.valorVenda = valorVenda;
        this.formaPagamento = formaPagamento;
        this.numeroVenda = numeroVenda;
        this. statusPagamento = statusPagamento;
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public String getDataVenda() {
        return dataVenda;
    }

    public double getValorVenda() {
        return valorVenda;
    }

    public String getFormaPagamento() {
        return formaPagamento;
    }

    public int getNumeroVenda() {
        return numeroVenda;
    }

    public String getStatusPagamento() {
        return statusPagamento;
    }

    public void setVeiculo(Veiculo veiculo) {
        this.veiculo = veiculo;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public void setDataVenda(String dataVenda) {
        this.dataVenda = dataVenda;
    }

    public void setValorVenda(double valorVenda) {
        this.valorVenda = valorVenda;
    }

    public void setFormaPagamento(String formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    public void setNumeroVenda(int numeroVenda) {
        this.numeroVenda = numeroVenda;
    }

    public void setStatusPagamento(String statusPagamento) {
        this.statusPagamento = statusPagamento;
    }
}