package sistema.escolar.objects;
import sistema.escolar.enumerador.Series;

import java.util.ArrayList;
import java.util.List;
public class Turma {
    public List<Aluno> alunos = new ArrayList<>();
    private char turma;
    private String serieDaturma;

    public Turma(char turma, String serieDaturma) {
        this.turma = turma;
        this.serieDaturma=serieDaturma;
    }

    public void addStuded(String nome, byte idade, double notaPrimeiraUnidade, double notaSegundaUnidade, double notaTerceiraUnidade, String serieDaturma, char turma) {
        alunos.add(new Aluno(nome, idade, notaPrimeiraUnidade, notaSegundaUnidade, notaTerceiraUnidade, serieDaturma,turma));
    }

    public Aluno searchIdWithStudent(long idBuscado) {
        for (Aluno aluno : alunos) {
            if (idBuscado == aluno.getId()) {
                return aluno;
            }
        }
        return null;
    }

    public char getTurma() {
        return turma;
    }

}