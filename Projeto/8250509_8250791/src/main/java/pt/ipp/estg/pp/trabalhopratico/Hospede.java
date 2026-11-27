package pt.ipp.estg.pp.trabalhopratico;


public class Hospede {

    private static int contador = 0;

    private final int id;
    private String nome;
    private String nif;
    private String contacto;
    private Quarto[] quartos;
    private int[] noites;
    private int numReservas;
    
    public Hospede(String nome, String nif, String contacto, int capacidadeMax) {
        contador++;
        this.id = contador;
        this.nome = "Sem nome";
        this.nif = "000000000";
        this.contacto = "000000000";
        setNome(nome);
        setNif(nif);
        setContacto(contacto);
        if (capacidadeMax <= 0) {
            System.out.println("Erro: capacidade inválida; foi usada a capacidade 1.");
            capacidadeMax = 1;
        }
        this.quartos = new Quarto[capacidadeMax];
        this.noites = new int[capacidadeMax];
        this.numReservas = 0;
    }

    private static boolean temNoveDigitos(String texto) {
        if (texto == null || texto.length() != 9) {
            return false;
        }
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (c < '0' || c > '9') {
                return false;
            }
        }
        return true;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public boolean setNome(String nome) {
        if (nome == null || nome.trim().length() == 0) {
            System.out.println("Erro: o nome não pode ser vazio.");
            return false;
        }
        this.nome = nome.trim();
        return true;
    }

    public String getNif() {
        return nif;
    }

    public boolean setNif(String nif) {
        if (!temNoveDigitos(nif)) {
            System.out.println("Erro: o NIF tem de ter 9 dígitos.");
            return false;
        }
        this.nif = nif;
        return true;
    }

    public String getContacto() {
        return contacto;
    }

    public boolean setContacto(String contacto) {
        if (!temNoveDigitos(contacto)) {
            System.out.println("Erro: o contacto tem de ter 9 dígitos.");
            return false;
        }
        this.contacto = contacto;
        return true;
    }

    public int getNumReservas() {
        return numReservas;
    }

    public int getCapacidadeMax() {
        return quartos.length;
    }

    public boolean adicionarReserva(Quarto q, int noites) {
        if (q == null) {
            System.out.println("Erro: quarto inválido.");
            return false;
        }
        if (noites <= 0) {
            System.out.println("Erro: o número de noites tem de ser positivo.");
            return false;
        }
        if (numReservas >= quartos.length) {
            System.out.println("Erro: o hóspede " + nome + " atingiu o limite de reservas.");
            return false;
        }
        if (!q.ocupar()) {
            return false;
        }
        quartos[numReservas] = q;
        this.noites[numReservas] = noites;
        numReservas++;
        return true;
    }

    public boolean removerReserva(Quarto q) {
        if (q == null) {
            System.out.println("Erro: quarto inválido.");
            return false;
        }
        int pos = -1;
        for (int i = 0; i < numReservas && pos == -1; i++) {
            if (quartos[i] == q) {
                pos = i;
            }
        }
        if (pos == -1) {
            System.out.println("Erro: o hóspede " + nome + " não tem reserva do quarto " + q.getId() + ".");
            return false;
        }
        q.desocupar();
        for (int i = pos; i < numReservas - 1; i++) {
            quartos[i] = quartos[i + 1];
            noites[i] = noites[i + 1];
        }
        quartos[numReservas - 1] = null;
        noites[numReservas - 1] = 0;
        numReservas--;
        return true;
    }

    public double calcularTotalGasto() {
        double total = 0;
        for (int i = 0; i < numReservas; i++) {
            total += quartos[i].calcularPrecoEstadia(noites[i]);
        }
        return total;
    }

    public void listarQuartosReservados() {
        System.out.println("Reservas de " + nome + " (" + numReservas + "/" + quartos.length + "):");
        if (numReservas == 0) {
            System.out.println("  (sem reservas ativas)");
            return;
        }
        for (int i = 0; i < numReservas; i++) {
            System.out.println("  " + quartos[i] + " | noites=" + noites[i]);
        }
    }

    @Override
    public String toString() {
        return "Hospede [id=" + id + ", nome=" + nome + ", NIF=" + nif
                + ", contacto=" + contacto + ", reservas=" + numReservas + "]";
    }
}
