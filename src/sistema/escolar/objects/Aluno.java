package sistema.escolar.objects;

public class Aluno {
    private String nome;
    private byte idade;
    private static long contador=0;
    private long id;
    private double notaPrimeiraUnidade;
    private double notaSegundaUnidade;
    private double notaTerceiraUnidade;

    public Aluno(String nome, byte idade, double notaPrimeiraUnidade, double notaSegundaUnidade, double notaTerceiraUnidade) {
        this.nome = nome;
        this.idade = idade;
        contador++;
        this.id =contador;
        this.notaPrimeiraUnidade = notaPrimeiraUnidade;
        this.notaSegundaUnidade = notaSegundaUnidade;
        this.notaTerceiraUnidade = notaTerceiraUnidade;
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
                ", notaPrimeiraUnidade=" + notaPrimeiraUnidade +
                ", notaSegundaUnidade=" + notaSegundaUnidade +
                ", notaTerceiraUnidade=" + notaTerceiraUnidade +
                '}';
    }
}
