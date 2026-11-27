package pt.ipp.estg.pp.trabalhopratico;


public abstract class Quarto {

    public static final int LIVRE = 0;
    public static final int OCUPADO = 1;
    public static final int EM_MANUTECAO = 2;

    private static final double PRECO_PADRAO = 1.0;

    private static int contador = 0;

    private final int id;
    private double precoNoite;
    private int estado;
    
    public Quarto(double precoNoite) {
        contador++;
        this.id = contador;
        this.precoNoite = PRECO_PADRAO;
        this.estado = LIVRE;
        setPrecoNoite(precoNoite);
    }

    public int getId() {
        return id;
    }

    public double getPrecoNoite() {
        return precoNoite;
    }

    public final boolean setPrecoNoite(double precoNoite) {
        if (precoNoite <= 0) {
            System.out.println("Erro: o preço por noite tem de ser maior que zero.");
            return false;
        }
        this.precoNoite = precoNoite;
        return true;
    }

    public int getEstado() {
        return estado;
    }

    public String getEstadoTexto() {
        switch (estado) {
            case LIVRE:
                return "LIVRE";
            case OCUPADO:
                return "OCUPADO";
            default:
                return "EM_MANUTECAO";
        }
    }

    public boolean ocupar() {
        if (estado != LIVRE) {
            System.out.println("Erro: o quarto " + id + " não pode ser ocupado (estado: "
                    + getEstadoTexto() + ").");
            return false;
        }
        estado = OCUPADO;
        return true;
    }

    public boolean desocupar() {
        if (estado != OCUPADO) {
            System.out.println("Erro: o quarto " + id + " não pode ser desocupado (estado: "
                    + getEstadoTexto() + ").");
            return false;
        }
        estado = LIVRE;
        return true;
    }

    public boolean iniciarManutencao() {
        if (estado != LIVRE) {
            System.out.println("Erro: o quarto " + id + " não pode entrar em manutenção (estado: "
                    + getEstadoTexto() + ").");
            return false;
        }
        estado = EM_MANUTECAO;
        return true;
    }

    public boolean terminarManutencao() {
        if (estado != EM_MANUTECAO) {
            System.out.println("Erro: o quarto " + id + " não está em manutenção.");
            return false;
        }
        estado = LIVRE;
        return true;
    }

    public int calcularCapacidade() {
        return 0;
    }

    public double calcularPrecoEstadia(int noites) {
        if (noites <= 0) {
            return 0;
        }
        return precoNoite * noites;
    }

    @Override
    public String toString() {
        return String.format("Quarto [id=%d, preço/noite=%.2f€, estado=%s]",
                id, precoNoite, getEstadoTexto());
    }
}
