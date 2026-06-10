package Sistema_passagens_aereas.entities;

public class ClasseEconomica extends Passagem {
    private boolean despacharMala;
    private double taxaBagagem;

    public ClasseEconomica(String nomePassageiro, String numeroVoo, double precoOriginal, boolean despacharMala) {
        super(nomePassageiro, numeroVoo, precoOriginal);
        this.despacharMala = despacharMala;
        this.taxaBagagem = TipoClasse.ECONOMICA.getTaxaMalaDespachada();
    }

    @Override
    public double calcularPrecoFinal() {
        if (despacharMala) {
            return getPrecoOriginal() + taxaBagagem;
        }
        return getPrecoOriginal();
    }

    @Override
    public String toString() {
        String malaStatus = despacharMala ? "Sim (1 mala inclusa via taxa de R$ " + String.format("%.2f", taxaBagagem) + ")" : "Não (Apenas mochila de mão até 10kg)";
        return super.toString() + "\n" +
                "Classe: Econômica\n" +
                "Mala Despachada: " + malaStatus + "\n" +
                "VALOR TOTAL: R$ " + String.format("%.2f", calcularPrecoFinal()) + "\n" +
                "==";
    }
}

