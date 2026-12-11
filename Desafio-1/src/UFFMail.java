import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class UFFMail {

    public static void geraMail(Aluno aluno) {
        if (!validaAluno(aluno)) {
            return;
        }

        List<String> opcoes = gerarOpcoesEmail(aluno.nome);
        Scanner scanner = new Scanner(System.in);

        String primeiroNome = aluno.nome.split("\\s+")[0];
        System.out.println("\n" + primeiroNome + ", por favor escolha uma das opções abaixo para o seu UFFMail:");
        for (int i = 0; i < opcoes.size(); i++) {
            System.out.println((i + 1) + " - " + opcoes.get(i));
        }

        int escolha = -1;
        while (escolha < 1 || escolha > opcoes.size()) {
            System.out.print("Digite o número da opção desejada: ");
            if (scanner.hasNextInt()) {
                escolha = scanner.nextInt();
            } else {
                scanner.next();
            }
        }

        aluno.uffmail = opcoes.get(escolha - 1);

        System.out.println("\nA criação de seu e-mail (" + aluno.uffmail + ") será feita nos próximos minutos.");
        System.out.println("Um SMS foi enviado para " + aluno.telefone + " com a sua senha de acesso.");
    }

    public static boolean validaAluno(Aluno aluno) {
        if (!aluno.status) {
            System.out.println("Apenas alunos com status 'Ativo' podem criar um UFFMail.");
            return false;
        }

        if (aluno.uffmail != null && !aluno.uffmail.trim().isEmpty()) {
            System.out.println("Este aluno já possui um UFFMail cadastrado: " + aluno.uffmail);
            return false;
        }

        return true;
    }

    private static List<String> gerarOpcoesEmail(String nomeCompleto) {
        String nomeLimpo = nomeCompleto.toLowerCase()
                .replaceAll("[^\\p{ASCII}]","");

        String[] partes = nomeLimpo.split("\\s+");
        String dominio = "@id.uff.br";
        List<String> sugestoes = new ArrayList<>();

        String primeiroNome = partes[0];
        String ultimoSobrenome = partes[partes.length - 1];

        // 1. nome_sobrenome@id.uff.br
        sugestoes.add(primeiroNome + "_" + ultimoSobrenome + dominio);

        // 2. nomesobrenome@id.uff.br
        sugestoes.add(primeiroNome + ultimoSobrenome + dominio);

        // 3. iniciais + ultimo_sobrenome@id.uff.br
        StringBuilder iniciais = new StringBuilder();
        for (int i = 0; i < partes.length - 1; i++) {
            iniciais.append(partes[i].charAt(0));
        }
        sugestoes.add(iniciais + ultimoSobrenome + dominio);

        // 4. primeiro_nome + iniciais_sobrenomes@id.uff.br
        StringBuilder iniciaisSobrenomes = new StringBuilder();
        for (int i = 1; i < partes.length; i++) {
            iniciaisSobrenomes.append(partes[i].charAt(0));
        }
        sugestoes.add(primeiroNome + iniciaisSobrenomes + dominio);

        // 5. nome_meio@id.uff.br (ou sobrenome_nome se não houver nome do meio)
        if (partes.length > 2) {
            sugestoes.add(primeiroNome + "_" + partes[1] + dominio);
        } else {
            sugestoes.add(ultimoSobrenome + "_" + primeiroNome + dominio);
        }

        return sugestoes;
    }
}