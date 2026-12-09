
package br.com.fabrica;

import br.com.fabrica.config.Conexao;
import br.com.fabrica.dao.*;
import br.com.fabrica.model.*;

import java.math.BigDecimal;
import java.sql.Connection;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

/**
 * Classe principal do sistema Fábrica de Chocolate.
 * Responsável por apresentar o menu e executar as operações.
 */
public class Main {

    // Scanner utilizado para receber dados do teclado.
    private static final Scanner sc = new Scanner(System.in);

    // Objetos responsáveis pela comunicação com o banco.
    private static final MateriaPrimaDAO mdao = new MateriaPrimaDAO();
    private static final ReceitaDAO rdao = new ReceitaDAO();
    private static final ProducaoDAO pdao = new ProducaoDAO();
    private static final QualidadeDAO qdao = new QualidadeDAO();

    public static void main(String[] args) {

        // Verifica se a conexão com o MySQL está funcionando.
        try (Connection c = Conexao.conectar()) {
            System.out.println("MySQL conectado!");
        } catch (Exception e) {
            System.out.println("Falha na conexão: " + e.getMessage());
            return;
        }

        int op = -1;

        // Mantém o sistema funcionando até o usuário escolher sair.
        do {

            exibirMenu();

            System.out.print("Opção: ");

            try {

                op = Integer.parseInt(sc.nextLine());

                switch (op) {

                    // CADASTRAR MATÉRIA-PRIMA
                    case 1 -> {
                        System.out.print("Nome: ");
                        String nome = sc.nextLine();

                        System.out.print("Estoque em kg: ");
                        BigDecimal estoque = decimal();

                        MateriaPrima materia =
                            new MateriaPrima(0, nome, estoque);

                        mdao.inserir(materia);

                        System.out.println("Matéria-prima cadastrada!");
                    }

                    // LISTAR MATÉRIAS-PRIMAS
                    case 2 -> {
                        System.out.println("\n===== MATÉRIAS-PRIMAS =====");

                        List<MateriaPrima> materias = mdao.listar();

                        if (materias.isEmpty()) {
                            System.out.println("Nenhuma matéria-prima cadastrada.");
                        } else {

                            for (MateriaPrima materia : materias) {

                                System.out.println("--------------------------------");
                                System.out.println("ID: " + materia.getIdMateria());
                                System.out.println("Nome: " + materia.getNome());
                                System.out.println(
                                    "Estoque: "
                                    + materia.getQuantidadeEstoqueKg()
                                    + " kg"
                                );
                            }

                            System.out.println("--------------------------------");
                            System.out.println(
                                "Total: " + materias.size()
                                + " matéria(s)-prima(s)."
                            );
                        }
                    }

                    // ATUALIZAR MATÉRIA-PRIMA
                    case 3 -> {
                        System.out.print("ID da matéria-prima: ");
                        int id = inteiro();

                        System.out.print("Novo nome: ");
                        String nome = sc.nextLine();

                        System.out.print("Novo estoque em kg: ");
                        BigDecimal estoque = decimal();

                        MateriaPrima materia =
                            new MateriaPrima(id, nome, estoque);

                        if (mdao.atualizar(materia)) {
                            System.out.println("Matéria-prima atualizada!");
                        } else {
                            System.out.println("ID não encontrado.");
                        }
                    }

                    // EXCLUIR MATÉRIA-PRIMA
                    case 4 -> {
                        System.out.print("ID para excluir: ");
                        int id = inteiro();

                        if (mdao.excluir(id)) {
                            System.out.println("Matéria-prima excluída!");
                        } else {
                            System.out.println("ID não encontrado.");
                        }
                    }

                    // CADASTRAR RECEITA
                    case 5 -> {
                        System.out.print("Nome do chocolate: ");
                        String nome = sc.nextLine();

                        System.out.print("Porcentagem de cacau: ");
                        BigDecimal cacau = decimal();

                        Receita receita = new Receita(0, nome, cacau);

                        rdao.inserir(receita);

                        System.out.println("Receita cadastrada!");
                        System.out.println(
                            "Cadastre sua composição antes de produzir."
                        );
                    }

                    // LISTAR RECEITAS
                    case 6 -> {
                        System.out.println("\n===== RECEITAS =====");

                        List<Receita> receitas = rdao.listar();

                        if (receitas.isEmpty()) {
                            System.out.println("Nenhuma receita cadastrada.");
                        } else {
                            for (Receita receita : receitas) {
                                System.out.println("--------------------------------");
                                System.out.println(
                                    "ID: " + receita.getIdReceita()
                                );
                                System.out.println(
                                    "Chocolate: " + receita.getNomeChocolate()
                                );
                                System.out.println(
                                    "Cacau: " + receita.getPorcentagemCacau() + "%"
                                );
                            }
                        }
                    }

                    // ATUALIZAR RECEITA
                    case 7 -> {
                        System.out.print("ID da receita: ");
                        int id = inteiro();

                        System.out.print("Novo nome: ");
                        String nome = sc.nextLine();

                        System.out.print("Nova porcentagem de cacau: ");
                        BigDecimal cacau = decimal();

                        Receita receita = new Receita(id, nome, cacau);

                        if (rdao.atualizar(receita)) {
                            System.out.println("Receita atualizada!");
                        } else {
                            System.out.println("Receita não encontrada.");
                        }
                    }

                    // EXCLUIR RECEITA
                    case 8 -> {
                        System.out.print("ID da receita para excluir: ");
                        int id = inteiro();

                        if (rdao.excluir(id)) {
                            System.out.println("Receita excluída!");
                        } else {
                            System.out.println("Receita não encontrada.");
                        }
                    }

                    // REGISTRAR LOTE
                    case 9 -> {
                        LoteProducao lote = new LoteProducao();

                        System.out.print("ID da receita: ");
                        lote.setIdReceita(inteiro());

                        System.out.print("Data de fabricação (AAAA-MM-DD): ");
                        lote.setDataFabricacao(
                            LocalDate.parse(sc.nextLine())
                        );

                        System.out.print("Data de validade (AAAA-MM-DD): ");
                        lote.setValidade(
                            LocalDate.parse(sc.nextLine())
                        );

                        System.out.print("Quantidade produzida em kg: ");
                        lote.setQuantidadeProduzidaKg(decimal());

                        int idLote = pdao.registrar(lote);

                        System.out.println(
                            "Lote registrado com sucesso! ID: " + idLote
                        );
                    }

                    // LISTAR LOTES
                    case 10 -> {
                        System.out.println("\n===== LOTES DE PRODUÇÃO =====");

                        List<String> lotes = pdao.listar();

                        if (lotes.isEmpty()) {
                            System.out.println("Nenhum lote cadastrado.");
                        } else {
                            for (String lote : lotes) {
                                System.out.println("--------------------------------");
                                System.out.println(lote);
                            }
                        }
                    }

                    // INSPECIONAR LOTE
                    case 11 -> {
                        System.out.print("ID do lote: ");
                        int id = inteiro();

                        System.out.print("Data da inspeção (AAAA-MM-DD): ");
                        LocalDate data = LocalDate.parse(sc.nextLine());

                        System.out.print("Lote aprovado? (S/N): ");
                        boolean aprovado =
                            sc.nextLine().equalsIgnoreCase("S");

                        System.out.print("Observação: ");
                        String observacao = sc.nextLine();

                        qdao.inspecionar(
                            id,
                            data,
                            aprovado,
                            observacao
                        );

                        System.out.println(
                            aprovado
                                ? "Lote aprovado e liberado!"
                                : "Lote reprovado!"
                        );
                    }

                    // LISTAR INSPEÇÕES
                    case 12 -> {
                        System.out.println("\n===== CONTROLE DE QUALIDADE =====");

                        List<String> inspecoes = qdao.listar();

                        if (inspecoes.isEmpty()) {
                            System.out.println("Nenhuma inspeção cadastrada.");
                        } else {
                            for (String inspecao : inspecoes) {
                                System.out.println("--------------------------------");
                                System.out.println(inspecao);
                            }
                        }
                    }

                    // SAIR
                    case 0 -> {
                        System.out.println("Encerrando o sistema...");
                    }

                    // OPÇÃO INVÁLIDA
                    default -> {
                        System.out.println("Opção inválida!");
                    }
                }

            } catch (NumberFormatException e) {
                System.out.println("Erro: digite um número válido.");
            } catch (Exception e) {
                System.out.println("Erro ao executar operação: " + e.getMessage());
            }

            // Se não escolheu sair, aguarda antes de apresentar o menu novamente.
            if (op != 0) {
                System.out.println("\nPressione ENTER para continuar...");
                sc.nextLine();
            }

        } while (op != 0);

        // Fecha o Scanner ao encerrar o programa.
        sc.close();
    }

    /**
     * Exibe todas as opções disponíveis no sistema.
     */
    private static void exibirMenu() {

        System.out.println("\n========================================");
        System.out.println("       FÁBRICA DE CHOCOLATE");
        System.out.println("========================================");

        System.out.println("1  - Cadastrar matéria-prima");
        System.out.println("2  - Listar matérias-primas");
        System.out.println("3  - Atualizar matéria-prima");
        System.out.println("4  - Excluir matéria-prima");

        System.out.println("----------------------------------------");

        System.out.println("5  - Cadastrar receita");
        System.out.println("6  - Listar receitas");
        System.out.println("7  - Atualizar receita");
        System.out.println("8  - Excluir receita");

        System.out.println("----------------------------------------");

        System.out.println("9  - Registrar lote");
        System.out.println("10 - Listar lotes");
        System.out.println("11 - Inspecionar lote");
        System.out.println("12 - Listar inspeções");

        System.out.println("----------------------------------------");
        System.out.println("0  - Sair");
        System.out.println("========================================");
    }

    /**
     * Lê um número inteiro digitado pelo usuário.
     */
    private static int inteiro() {
        return Integer.parseInt(sc.nextLine());
    }

    /**
     * Lê um número decimal, aceitando ponto ou vírgula.
     */
    private static BigDecimal decimal() {
        return new BigDecimal(sc.nextLine().replace(",", "."));
    }
}
