import java.io.IOException;
import java.util.Scanner;
import java.io.File;

public class CSV_reader {

    public static Aluno acha_por_matricula(String matricula) {
        String filePath = "Desafio-1/data/alunos.csv";
        try (Scanner scanner = new Scanner(new File(filePath))) {
            if (scanner.hasNextLine()) {
                scanner.nextLine();
            }
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] atributos = line.split(",");
                Aluno aluno = new Aluno(atributos);
                if (aluno.matricula.equals(matricula)) {
                    return aluno;
                }
            }
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
        return null;
    }

}
