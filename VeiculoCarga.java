public abstract class VeiculoCarga extends VeiculoTerrestre {
    private double capacidadeCargaToneladas;

    public VeiculoCarga(String placa, String marca, String modelo, int ano, double valorComercial, double capacidadeCargaToneladas) {
        super(placa, marca, modelo, ano, valorComercial);
        this.capacidadeCargaToneladas = capacidadeCargaToneladas;
    }

    public double getCapacidadeCargaToneladas() { return capacidadeCargaToneladas; }
}