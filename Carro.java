public class Carro extends VeiculoTerrestre {
    private int qtdPortas;
    private String porte;
    private String tipoCarroceria;

    public Carro(String placa, String marca, String modelo, int ano, double valorComercial, int qtdPortas, String porte, String tipoCarroceria) {
        super(placa, marca, modelo, ano, valorComercial);
        this.qtdPortas = qtdPortas;
        this.porte = porte;
        this.tipoCarroceria = tipoCarroceria;
    }

    @Override
    public void realizarVistoriaGases() {
        System.out.println("[Vistoria] Analisando emissão de CO2 do Carro " + getModelo() + " (Porte: " + porte + ")...");
        System.out.println("Emissões dentro dos padrões urbanos.");
    }

    @Override
    public boolean emitirLaudoSeguranca() {
        return true;
    }

    @Override
    public void exibirFichaTecnica() {
        System.out.println("\n--- Ficha Técnica: Carro de Passeio ---");
        System.out.println("Placa: " + getPlaca() + " | Modelo: " + getModelo() + " | Porte: " + porte);
        System.out.println("Portas: " + qtdPortas + " | Carroceria: " + tipoCarroceria + " | Preço: R$" + getValorComercial());
    }
}