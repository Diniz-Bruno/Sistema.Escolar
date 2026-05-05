package sistema.escolar.objects;
import sistema.escolar.enumerador.Series;

import java.util.ArrayList;
import java.util.List;
public class Serie {
    Series niveis;
    List<Turma> turmas=new ArrayList<>();

    public Serie(Series niveis){
        this.niveis = niveis;
        this.turmas.add(new Turma('A',niveis.nome));
        this.turmas.add(new Turma('B',niveis.nome));
        this.turmas.add(new Turma('C',niveis.nome));
    }

    public Aluno searchIdWithTurma(long idBuscado) {
       for (Turma turmaAtual:turmas) {
           Aluno possivelAluno = turmaAtual.searchIdWithStudent(idBuscado);
           if (possivelAluno != null) {
               return possivelAluno;
           }
       }
        return null;
    }
    public static String convertor(int ano) {
        for (Series series : Series.values()) {
            if (series.ano == ano+1) {
                return series.nome;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return  "Aluno{Serie=" + niveis.nome+ turmas.toString();
    }
}