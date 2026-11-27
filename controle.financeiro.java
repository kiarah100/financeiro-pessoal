import java.util.Scanner;

public class ControleFinanceiro {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        // Variáveis principais do sistema
        double saldoAtual = 0.00;
        double totalReceitas = 0.00;
        double totalDespesas = 0.00;
        String historicoDespesas = ""; // Guarda o texto das despesas pagas

        // Variáveis da meta financeira
        String descricaoMeta = "Nenhuma definida";
        double valorObjetivoMeta = 0.00;
        double valorAcumuladoMeta = 0.00;

        int opcao = 0;

        // Loop principal do menu
        while (opcao != 6) {
            System.out.println("\n=== CONTROLE FINANCEIRO ===");
            System.out.println("1. Definir / Adicionar Salário (Receita)");
            System.out.println("2. Registrar Pagamento de Despesa");
            System.out.println("3. Configurar Meta Financeira");
            System.out.println("4. Guardar Dinheiro para a Meta");
            System.out.println("5. Consultar Resumo Financeiro");
            System.out.println("6. Encerrar Sistema");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();

            if (opcao == 1) {
                System.out.println("Qual o valor da receita/salário? (Coloque em números)");
                double salario = sc.nextDouble();

                if (salario > 0) {
                    saldoAtual = saldoAtual + salario;
                    totalReceitas = totalReceitas + salario;
                    System.out.printf("Adicionado! Saldo atual: R$ %.2f%n", saldoAtual);
                } else {
                    System.out.println("Erro: O valor deve ser maior que zero.");
                }

            } else if (opcao == 2) {
                sc.nextLine(); // Limpa o "Enter" que sobrou do nextInt()
                System.out.println("Descrição da despesa (ex: Aluguel):");
                String desc = sc.nextLine();

                System.out.println("Valor da despesa:");
                double valorDespesa = sc.nextDouble();

                if (valorDespesa <= 0) {
                    System.out.println("Erro: O valor deve ser maior que zero.");
                } else if (valorDespesa > saldoAtual) {
                    System.out.println("Saldo insuficiente para pagar essa despesa!");
                } else {
                    saldoAtual = saldoAtual - valorDespesa;
                    totalDespesas = totalDespesas + valorDespesa;
                    historicoDespesas += String.format("- %s : R$ %.2f%n", desc, valorDespesa);
                    System.out.println("Despesa paga com sucesso!");
                }

            } else if (opcao == 3) {
                // Próximo passo: pedir descrição e valorObjetivoMeta
                System.out.println("Implementar configuração da meta aqui...");

            } else if (opcao == 4) {
                // Próximo passo: validar saldo e somar em valorAcumuladoMeta
                System.out.println("Implementar depósito na meta aqui...");

            } else if (opcao == 5 || opcao == 6) {
                System.out.println("\n==================================================");
                System.out.println("RELATÓRIO FINANCEIRO");
                System.out.println("==================================================");
                System.out.printf("Receita Total : R$ %.2f%n", totalReceitas);
                System.out.println("DESPESAS PAGAS:");
                System.out.print(historicoDespesas.isEmpty() ? "Nenhuma\n" : historicoDespesas);
                System.out.printf("Total de Despesas : R$ %.2f%n", totalDespesas);
                System.out.printf("SALDO DISPONÍVEL EM CONTA : R$ %.2f%n", saldoAtual);
                System.out.println("==================================================");
            } else {
                System.out.println("Opção inválida! Digite um número de 1 a 6.");
            }
