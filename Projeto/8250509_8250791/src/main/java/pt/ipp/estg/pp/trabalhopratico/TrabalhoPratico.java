/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package pt.ipp.estg.pp.trabalhopratico;

import java.util.Scanner;


public class TrabalhoPratico {

    private static final Scanner teclado = new Scanner(System.in);

    private static final int CAPACIDADE_QUARTOS = 10;
    private static final int CAPACIDADE_RESERVAS = 10;

    private static Hospede[] hospedes = new Hospede[50];
    private static int numHospedes = 0;

    public static void main(String[] args) {
        System.out.println("=== Rest & Breakfast ===");
        GestorHotel hotel = new GestorHotel(CAPACIDADE_QUARTOS);

        int opcao;
        do {
            mostrarMenu();
            opcao = lerInt("Opção: ");
            System.out.println();
            switch (opcao) {
                case 1:
                    adicionarQuarto(hotel);
                    break;
                case 2:
                    hotel.listarQuartos();
                    break;
                case 3:
                    registarHospede();
                    break;
                case 4:
                    listarHospedes();
                    break;
                case 5:
                    adicionarReserva(hotel);
                    break;
                case 6:
                    removerReserva(hotel);
                    break;
                case 7:
                    listarReservasDoHospede();
                    break;
                case 8:
                    totalGasto();
                    break;
                case 9:
                    listarDisponiveis(hotel);
                    break;
                case 10:
                    System.out.printf("Taxa de ocupação: %.2f%%%n", hotel.calcularTaxaOcupacao());
                    break;
                case 11:
                    manutencao(hotel);
                    break;
                case 12:
                    alterarPreco(hotel);
                    break;
                case 0:
                    System.out.println("A sair...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
        teclado.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n--------- MENU ---------");
        System.out.println(" 1 - Adicionar quarto");
        System.out.println(" 2 - Listar todos os quartos");
        System.out.println(" 3 - Registar hóspede");
        System.out.println(" 4 - Listar hóspedes");
        System.out.println(" 5 - Adicionar reserva");
        System.out.println(" 6 - Remover reserva");
        System.out.println(" 7 - Listar quartos reservados de um hóspede");
        System.out.println(" 8 - Calcular total gasto de um hóspede");
        System.out.println(" 9 - Listar quartos disponíveis por tipo");
        System.out.println("10 - Taxa de ocupação do hotel");
        System.out.println("11 - Manutenção de um quarto");
        System.out.println("12 - Alterar preço de um quarto");
        System.out.println(" 0 - Sair");
    }

    private static void adicionarQuarto(GestorHotel hotel) {
        System.out.println("Tipo: 1-Individual  2-Duplo  3-Suite");
        int tipo = lerInt("Tipo: ");
        if (tipo < 1 || tipo > 3) {
            System.out.println("Tipo inválido.");
            return;
        }
        double preco = lerDouble("Preço por noite: ");
        Quarto q;
        if (tipo == GestorHotel.TIPO_INDIVIDUAL) {
            q = new QuartoIndividual(preco);
        } else if (tipo == GestorHotel.TIPO_DUPLO) {
            q = new QuartoDuplo(preco);
        } else {
            q = new Suite(preco, lerDouble("Taxa de serviço: "));
        }
        if (hotel.adicionarQuarto(q)) {
            System.out.println("Quarto adicionado: " + q);
        }
    }

    private static void registarHospede() {
        if (numHospedes >= hospedes.length) {
            System.out.println("Erro: limite de hóspedes atingido.");
            return;
        }
        String nome = lerTexto("Nome: ");
        String nif = lerTexto("NIF (9 dígitos): ");
        String contacto = lerTexto("Contacto (9 dígitos): ");
        hospedes[numHospedes] = new Hospede(nome, nif, contacto, CAPACIDADE_RESERVAS);
        System.out.println("Hóspede registado: " + hospedes[numHospedes]);
        numHospedes++;
    }

    private static void listarHospedes() {
        if (numHospedes == 0) {
            System.out.println("(sem hóspedes)");
        }
        for (int i = 0; i < numHospedes; i++) {
            System.out.println("  " + hospedes[i]);
        }
    }

    private static void adicionarReserva(GestorHotel hotel) {
        Hospede h = pedirHospede();
        if (h == null) {
            return;
        }
        Quarto q = pedirQuarto(hotel);
        if (q == null) {
            return;
        }
        int noites = lerInt("Número de noites: ");
        if (h.adicionarReserva(q, noites)) {
            System.out.println("Reserva adicionada.");
        }
    }

    private static void removerReserva(GestorHotel hotel) {
        Hospede h = pedirHospede();
        if (h == null) {
            return;
        }
        Quarto q = pedirQuarto(hotel);
        if (q == null) {
            return;
        }
        if (h.removerReserva(q)) {
            System.out.println("Reserva removida.");
        }
    }

    private static void listarReservasDoHospede() {
        Hospede h = pedirHospede();
        if (h != null) {
            h.listarQuartosReservados();
        }
    }

    private static void totalGasto() {
        Hospede h = pedirHospede();
        if (h != null) {
            System.out.printf("Total gasto por %s: %.2f€%n", h.getNome(), h.calcularTotalGasto());
        }
    }

    private static void listarDisponiveis(GestorHotel hotel) {
        System.out.println("Tipo: 1-Individual  2-Duplo  3-Suite");
        int tipo = lerInt("Tipo: ");
        int n = hotel.listarQuartosDisponiveis(tipo);
        System.out.println("Quartos disponíveis: " + n);
    }

    private static void manutencao(GestorHotel hotel) {
        Quarto q = pedirQuarto(hotel);
        if (q == null) {
            return;
        }
        int op = lerInt("1-Iniciar manutenção  2-Terminar manutenção: ");
        boolean ok;
        if (op == 1) {
            ok = q.iniciarManutencao();
        } else if (op == 2) {
            ok = q.terminarManutencao();
        } else {
            System.out.println("Opção inválida.");
            return;
        }
        if (ok) {
            System.out.println("Estado atualizado: " + q);
        }
    }

    private static void alterarPreco(GestorHotel hotel) {
        Quarto q = pedirQuarto(hotel);
        if (q == null) {
            return;
        }
        if (q.setPrecoNoite(lerDouble("Novo preço por noite: "))) {
            System.out.println("Preço alterado: " + q);
        }
    }


    private static Hospede pedirHospede() {
        int id = lerInt("ID do hóspede: ");
        for (int i = 0; i < numHospedes; i++) {
            if (hospedes[i].getId() == id) {
                return hospedes[i];
            }
        }
        System.out.println("Erro: hóspede não encontrado.");
        return null;
    }

    private static Quarto pedirQuarto(GestorHotel hotel) {
        int id = lerInt("ID do quarto: ");
        Quarto q = hotel.procurarQuarto(id);
        if (q == null) {
            System.out.println("Erro: quarto não encontrado.");
        }
        return q;
    }


    private static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return teclado.nextLine();
    }

    private static int lerInt(String mensagem) {
        while (true) {
            String t = lerTexto(mensagem).trim();
            boolean ok = t.length() > 0 && t.length() <= 9;
            for (int i = 0; i < t.length() && ok; i++) {
                char c = t.charAt(i);
                ok = (c >= '0' && c <= '9') || (i == 0 && c == '-' && t.length() > 1);
            }
            if (ok) {
                return Integer.parseInt(t);
            }
            System.out.println("Valor inválido, tente de novo.");
        }
    }

    private static double lerDouble(String mensagem) {
        while (true) {
            String t = lerTexto(mensagem).trim().replace(',', '.');
            boolean ok = t.length() > 0 && t.length() <= 12;
            int pontos = 0;
            int digitos = 0;
            for (int i = 0; i < t.length() && ok; i++) {
                char c = t.charAt(i);
                if (c == '.') {
                    pontos++;
                } else if (c >= '0' && c <= '9') {
                    digitos++;
                } else if (!(i == 0 && c == '-')) {
                    ok = false;
                }
            }
            if (ok && pontos <= 1 && digitos > 0) {
                return Double.parseDouble(t);
            }
            System.out.println("Valor inválido, tente de novo.");
        }
    }
}
