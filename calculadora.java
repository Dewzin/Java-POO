import java.util.Scanner;

public class Exercicios {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n=== MENU DE EXERCÍCIOS ===");
            System.out.println("1 - Soma de quatro números inteiros");
            System.out.println("2 - Média aritmética de três notas");
            System.out.println("3 - Média ponderada de três notas");
            System.out.println("4 - Novo salário com aumento de 25%");
            System.out.println("5 - Salário com percentual de aumento");
            System.out.println("6 - Salário com gratificação e imposto");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1 -> somaQuatroNumeros(scanner);
                case 2 -> mediaAritmetica(scanner);
                case 3 -> mediaPonderada(scanner);
                case 4 -> salarioComAumentoFixo(scanner);
                case 5 -> salarioComPercentual(scanner);
                case 6 -> salarioComGratificacao(scanner);
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Não entendi. Tente novamente.");
            }
        } while (opcao != 0);

        scanner.close();
    }

    // 1. 
    public static void somaQuatroNumeros(Scanner scanner) {
        int[] numeros = new int[4];
        int soma = 0;

        for (int i = 0; i < 4; i++) {
            System.out.printf("Digite o %dº número inteiro: ", i+1);
            numeros[i] = scanner.nextInt();
            soma += numeros[i];
        }

        System.out.printf("A soma dos números é: %d%n", soma);
    }

    // 2. 
    public static void mediaAritmetica(Scanner scanner) {
        double[] notas = new double[3];
        double soma = 0;

        for (int i = 0; i < 3; i++) {
            System.out.printf("Digite a nota %d: ", i+1);
            notas[i] = scanner.nextDouble();
            soma += notas[i];
        }

        double media = soma / 3;
        System.out.printf("A média aritmética das notas é: %.2f%n", media);
    }

    // 3. 
    public static void mediaPonderada(Scanner scanner) {
        double[] notas = new double[3];
        int[] pesos = new int[3];
        int somaPesos = 0;
        double resultado = 0;

        for (int i = 0; i < 3; i++) {
            System.out.printf("Digite a nota %d: ", i+1);
            notas[i] = scanner.nextDouble();

            System.out.printf("Digite o peso da nota %d: ", i+1);
            pesos[i] = scanner.nextInt();

            resultado += notas[i] * pesos[i];
            somaPesos += pesos[i];
        }

        resultado /= somaPesos;
        System.out.printf("A média ponderada das notas é: %.2f%n", resultado);
    }

    // 4. 
    public static void salarioComAumentoFixo(Scanner scanner) {
        System.out.print("Digite o salário do funcionário: ");
        double salario = scanner.nextDouble();

        double novoSalario = salario * 1.25;
        System.out.printf("O novo salário com aumento de 25%% é: R$ %.2f%n", novoSalario);
    }

    // 5. 
    public static void salarioComPercentual(Scanner scanner) {
        System.out.print("Digite o salário do funcionário: ");
        double salario = scanner.nextDouble();

        System.out.print("Digite o percentual de aumento (%): ");
        double percentual = scanner.nextDouble();

        double aumento = salario * (percentual / 100);
        double novoSalario = salario + aumento;

        System.out.printf("O valor do aumento é: R$ %.2f%n", aumento);
        System.out.printf("O novo salário é: R$ %.2f%n", novoSalario);
    }

    // 6. 
    public static void salarioComGratificacao(Scanner scanner) {
        System.out.print("Digite o salário do funcionário: ");
        double salarioBase = scanner.nextDouble();

        double gratificacao = salarioBase * 0.05;
        double imposto = salarioBase * 0.07;

        double salarioFinal = salarioBase + gratificacao - imposto;

        System.out.printf("O salário a receber é: R$ %.2f%n", salarioFinal);
    }
}