public class Onibus extends VeiculoTerrestre {
    private int capacidadePassageiros;
    private boolean articulado;

    public Onibus(String placa, String marca, String modelo, int ano, double valorComercial, int capacidadePassageiros, boolean articulado) {
        super(placa, marca, modelo, ano, valorComercial);
        this.capacidadePassageiros = capacidadePassageiros;
        this.articulado = articulado;
    }

    @Override
    public void realizarVistoriaGases() {
        System.out.println("[Vistoria Coletiva] Teste de opacidade para Ônibus Diesel de alta capacidade...");
        System.out.println("Filtros de partículas catalisadoras validados.");
    }

    @Override
    public boolean emitirLaudoSeguranca() {
        return true;
    }

    @Override
    public void exibirFichaTecnica() {
        System.out.println("\n--- Ficha Técnica: Ônibus de Passageiros ---");
        System.out.println("Placa: " + getPlaca() + " | Capacidade: " + capacidadePassageiros + " passageiros");
        System.out.println("Articulado: " + (articulado ? "Sim" : "Não") + " | Valor: R$" + getValorComercial());
    }
}