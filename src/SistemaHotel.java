import java.util.Scanner;

/**
 * Sistema de Controle de Reservas de Hotel
 * ─────────────────────────────────────────
 * Funcionalidades:
 *   1. Nova reserva
 *   2. Listar reservas
 *   3. Buscar reserva por nome do hóspede
 *   4. Ordenar reservas por número de dias (decrescente)
 *   5. Sair
 */
public class SistemaHotel {

    // ─── Constantes ───────────────────────────────────────────────────────────
    private static final int CAPACIDADE_MAXIMA = 10;

    // ─── Estrutura de armazenamento ───────────────────────────────────────────
    private static Reserva[] reservas       = new Reserva[CAPACIDADE_MAXIMA];
    private static int       totalReservas  = 0;

    // ─── Scanner compartilhado ────────────────────────────────────────────────
    private static Scanner scanner = new Scanner(System.in);

    // ─── Ponto de entrada ─────────────────────────────────────────────────────

    public static void main(String[] args) {
        exibirBoasVindas();

        int opcao;

        do {
            exibirMenu();
            opcao = lerOpcaoMenu();

            switch (opcao) {
                case 1 -> cadastrarReserva();
                case 2 -> listarReservas();
                case 3 -> buscarPorNome();
                case 4 -> ordenarPorDias();
                case 5 -> System.out.println("\n  Encerrando o sistema. Até logo!\n");
                default -> System.out.println("\n  [!] Opção inválida. Tente novamente.\n");
            }

        } while (opcao != 5);

        scanner.close();
    }

    // ─── Menu e navegação ─────────────────────────────────────────────────────

    /** Exibe a mensagem de boas-vindas ao iniciar o sistema. */
    private static void exibirBoasVindas() {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║  SISTEMA DE RESERVAS - HOTEL EBAC PALACE ║");
        System.out.println("╚══════════════════════════════════════════╝");
        System.out.printf("  Capacidade: %d reservas%n%n", CAPACIDADE_MAXIMA);
    }

    /** Exibe as opções do menu principal. */
    private static void exibirMenu() {
        System.out.println("──────────────────────────────────────────");
        System.out.printf("  Reservas cadastradas: %d / %d%n", totalReservas, CAPACIDADE_MAXIMA);
        System.out.println("──────────────────────────────────────────");
        System.out.println("  [1] Nova reserva");
        System.out.println("  [2] Listar reservas");
        System.out.println("  [3] Buscar por nome do hóspede");
        System.out.println("  [4] Ordenar por número de dias (decrescente)");
        System.out.println("  [5] Sair");
        System.out.println("──────────────────────────────────────────");
        System.out.print("  Escolha uma opção: ");
    }

    /**
     * Lê e retorna a opção digitada pelo usuário.
     * Em caso de entrada inválida (não numérica), retorna -1.
     */
    private static int lerOpcaoMenu() {
        try {
            int opcao = Integer.parseInt(scanner.nextLine().trim());
            return opcao;
        } catch (NumberFormatException e) {
            return -1; // valor inválido — o switch exibirá mensagem de erro
        }
    }

    // ─── Funcionalidade 1: Cadastrar reserva ──────────────────────────────────

    /** Coleta dados do usuário e cadastra uma nova reserva no vetor. */
    private static void cadastrarReserva() {
        System.out.println("\n  ── NOVA RESERVA ──");

        // Verifica se ainda há espaço no vetor
        if (totalReservas >= CAPACIDADE_MAXIMA) {
            System.out.println("  [!] Capacidade máxima atingida. Não é possível cadastrar novas reservas.\n");
            return;
        }

        String nomeHospede = lerString("  Nome do hóspede      : ");
        String tipoQuarto  = lerTipoQuarto();
        int    numeroDias  = lerInteiro("  Número de dias       : ", 1, 365);
        double valorDiaria = lerDouble("  Valor da diária (R$) : ", 0.01, 99999.99);

        // Tenta criar a reserva (construtor pode lançar exceção nas validações)
        try {
            Reserva novaReserva = new Reserva(nomeHospede, tipoQuarto, numeroDias, valorDiaria);
            reservas[totalReservas] = novaReserva;
            totalReservas++;

            System.out.println("\n  [✔] Reserva cadastrada com sucesso!");
            System.out.println(novaReserva);
            System.out.println();
        } catch (IllegalArgumentException e) {
            System.out.println("  [!] Erro ao cadastrar: " + e.getMessage() + "\n");
        }
    }

    /**
     * Solicita e valida o tipo do quarto via sub-menu.
     *
     * @return tipo do quarto como String
     */
    private static String lerTipoQuarto() {
        System.out.println("  Tipo do quarto:");
        System.out.println("    [1] Standard");
        System.out.println("    [2] Luxo");
        System.out.println("    [3] Presidencial");

        while (true) {
            System.out.print("  Escolha o tipo (1-3): ");
            String entrada = scanner.nextLine().trim();

            // Usa operador ternário para mapear a opção
            String tipo = switch (entrada) {
                case "1" -> "Standard";
                case "2" -> "Luxo";
                case "3" -> "Presidencial";
                default  -> null;
            };

            if (tipo != null) {
                return tipo;
            }
            System.out.println("  [!] Opção inválida. Digite 1, 2 ou 3.");
        }
    }

    // ─── Funcionalidade 2: Listar reservas ────────────────────────────────────

    /** Lista todas as reservas cadastradas usando toString() de cada objeto. */
    private static void listarReservas() {
        System.out.println("\n  ── LISTA DE RESERVAS ──");

        if (totalReservas == 0) {
            System.out.println("  Nenhuma reserva cadastrada.\n");
            return;
        }

        // Percorre o vetor até a quantidade atual de reservas
        for (int i = 0; i < totalReservas; i++) {
            System.out.printf("%n  Reserva #%d%n", i + 1);
            System.out.println(reservas[i].toString()); // toString() explícito conforme solicitado
        }

        System.out.println();
    }

    // ─── Funcionalidade 3: Buscar por nome ────────────────────────────────────

    /** Busca reservas cujo nome do hóspede contenha o termo informado (case-insensitive). */
    private static void buscarPorNome() {
        System.out.println("\n  ── BUSCA POR NOME ──");

        if (totalReservas == 0) {
            System.out.println("  Nenhuma reserva cadastrada.\n");
            return;
        }

        String termo = lerString("  Digite parte do nome : ").toLowerCase();
        boolean encontrou = false;
        int     contador  = 0;

        // Percorre todas as reservas e verifica se o nome contém o termo
        for (int i = 0; i < totalReservas; i++) {
            String nomeMinusculo = reservas[i].getNomeHospede().toLowerCase();

            if (nomeMinusculo.contains(termo)) {
                if (!encontrou) {
                    System.out.println("\n  Resultado(s) encontrado(s):");
                    encontrou = true;
                }
                contador++;
                System.out.printf("%n  Resultado #%d%n", contador);
                System.out.println(reservas[i]);
            }
        }

        // Ternário: exibe mensagem de "não encontrado" se nenhum resultado
        String mensagemFinal = encontrou
            ? String.format("%n  %d reserva(s) encontrada(s) para \"%s\".%n", contador, termo)
            : String.format("%n  Nenhuma reserva encontrada para \"%s\".%n", termo);

        System.out.println(mensagemFinal);
    }

    // ─── Funcionalidade 4: Ordenar por dias ───────────────────────────────────

    /**
     * Ordena o vetor de reservas por número de dias em ordem decrescente.
     * Algoritmo: Bubble Sort.
     */
    private static void ordenarPorDias() {
        System.out.println("\n  ── ORDENAR POR NÚMERO DE DIAS (decrescente) ──");

        if (totalReservas == 0) {
            System.out.println("  Nenhuma reserva cadastrada.\n");
            return;
        }

        if (totalReservas == 1) {
            System.out.println("  Apenas uma reserva cadastrada — nenhuma ordenação necessária.\n");
            listarReservas();
            return;
        }

        // Bubble Sort decrescente
        boolean houveTroca;
        do {
            houveTroca = false;
            for (int i = 0; i < totalReservas - 1; i++) {
                if (reservas[i].getNumeroDias() < reservas[i + 1].getNumeroDias()) {
                    // Troca as posições
                    Reserva temp    = reservas[i];
                    reservas[i]     = reservas[i + 1];
                    reservas[i + 1] = temp;
                    houveTroca = true;
                }
            }
        } while (houveTroca);

        System.out.println("  Reservas ordenadas por número de dias (maior → menor):");
        listarReservas();
    }

    // ─── Métodos auxiliares de leitura ────────────────────────────────────────

    /**
     * Lê uma String não vazia do console.
     *
     * @param prompt Mensagem exibida ao usuário
     * @return String digitada (sem espaços nas bordas)
     */
    private static String lerString(String prompt) {
        String valor;
        do {
            System.out.print(prompt);
            valor = scanner.nextLine().trim();
            if (valor.isEmpty()) {
                System.out.println("  [!] O campo não pode ser vazio.");
            }
        } while (valor.isEmpty());
        return valor;
    }

    /**
     * Lê um inteiro dentro do intervalo [min, max] do console.
     *
     * @param prompt Mensagem exibida ao usuário
     * @param min    Valor mínimo aceito
     * @param max    Valor máximo aceito
     * @return inteiro validado
     */
    private static int lerInteiro(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int valor = Integer.parseInt(scanner.nextLine().trim());
                if (valor >= min && valor <= max) {
                    return valor;
                }
                System.out.printf("  [!] Digite um número entre %d e %d.%n", min, max);
            } catch (NumberFormatException e) {
                System.out.println("  [!] Entrada inválida. Digite um número inteiro.");
            }
        }
    }

    /**
     * Lê um double dentro do intervalo [min, max] do console.
     *
     * @param prompt Mensagem exibida ao usuário
     * @param min    Valor mínimo aceito
     * @param max    Valor máximo aceito
     * @return double validado
     */
    private static double lerDouble(String prompt, double min, double max) {
        while (true) {
            System.out.print(prompt);
            try {
                // Aceita vírgula ou ponto como separador decimal
                String entrada = scanner.nextLine().trim().replace(",", ".");
                double valor   = Double.parseDouble(entrada);
                if (valor >= min && valor <= max) {
                    return valor;
                }
                System.out.printf("  [!] Digite um valor entre %.2f e %.2f.%n", min, max);
            } catch (NumberFormatException e) {
                System.out.println("  [!] Entrada inválida. Digite um número (ex: 250.00 ou 250,00).");
            }
        }
    }
}
