package sistema.escolar.objects;

public class Aluno {
    private String nome;
    private byte idade;
    private static long contador=0;
    private long id;
    private String serieDoAluno;
    private char turmaDoAluno;
    private double notaPrimeiraUnidade;
    private double notaSegundaUnidade;
    private double notaTerceiraUnidade;

    public Aluno(String nome, byte idade,double notaPrimeiraUnidade, double notaSegundaUnidade, double notaTerceiraUnidade, String serieDoAluno, char turmaDoAluno) {
        this.nome = nome;
        this.idade = idade;
        contador++;
        this.id =contador;
        this.notaPrimeiraUnidade = notaPrimeiraUnidade;
        this.notaSegundaUnidade = notaSegundaUnidade;
        this.notaTerceiraUnidade = notaTerceiraUnidade;
        this.serieDoAluno = serieDoAluno;
        this.turmaDoAluno = turmaDoAluno;
    }

    public String getNome() {
        return nome;
    }

    public long getId() {
        return id;
    }

    public byte getIdade() {
        return idade;
    }

    public double getNotaPrimeiraUnidade() {
        return notaPrimeiraUnidade;
    }

    public double getNotaSegundaUnidade() {
        return notaSegundaUnidade;
    }

    public double getNotaTerceiraUnidade() {
        return notaTerceiraUnidade;
    }

    @Override
    public String toString() {
        return "Aluno{" +
                "nome='" + nome + '\'' +
                ", idade=" + idade +
                ", id=" + id +
                ", serie Do Aluno='" + serieDoAluno + '\'' +
                ", turma Do Aluno=" + turmaDoAluno +
                ", nota da Primeira Unidade=" + notaPrimeiraUnidade +
                ", nota da Segunda Unidade=" + notaSegundaUnidade +
                ", nota da Terceira Unidade=" + notaTerceiraUnidade +
                '}';
    }
}
