public class Motocicleta extends VeiculoTerrestre {
    private int cilindradas;
    private String tipoPartida;

    public Motocicleta(String placa, String marca, String modelo, int ano, double valorComercial, int cilindradas, String tipoPartida) {
        super(placa, marca, modelo, ano, valorComercial);
        this.cilindradas = cilindradas;
        this.tipoPartida = tipoPartida;
    }

    @Override
    public void realizarVistoriaGases() {
        System.out.println("[Vistoria] Teste de ruído e gases para motocicleta de " + cilindradas + " cilindradas...");
        System.out.println("Escape esportivo/original em conformidade com as normas.");
    }

    @Override
    public boolean emitirLaudoSeguranca() {
        return true;
    }

    @Override
    public void exibirFichaTecnica() {
        System.out.println("\n--- Ficha Técnica: Motocicleta ---");
        System.out.println("Placa: " + getPlaca() + " | Modelo: " + getModelo() + " (" + cilindradas + "cc)");
        System.out.println("Partida: " + tipoPartida + " | Valor: R$" + getValorComercial());
    }
}