public class Caminhao extends VeiculoCarga {
    private int qtdEixos;

    public Caminhao(String placa, String marca, String modelo, int ano, double valorComercial, double capacidadeCargaToneladas, int qtdEixos) {
        super(placa, marca, modelo, ano, valorComercial, capacidadeCargaToneladas);
        this.qtdEixos = qtdEixos;
    }

    @Override
    public void realizarVistoriaGases() {
        System.out.println("[Vistoria] Teste de opacidade de fumaça preta no escapamento do Caminhão pesado...");
        System.out.println("Níveis de particulados aceitáveis.");
    }

    @Override
    public boolean emitirLaudoSeguranca() {
        return true;
    }

    @Override
    public void exibirFichaTecnica() {
        System.out.println("\n--- Ficha Técnica: Caminhão ---");
        System.out.println("Placa: " + getPlaca() + " | Modelo: " + getModelo());
        System.out.println("Capacidade: " + getCapacidadeCargaToneladas() + "t | Eixos: " + qtdEixos + " | Valor: R$" + getValorComercial());
    }
}