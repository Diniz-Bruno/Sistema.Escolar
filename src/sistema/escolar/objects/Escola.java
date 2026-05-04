package sistema.escolar.objects;


public class Escola {
     public Serie[] listasDeSerie;

     public Escola() {

          this.listasDeSerie = new Serie[12];

          for (int i = 0; i < listasDeSerie.length; i++) {
               this.listasDeSerie[i] = new Serie();
          }
     }
     public void matricularAluno(int numSerie,char turma, String nome, byte idade, double n1, double n2, double n3) {
          if (turma=='A'){
               this.listasDeSerie[numSerie].A.addStuded(nome, idade, n1, n2, n3);
               System.out.println("Aluno matriculado");
          } else if (turma=='B') {
               this.listasDeSerie[numSerie].B.addStuded(nome, idade, n1, n2, n3);
               System.out.println("Aluno matriculado");
          }else if (turma=='C'){
               this.listasDeSerie[numSerie].C.addStuded(nome, idade, n1, n2, n3);
               System.out.println("Aluno matriculado");
          }else{
               System.out.println("Aluno não foi matriculado");
          }

     }
     public Aluno procurarPorId(long idBuscado) {

          for (Serie serie : listasDeSerie) {

               Turma[] turmas = {serie.A, serie.B, serie.C};

               for (Turma turma : turmas) {

                    for (Aluno aluno : turma.alunos) {
                         if (aluno.getId() == idBuscado) {
                              return aluno;
                         }
                    }
               }
          }
          return null;
     }

     public void relatorioporID(long id){
          System.out.println(procurarPorId(id));
     }
     public double media(long id) {
          Aluno avaliado = this.procurarPorId(id);
          if (avaliado != null) {
               return (avaliado.getNotaPrimeiraUnidade() + avaliado.getNotaSegundaUnidade() + avaliado.getNotaTerceiraUnidade()) / 3.0D;

          }else{
               return 0;
          }
     }
}
