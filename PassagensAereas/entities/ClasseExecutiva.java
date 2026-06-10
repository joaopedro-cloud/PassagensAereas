package Sistema_passagens_aereas.entities;

public class ClasseExecutiva extends Passagem {
    private boolean servicoBordoVip;
    private boolean acessoSalaVip;

    public ClasseExecutiva(String nomePassageiro, String numeroVoo, double precoOriginal) {
        super(nomePassageiro, numeroVoo, precoOriginal);
        this.servicoBordoVip = true;
        this.acessoSalaVip = true;
    }

    @Override
    public double calcularPrecoFinal() {
        return getPrecoOriginal() * TipoClasse.EXECUTIVA.getMultiplicadorPreco();
    }

    @Override
    public String toString() {
        return super.toString() + "\n" +
                "Classe: Executiva (Acréscimo de 50% no assento)\n" +
                "Bagagem: 2 malas de até 23kg inclusas gratuitamente\n" +
                "Serviço de Bordo VIP: " + (servicoBordoVip ? "Incluso" : "Não") + "\n" +
                "Acesso à Sala VIP do Aeroporto: " + (acessoSalaVip ? "Liberado" : "Não") + "\n" +
                "VALOR TOTAL: R$ " + String.format("%.2f", calcularPrecoFinal()) + "\n" +
                "==";
    }
}

