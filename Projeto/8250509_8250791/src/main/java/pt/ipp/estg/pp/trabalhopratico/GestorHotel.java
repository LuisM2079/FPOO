package pt.ipp.estg.pp.trabalhopratico;


public class GestorHotel {

    public static final int TIPO_INDIVIDUAL = 1;
    public static final int TIPO_DUPLO = 2;
    public static final int TIPO_SUITE = 3;

    private static int contador = 0;

    private final int id;
    private Quarto[] quartos;
    private int numQuartos;

    public GestorHotel(int capacidade) {
        contador++;
        this.id = contador;
        if (capacidade <= 0) {
            System.out.println("Erro: capacidade inválida; foi usada a capacidade 1.");
            capacidade = 1;
        }
        this.quartos = new Quarto[capacidade];
        this.numQuartos = 0;
    }

    public int getId() {
        return id;
    }

    public int getNumQuartos() {
        return numQuartos;
    }

    public boolean adicionarQuarto(Quarto q) {
        if (q == null) {
            System.out.println("Erro: quarto inválido.");
            return false;
        }
        if (numQuartos >= quartos.length) {
            System.out.println("Erro: o inventário do hotel está cheio.");
            return false;
        }
        for (int i = 0; i < numQuartos; i++) {
            if (quartos[i] == q) {
                System.out.println("Erro: o quarto " + q.getId() + " já está no inventário.");
                return false;
            }
        }
        quartos[numQuartos] = q;
        numQuartos++;
        return true;
    }

    public int listarQuartosDisponiveis(int tipo) {
        if (tipo < TIPO_INDIVIDUAL || tipo > TIPO_SUITE) {
            System.out.println("Erro: tipo de quarto inválido.");
            return 0;
        }
        int total = 0;
        for (int i = 0; i < numQuartos; i++) {
            Quarto q = quartos[i];
            boolean doTipo = (tipo == TIPO_INDIVIDUAL && q instanceof QuartoIndividual)
                    || (tipo == TIPO_DUPLO && q instanceof QuartoDuplo)
                    || (tipo == TIPO_SUITE && q instanceof Suite);
            if (doTipo && q.getEstado() == Quarto.LIVRE) {
                System.out.println("  " + q);
                total++;
            }
        }
        return total;
    }

    public double calcularTaxaOcupacao() {
        if (numQuartos == 0) {
            return 0;
        }
        int ocupados = 0;
        for (int i = 0; i < numQuartos; i++) {
            if (quartos[i].getEstado() == Quarto.OCUPADO) {
                ocupados++;
            }
        }
        return (double) ocupados / numQuartos * 100;
    }

    public void listarQuartos() {
        if (numQuartos == 0) {
            System.out.println("  (inventário vazio)");
            return;
        }
        for (int i = 0; i < numQuartos; i++) {
            System.out.println("  " + quartos[i]);
        }
    }

    public Quarto procurarQuarto(int idQuarto) {
        for (int i = 0; i < numQuartos; i++) {
            if (quartos[i].getId() == idQuarto) {
                return quartos[i];
            }
        }
        return null;
    }
}
