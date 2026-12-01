package Concessionaria;

public class Veiculo {
    private String modelo;
    private String fabricante;
    private int anoFabricacao;
    private String tipo;
    private String status;
    private boolean centralMultimidia;
    private boolean conectividadeBluetooth;
    private boolean entretenimento;

    public Veiculo(String modelo, String fabricante, int anoFabricacao, String tipo, String status, boolean centralMultimidia, boolean conectividadeBluetooth, boolean entretenimento) {
        this.modelo = modelo;
        this.fabricante = fabricante;
        this.anoFabricacao = anoFabricacao;
        this.tipo = tipo;
        this.status = status;
        this.centralMultimidia = centralMultimidia;
        this.conectividadeBluetooth = conectividadeBluetooth;
        this.entretenimento = entretenimento;
    }

    public Veiculo() {
    }

    public String getModelo() {
        return modelo;
    }
    public String getFabricante(){
        return fabricante;
    }
    public int getAnoFabricacao() {
        return anoFabricacao;
    }
    public String getTipo() {
        return tipo;
    }
    public String getStatus() {
        return status;
    }
    public boolean isCentralMultimidia() {
        return centralMultimidia;
    }
    public boolean isConectividadeBluetooth() {
        return conectividadeBluetooth;
    }
    public boolean isEntretenimento() {
        return entretenimento;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    public void setFabricante(String fabricante) {
        this.fabricante = fabricante;
    }
    public void setAnoFabricacao(int anoFabricacao) {
        this.anoFabricacao = anoFabricacao;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public void setCentralMultimidia(boolean centralMultimidia){
        this.centralMultimidia = centralMultimidia;
    }
    public void setConectividadeBluetooth(boolean conectividadeBluetooth) {
        this.conectividadeBluetooth = conectividadeBluetooth;
    }
    public void setEntretenimento(boolean entretenimento) {
        this.entretenimento = entretenimento;
    }
    public  String exibirDetalhes () {
        return  "Modelo: " + modelo
                + "\nFabricante: " + fabricante
                + "\nAno: " + anoFabricacao
                + "\nTipo: " + tipo
                + "\nStatus: " + status;

    }
}