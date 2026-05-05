package sistema.escolar.objects;
import sistema.escolar.enumerador.Series;
import java.util.ArrayList;
import java.util.List;

public class Escola {
     public List<Serie> listasDeSerie=new ArrayList<>();

     public Escola() {
          for (int i = 0; i <Series.values().length; i++) {
               this.listasDeSerie.add(new Serie(Series.values()[i]));
          }
     }

     public void matricularAluno(int numSerie,char turma, String nome, byte idade, double n1, double n2, double n3) {
          if (turma=='A'){
               this.listasDeSerie.get(numSerie).turmas.getFirst().addStuded(nome, idade, n1, n2, n3,Serie.convertor(numSerie),turma);
               System.out.println("Aluno matriculado");
          } else if (turma=='B') {
               this.listasDeSerie.get(numSerie).turmas.get(1).addStuded(nome, idade, n1, n2, n3,Serie.convertor(numSerie),turma);
               System.out.println("Aluno matriculado");
          }else if (turma=='C'){
               this.listasDeSerie.get(numSerie).turmas.get(2).addStuded(nome, idade, n1, n2, n3,Serie.convertor(numSerie),turma);
               System.out.println("Aluno matriculado");
          }else{
               System.out.println("Aluno não foi matriculado");
          }

     }
     public Aluno searchIdWithSerie(long idBuscado) {
          for (Serie serie : listasDeSerie) {
               Aluno possivelAluno = serie.searchIdWithTurma(idBuscado);
               if (possivelAluno != null) {
                    return possivelAluno;
               }
          }
          return null;
     }


     public void relatorioporID(long id){
          Aluno aluno=this.searchIdWithSerie(id);
          if(aluno!=null){
               System.out.println(aluno);
          }else{
               System.out.println("ID não encontrado");
          }
     }

     public double media(long id) {
          Aluno avaliado = this.searchIdWithSerie(id);
          if (avaliado != null) {
               return (avaliado.getNotaPrimeiraUnidade() + avaliado.getNotaSegundaUnidade() + avaliado.getNotaTerceiraUnidade()) / 3.0D;

          }else{
               return -1;
          }
     }

     @Override
     public String toString() {
          return listasDeSerie.toString();
     }
}
