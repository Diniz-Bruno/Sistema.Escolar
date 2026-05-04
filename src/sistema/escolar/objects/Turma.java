package sistema.escolar.objects;
import java.util.ArrayList;
import java.util.List;
public class Turma {
    public  List<Aluno> alunos=new ArrayList<>();

    public void addStuded(String nome, byte idade, double notaPrimeiraUnidade, double notaSegundaUnidade, double notaTerceiraUnidade){
        alunos.add(new Aluno(nome,idade,notaPrimeiraUnidade,notaSegundaUnidade,notaTerceiraUnidade));
    }

}
