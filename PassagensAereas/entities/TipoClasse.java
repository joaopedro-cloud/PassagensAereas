package Sistema_passagens_aereas.entities;

public enum TipoClasse {
    ECONOMICA(1.0, 120.00),
    EXECUTIVA(1.5, 0.0);

    private final double multiplicadorPreco;
    private final double taxaMalaDespachada;

    TipoClasse(double multiplicadorPreco, double taxaMalaDespachada) {
        this.multiplicadorPreco = multiplicadorPreco;
        this.taxaMalaDespachada = taxaMalaDespachada;
    }

    public double getMultiplicadorPreco() { return multiplicadorPreco; }
    public double getTaxaMalaDespachada() { return taxaMalaDespachada; }
}

