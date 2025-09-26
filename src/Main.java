import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Aluno aluno = new Aluno("Joao",1234);
        Aluno aluno2 = new Aluno();


        // Entrada de dados
        System.out.println("Digite o nome do aluno:");
        String nome = sc.nextLine();
        aluno.setNome(nome);

        System.out.println("Digite a idade do aluno:");
        aluno.setIdade(sc.nextInt());

        System.out.println("Digite a primeira nota:");
        aluno.setNota1(sc.nextDouble());

        System.out.println("Digite a segunda nota:");
        aluno.setNota2(sc.nextDouble());

        System.out.println("Digite a terceira nota:");
        aluno.setNota3(sc.nextDouble());

        // Cálculo e saída
        aluno.calcularMedia();


        System.out.println("\n--- Resultado ---");
        System.out.println("Nome: " + aluno.getNome());
        System.out.println("Matricula: " + aluno.getMatricula());
        System.out.println("Idade: " + aluno.getIdade());
        System.out.printf("Média: %.2f\n", aluno.getMedia());

        sc.close();
    }
}
