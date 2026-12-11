public class Aluno {
    String nome;
    String matricula;
    String telefone;
    String email;
    String uffmail;
    boolean status;

    public Aluno(String[] atributos) {
        this.nome = atributos[0];
        this.matricula = atributos[1];
        this.telefone = atributos[2];
        this.email = atributos[3];
        this.uffmail = atributos[4];
        this.status = atributos[5].equals("Ativo");
    }
}
