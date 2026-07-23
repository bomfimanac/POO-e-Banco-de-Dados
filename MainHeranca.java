public class MainHeranca {
    public static void main(String[] args) {
        System.out.println("INICIANDO O SISTEMA INTEGRADO DE CONCESSIONÁRIA E VISTORIA");

        VeiculoTerrestre carroPequeno = new Carro("PHA-1E24", "Chevrolet", "Onix", 2023, 85000.00, 4, "Pequeno", "Hatch");
        VeiculoTerrestre carroGrande = new Carro("PHB-5F45", "Toyota", "SW4", 2025, 380000.00, 4, "Grande", "SUV");
        VeiculoTerrestre onibusMetropolitano = new Onibus("PHC-9C81", "Mercedes-Benz", "Torino", 2024, 620000.00, 48, false);
        VeiculoTerrestre motoUrbana = new Motocicleta("PHD-4G12", "Honda", "CG 160", 2024, 18000.00, 160, "Elétrica");
        VeiculoTerrestre caminhaoCacamba = new Caminhao("PHE-7H89", "Scania", "R 540", 2025, 750000.00, 80.0, 6);

        VeiculoTerrestre[] frota = {carroPequeno, carroGrande, onibusMetropolitano, motoUrbana, caminhaoCacamba};

        System.out.println("\n=== ETAPA 1: TESTE DOS MOTORES ===");
        for (VeiculoTerrestre v : frota) {
            v.ligarMotor();
        }

        System.out.println("\n=== ETAPA 2: INSPEÇÃO AMBIENTAL ===");
        for (VeiculoTerrestre v : frota) {
            v.realizarVistoriaGases();
        }

        System.out.println("\n=== ETAPA 3: EMISSÃO DE FICHAS TÉCNICAS ===");
        for (VeiculoTerrestre v : frota) {
            v.exibirFichaTecnica();
        }
    }
}