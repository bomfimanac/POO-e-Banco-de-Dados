public abstract class VeiculoTerrestre implements ControlavelAmbiental {
    private String placa;
    private String marca;
    private String modelo;
    private int ano;
    private double valorComercial;
    private boolean motorLigado;

    public VeiculoTerrestre(String placa, String marca, String modelo, int ano, double valorComercial) {
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.valorComercial = valorComercial;
        this.motorLigado = false;
    }

    public void ligarMotor() {
        if (!this.motorLigado) {
            this.motorLigado = true;
            System.out.println(" [" + this.modelo + "] Motor acionado.");
        } else {
            System.out.println(" [" + this.modelo + "] O motor já está funcionando.");
        }
    }

    public void desligarMotor() {
        if (this.motorLigado) {
            this.motorLigado = false;
            System.out.println(" [" + this.modelo + "] Motor desligado.");
        } else {
            System.out.println(" [" + this.modelo + "] O motor já está desligado.");
        }
    }

    public abstract void exibirFichaTecnica();

    public String getPlaca() { return placa; }
    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public int getAno() { return ano; }
    public double getValorComercial() { return valorComercial; }
    public void setValorComercial(double valorComercial) { this.valorComercial = valorComercial; }
    public boolean isMotorLigado() { return motorLigado; }
}