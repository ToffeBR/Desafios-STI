import java.util.Scanner;


void main() {
    Scanner scanner = new Scanner(System.in);
    System.out.println("Insira a matricula:");
    String matricula = scanner.next();
    Aluno aluno = CSV_reader.acha_por_matricula(matricula);
    if (aluno != null) {
        UFFMail.geraMail(aluno);
    } else {
        System.out.println("Aluno não encontrado.");
    }
}