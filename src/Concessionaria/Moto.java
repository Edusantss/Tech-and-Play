package Concessionaria;

public class Moto extends Veiculo {
    private int cilindradas;
    private String categoria;
    private boolean painelDigital;
    private boolean partidaEletrica;
    private boolean abs;
    private boolean controleDeTracao;

    public Moto(String modelo, String fabricante, int anoFabricacao, String tipo, String status, boolean centralMultimidia, boolean conectividadeBluetooth, boolean entretenimento, int cilindradas, String categoria, boolean painelDigital, boolean partidaEletrica, boolean abs, boolean controleDeTracao) {

        super(modelo, fabricante, anoFabricacao, tipo, status, centralMultimidia, conectividadeBluetooth, entretenimento);

        this.cilindradas = cilindradas;
        this.categoria = categoria;
        this.painelDigital = painelDigital;
        this.partidaEletrica = partidaEletrica;
        this.abs = abs;
        this.controleDeTracao = controleDeTracao;
    }

    public int getCilindradas() {
        return cilindradas;
    }

    public String getCategoria() {
        return categoria;
    }

    public boolean isPainelDigital() {
        return painelDigital;
    }

    public boolean isPartidaEletrica() {
        return partidaEletrica;
    }

    public boolean isAbs() {
        return abs;
    }

    public boolean isControleDeTracao() {
        return controleDeTracao;
    }

    public void setCilindradas(int cilindradas) {
        this.cilindradas = cilindradas;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public void setPainelDigital(boolean painelDigital) {
        this.painelDigital = painelDigital;
    }

    public void setPartidaEletrica(boolean partidaEletrica) {
        this.partidaEletrica = partidaEletrica;
    }

    public void setAbs(boolean abs) {
        this.abs = abs;
    }

    public void setControleDeTracao(boolean controleDeTracao) {
        this.controleDeTracao = controleDeTracao;
    }
@Override
    public String exibirDetalhes() {
        return  super.exibirDetalhes()
                + "\nCilindradas: " + cilindradas
                + "\nCategoria: " + categoria
                + "\nPainel digital: " + painelDigital
                + "\n Partida eletrica: " + partidaEletrica
                + "\nABS: " + abs
                + "\nControle de tracao " + controleDeTracao;
}
}


