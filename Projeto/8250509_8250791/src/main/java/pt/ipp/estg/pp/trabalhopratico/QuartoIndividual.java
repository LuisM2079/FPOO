package pt.ipp.estg.pp.trabalhopratico;


public class QuartoIndividual extends Quarto {

    public static final int CAPACIDADE = 1;

    public QuartoIndividual(double precoNoite) {
        super(precoNoite);
    }

    @Override
    public int calcularCapacidade() {
        return CAPACIDADE;
    }

    @Override
    public String toString() {
        return "Individual -> " + super.toString() + ", capacidade=" + calcularCapacidade();
    }
}
