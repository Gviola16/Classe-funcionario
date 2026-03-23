import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

        public static void main(String[] args) {
                Scanner teclado = new Scanner(System.in);
                List<Funcionario> funcionarios = new ArrayList<>();

                System.out.println("=== Cadastro de Funcionários ===");

                for (int i = 1; i <= 2; i++) {
                        System.out.println("\nFuncionário " + i + ":");

                        System.out.print("Primeiro nome: ");
                        String nome = teclado.nextLine();

                        System.out.print("Sobrenome: ");
                        String sobrenome = teclado.nextLine();

                        System.out.print("Salário: ");
                        double salario = teclado.nextDouble();
                        teclado.nextLine(); // limpar buffer

                        Funcionario f = new Funcionario(nome, sobrenome, salario);
                        funcionarios.add(f);
                }

                System.out.println("\n=== Funcionários cadastrados ===");
                funcionarios.forEach(System.out::println);

                // Aplicando aumento
                System.out.print("\nDigite a porcentagem de aumento: ");
                double aumento = teclado.nextDouble();

                for (Funcionario f : funcionarios) {
                        f.aplicarAumento(aumento);
                }

                System.out.println("\n=== Após aumento ===");
                funcionarios.forEach(System.out::println);

                // Estatística simples (extra pra deixar mais interessante)
                double media = funcionarios.stream()
                        .mapToDouble(Funcionario::getSalario)
                        .average()
                        .orElse(0.0);

                System.out.printf("\nMédia salarial: R$ %.2f\n", media);

                teclado.close();
        }
}