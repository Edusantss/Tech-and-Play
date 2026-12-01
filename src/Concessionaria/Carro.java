package Concessionaria;

public class Carro extends Veiculo{
    private int quantidadePortas;
    private String tipoCombustivel;

    public Carro(String modelo, String fabricante, int anoFabricacao, String tipo, String status, boolean centralMultimidia, boolean conectividadeBluetooth, boolean entretenimento, int quantidadePortas, String tipoCombustivel) {

        super(modelo, fabricante, anoFabricacao, tipo, status, centralMultimidia, conectividadeBluetooth, entretenimento);

        this.quantidadePortas = quantidadePortas;
        this.tipoCombustivel = tipoCombustivel;

    }
    public int getQuantidadePortas() {
        return quantidadePortas;
    }

    public void setQuantidadePortas(int quantidadePortas) {
        this.quantidadePortas = quantidadePortas;
    }

    public String getTipoCombustivel() {
        return tipoCombustivel;
    }

    public void setTipoCombustivel(String tipoCombustivel) {
        this.tipoCombustivel = tipoCombustivel;
    }
    @Override
    public String exibirDetalhes() {
        return  super.exibirDetalhes()
                + "\nQuantidade de portas: " + quantidadePortas
                + "\nTipo de combustivel: " + tipoCombustivel;
    }
}
