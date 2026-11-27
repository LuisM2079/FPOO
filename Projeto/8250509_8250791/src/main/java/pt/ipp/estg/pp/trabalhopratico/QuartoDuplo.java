package pt.ipp.estg.pp.trabalhopratico;


public class QuartoDuplo extends Quarto {

    public static final int CAPACIDADE = 2;

    public QuartoDuplo(double precoNoite) {
        super(precoNoite);
    }

    @Override
    public int calcularCapacidade() {
        return CAPACIDADE;
    }

    @Override
    public String toString() {
        return "Duplo -> " + super.toString() + ", capacidade=" + calcularCapacidade();
    }
}
