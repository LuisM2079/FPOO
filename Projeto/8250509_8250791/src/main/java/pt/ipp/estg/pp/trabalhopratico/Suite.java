package pt.ipp.estg.pp.trabalhopratico;


public class Suite extends Quarto {

    public static final int CAPACIDADE = 4;

    private double taxaServico;

    public Suite(double precoNoite, double taxaServico) {
        super(precoNoite);
        this.taxaServico = 0;
        setTaxaServico(taxaServico);
    }

    public double getTaxaServico() {
        return taxaServico;
    }

    public final boolean setTaxaServico(double taxaServico) {
        if (taxaServico < 0) {
            System.out.println("Erro: a taxa de serviço não pode ser negativa.");
            return false;
        }
        this.taxaServico = taxaServico;
        return true;
    }

    @Override
    public int calcularCapacidade() {
        return CAPACIDADE;
    }
    
    @Override
    public double calcularPrecoEstadia(int noites) {
        if (noites <= 0) {
            return 0;
        }
        return super.calcularPrecoEstadia(noites) + taxaServico;
    }

    @Override
    public String toString() {
        return String.format("Suite -> %s, capacidade=%d, taxa serviço=%.2f€",
                super.toString(), calcularCapacidade(), taxaServico);
    }
}
