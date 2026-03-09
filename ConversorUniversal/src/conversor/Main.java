package conversor;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner a = new Scanner(System.in);
    private static final List<ConversorGenerico> historico = new ArrayList<>();
    private static int proximoId = 1;

    private static final String[] OPCOES_TERMICAS = {
            "Celsius -> Fahrenheit",
            "Celsius -> Kelvin",
            "Fahrenheit -> Celsius",
            "Kelvin -> Fahrenheit"
    };

    private static final String[] OPCOES_ENERGETICAS = {
            "Joules -> Calorias",
            "Calorias -> Joules",
            "Joules -> Volts (usa carga C)",
            "Volts -> Calorias (usa carga C)"
    };

    public static void main(String[] args) {
        System.out.print("Digite seu nome: ");
        String usuario = a.nextLine().trim();

        int opcao;
        do {
            mostrarMenuPrincipal();
            opcao = lerInt("Escolha uma opção: ");

            switch (opcao) {
                case 1 -> cadastrar(usuario);
                case 2 -> consultar();
                case 3 -> alterar();
                case 4 -> deletar();
                case 0 -> System.out.println("Encerrando");
                default -> System.out.println("Opção invalida");
            }
        } while (opcao != 0);
    }

    private static void mostrarMenuPrincipal() {
        System.out.println("\n CONVERSOR UNIVERSAL");
        System.out.println("1) Cadastrar (Nova conversão)");
        System.out.println("2) Consultar (Ver histórico)");
        System.out.println("3) Alterar (Editar valor de entrada e recalcular)");
        System.out.println("4) Deletar (Remover do histórico)");
        System.out.println("0) Sair");
    }

    private static void cadastrar(String usuario) {
        System.out.println("\n1) Conversor Térmico ");
        System.out.println("2) Conversor Energético ");
        int tipo = lerInt("Escolha o tipo: ");

        if (tipo == 1) {
            cadastrarTermico(usuario);
        } else if (tipo == 2) {
            cadastrarEnergetico(usuario);
        } else {
            System.out.println("Tipo inválido.");
        }
    }

    private static void cadastrarTermico(String usuario) {
        System.out.println("\n=== Conversões Térmicas ===");
        for (int i = 0; i < OPCOES_TERMICAS.length; i++) {
            System.out.printf("%d) %s%n", (i + 1), OPCOES_TERMICAS[i]);
        }

        int escolha = lerInt("Escolha a conversão: ");
        double valor = lerDouble("Digite o valor de entrada: ");

        String origem, destino;
        switch (escolha) {
            case 1 -> { origem = "Celsius"; destino = "Fahrenheit"; }
            case 2 -> { origem = "Celsius"; destino = "Kelvin"; }
            case 3 -> { origem = "Fahrenheit"; destino = "Celsius"; }
            case 4 -> { origem = "Kelvin"; destino = "Fahrenheit"; }
            default -> {
                System.out.println("Conversão inválida.");
                return;
            }
        }

        ConversorTermico ct = new ConversorTermico(proximoId++, valor, origem, destino, usuario, escolha);
        historico.add(ct);
        System.out.println("Conversão salva: " + ct);
    }

    private static void cadastrarEnergetico(String usuario) {
        System.out.println("\n=== Conversões Energéticas ===");
        for (int i = 0; i < OPCOES_ENERGETICAS.length; i++) {
            System.out.printf("%d) %s%n", (i + 1), OPCOES_ENERGETICAS[i]);
        }

        int escolha = lerInt("Escolha a conversão: ");
        double valor = lerDouble("Digite o valor de entrada: ");

        
        double cargaInformada = lerDouble("Digite a carga em Coulombs (0 para usar padrão 1C): ");
        double carga = (cargaInformada <= 0) ? 1.0 : cargaInformada; 

        String origem, destino;
        switch (escolha) {
            case 1 -> { origem = "Joules"; destino = "Calorias"; }
            case 2 -> { origem = "Calorias"; destino = "Joules"; }
            case 3 -> { origem = "Joules"; destino = "Volts"; }
            case 4 -> { origem = "Volts"; destino = "Calorias"; }
            default -> {
                System.out.println("Conversão inválida.");
                return;
            }
        }

        ConversorEnergetico ce = new ConversorEnergetico(proximoId++, valor, origem, destino, usuario, escolha, carga);
        historico.add(ce);
        System.out.println("Conversão salva: " + ce);
    }

    private static void consultar() {
        System.out.println("\n=== HISTÓRICO ===");
        if (historico.isEmpty()) {
            System.out.println("Nenhuma conversão cadastrada.");
            return;
        }

        
        for (ConversorGenerico c : historico) {
            System.out.println(c);
        }
    }

    private static void alterar() {
        if (historico.isEmpty()) {
            System.out.println("\nHistórico vazio.");
            return;
        }

        int id = lerInt("\nDigite o ID que deseja alterar: ");
        ConversorGenerico achado = buscarPorId(id);

        if (achado == null) {
            System.out.println("ID não encontrado.");
            return;
        }

        System.out.println("Encontrado: " + achado);
        double novoValor = lerDouble("Novo valor de entrada: ");

        achado.setValorEntrada(novoValor);

        // polimorfismo: chama o calcularConversao() da classe correta
        achado.calcularConversao();
        achado.atualizarDataHora();

        System.out.println("Alterado e recalculado: " + achado);
    }

    private static void deletar() {
        if (historico.isEmpty()) {
            System.out.println("\nHistórico vazio.");
            return;
        }

        int id = lerInt("\nDigite o ID que deseja deletar: ");
        ConversorGenerico achado = buscarPorId(id);

        if (achado == null) {
            System.out.println("ID não encontrado.");
            return;
        }

        System.out.println("Encontrado: " + achado);
        System.out.print("Confirmar exclusão? (s/n): ");
        String resp = a.nextLine().trim().toLowerCase();

        if (resp.equals("s")) {
            historico.remove(achado);
            System.out.println("Removido com sucesso");
        } else {
            System.out.println("Cancelado");
        }
    }

    private static ConversorGenerico buscarPorId(int id) {
        for (ConversorGenerico c : historico) {
            if (c.getId() == id) return c;
        }
        return null;
    }

    // ===== Leitura segura =====
    private static int lerInt(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                String s = a.nextLine();
                return Integer.parseInt(s.trim());
            } catch (Exception e) {
                System.out.println("Digite um número inteiro válido.");
            }
        }
    }

    private static double lerDouble(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                String s = a.nextLine().replace(",", ".");
                return Double.parseDouble(s.trim());
            } catch (Exception e) {
                System.out.println("Digite um número válido (ex: 10.5).");
            }
        }
    }
}