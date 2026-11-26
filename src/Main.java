import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Colaborador[] listaColaboradores = new Colaborador[100];
        int totalColaboradores = 0;
        int opcao;

        do {
            System.out.println("\n===== SISTEMA DE GESTÃO DE COLABORADORES =====");
            System.out.println("1 - Cadastrar Colaborador Padrão");
            System.out.println("2 - Cadastrar Colaborador Comissionado");
            System.out.println("3 - Cadastrar Colaborador de Produção");
            System.out.println("4 - Listar todos os colaboradores");
            System.out.println("5 - Buscar colaborador por matrícula");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    if (totalColaboradores < listaColaboradores.length) {
                        System.out.print("Número de matrícula: ");
                        int matPadrao = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Nome completo: ");
                        String nomePadrao = sc.nextLine();

                        System.out.print("Salário base: ");
                        double salPadrao = sc.nextDouble();
                        sc.nextLine();

                        ColaboradorPadrao cp = new ColaboradorPadrao(matPadrao, nomePadrao, salPadrao);
                        listaColaboradores[totalColaboradores] = cp;
                        totalColaboradores++;
                        System.out.println("Colaborador Padrão cadastrado com sucesso!");
                    } else {
                        System.out.println("Limite máximo de cadastros atingido!");
                    }
                    break;

                case 2:
                    if (totalColaboradores < listaColaboradores.length) {
                        System.out.print("Número de matrícula: ");
                        int matCom = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Nome completo: ");
                        String nomeCom = sc.nextLine();

                        System.out.print("Salário base: ");
                        double salCom = sc.nextDouble();

                        System.out.print("Valor total de vendas: ");
                        double vendas = sc.nextDouble();

                        System.out.print("Percentual de comissão (%): ");
                        double percentual = sc.nextDouble();
                        sc.nextLine();

                        ColaboradorComissionado cc = new ColaboradorComissionado(matCom, nomeCom, salCom, vendas, percentual);
                        listaColaboradores[totalColaboradores] = cc;
                        totalColaboradores++;
                        System.out.println("Colaborador Comissionado cadastrado com sucesso!");
                    } else {
                        System.out.println("Limite máximo de cadastros atingido!");
                    }
                    break;

                case 3:
                    if (totalColaboradores < listaColaboradores.length) {
                        System.out.print("Número de matrícula: ");
                        int matProd = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Nome completo: ");
                        String nomeProd = sc.nextLine();

                        System.out.print("Salário base: ");
                        double salProd = sc.nextDouble();

                        System.out.print("Quantidade de peças produzidas: ");
                        int pecas = sc.nextInt();

                        System.out.print("Valor por peça: ");
                        double valorPeca = sc.nextDouble();
                        sc.nextLine();

                        ColaboradorProducao cprod = new ColaboradorProducao(matProd, nomeProd, salProd, pecas, valorPeca);
                        listaColaboradores[totalColaboradores] = cprod;
                        totalColaboradores++;
                        System.out.println("Colaborador de Produção cadastrado com sucesso!");
                    } else {
                        System.out.println("Limite máximo de cadastros atingido!");
                    }
                    break;

                case 4:
                    if (totalColaboradores == 0) {
                        System.out.println("Nenhum colaborador cadastrado.");
                    } else {
                        System.out.println("\n=== LISTA DE COLABORADORES ===");
                        for (int i = 0; i < totalColaboradores; i++) {
                            listaColaboradores[i].exibirDados();
                            System.out.println("------------------------------");
                        }
                    }
                    break;

                case 5:
                    if (totalColaboradores == 0) {
                        System.out.println("Nenhum colaborador cadastrado.");
                    } else {
                        System.out.print("Digite a matrícula para busca: ");
                        int matBusca = sc.nextInt();
                        sc.nextLine();
                        boolean encontrado = false;

                        for (int i = 0; i < totalColaboradores; i++) {
                            Colaborador c = listaColaboradores[i];
                            if (c.getMatricula() == matBusca) {
                                System.out.println("\n=== COLABORADOR ENCONTRADO ===");
                                c.exibirDados();
                                encontrado = true;
                                break;
                            }
                        }

                        if (!encontrado) {
                            System.out.println("Colaborador com matrícula " + matBusca + " não encontrado.");
                        }
                    }
                    break;

                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;

                default:
                    System.out.println("Opção inválida! Tente novamente.");
                    break;
            }
        } while (opcao != 0);

        sc.close();
    }
}