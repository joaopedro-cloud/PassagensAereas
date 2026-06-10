package Sistema_passagens_aereas.entities;

public abstract class Passagem {
    private String nomePassageiro;
    private String numeroVoo;
    private double precoOriginal;


    public Passagem(String nomePassageiro, String numeroVoo, double precoOriginal) {
        this.nomePassageiro = nomePassageiro;
        this.numeroVoo = numeroVoo;
        this.precoOriginal = precoOriginal;
    }


    public abstract double calcularPrecoFinal();


    public String getNomePassageiro() { return nomePassageiro; }
    public void setNomePassageiro(String nomePassageiro) { this.nomePassageiro = nomePassageiro; }

    public String getNumeroVoo() { return numeroVoo; }
    public void setNumeroVoo(String numeroVoo) { this.numeroVoo = numeroVoo; }

    public double getPrecoOriginal() { return precoOriginal; }
    public void setPrecoOriginal(double precoOriginal) { this.precoOriginal = precoOriginal; }

    @Override
    public String toString() {
        return "========== BILHETE DE EMBARQUE ==========\n" +
                "Passageiro: " + nomePassageiro + "\n" +
                "Voo: " + numeroVoo + "\n" +
                "Preço Base do Voo: R$ " + String.format("%.2f", precoOriginal);
    }
}

