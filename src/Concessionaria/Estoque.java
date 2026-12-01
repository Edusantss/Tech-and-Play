package Concessionaria;

import java.util.ArrayList;

public class Estoque {
    private ArrayList<Veiculo> veiculos;
    public Estoque() {
        veiculos = new ArrayList<>();
    }

    public void setVeiculos(ArrayList<Veiculo> veiculos) {
        this.veiculos = veiculos;
    }
    public void adiconarVeiculo(Veiculo veiculo) {
        veiculos.add(veiculo);
    }
    public void removerVeiculo(Veiculo veiculo) {
        veiculos.remove(veiculo);
    }
    public  ArrayList<Veiculo> listarVeiculos() {
        return veiculos;
    }
    public Veiculo buscarVeiculo(int indice) {
        return veiculos.get(indice);
    }
    public boolean veiculoDisponivel(Veiculo veiculo) {
        return veiculo.getStatus().equalsIgnoreCase("Disponivel");
    }
    public int contarVeiculos() {
        return veiculos.size();
    }
    public ArrayList<Veiculo> listarVeiculosDisponiveis() {
        ArrayList<Veiculo> disponiveis = new ArrayList<>();
        for (Veiculo veiculo : veiculos) {
            if (veiculoDisponivel(veiculo)) {
                disponiveis.add(veiculo );
            }
        }
        return disponiveis;
    }
    public Veiculo buscarPorModelo(String modelo) {
        for (Veiculo veiculo : veiculos) {
            if (veiculo.getModelo().equalsIgnoreCase(modelo)) {
                return veiculo;
            }
        }
        return null;
    }
    public boolean marcarComoVendido(String modelo) {
        Veiculo veiculo = buscarPorModelo(modelo);

        if (veiculo != null && veiculoDisponivel(veiculo)) {
            veiculo.setStatus("Vendido");
            return true;
        }
        return false;
    }
    public int contarVeiculosDisponiveis() {
        int quantidade = 0;

        for (Veiculo veiculo : veiculos) {
            if ( veiculoDisponivel(veiculo)) {
                quantidade++;
            }
        }
        return  quantidade;
    }
}
