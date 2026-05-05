package sistema.escolar.main;
import sistema.escolar.metodos.Menu;
import sistema.escolar.objects.Escola;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Escola SALESIANO=new Escola();
        Scanner input= new Scanner(System.in);
        boolean eleContinou=true;
        int option;
        int serie;
        long id;
        char turma;
        String nome;
        byte idade;
        double n1,n2,n3;
        while (eleContinou){
            eleContinou=false;
            Menu.menu();
            System.out.print("sua escolha:");
            option=input.nextInt();
            switch (option){
                case 1:
                    System.out.println("em qual serie irá acrescentar?");
                    serie=input.nextInt();
                    input.nextLine();
                    serie-=1;
                    System.out.println("em qual turma irá acrescentar?");
                    turma=input.next().charAt(0);
                    input.nextLine();
                    System.out.println("Qual é o nome?");
                    nome=input.nextLine();
                    System.out.println("qual idade dele?");
                    idade= input.nextByte();
                    input.nextLine();
                    System.out.println("nota da primeira prova");
                    n1=input.nextDouble();
                    input.nextLine();
                    System.out.println("nota da segunda prova");
                    n2=input.nextDouble();
                    input.nextLine();
                    System.out.println("nota da terceira prova");
                    n3=input.nextDouble();
                    input.nextLine();
                    SALESIANO.matricularAluno(serie,turma,nome,idade,n1,n2,n3);
                    eleContinou=true;
                    break;
                case 2:

                    System.out.println("em qual id ira procurar?");
                    id=input.nextLong();
                    input.nextLine();
                    SALESIANO.relatorioporID(id);
                    eleContinou=true;
                    break;
                case 3:
                    System.out.println("em qual id ira calcular a media?");
                    id=input.nextLong();
                    input.nextLine();
                    double media=SALESIANO.media(id);
                    if(media>0){
                        System.out.printf("media sera: %.2f%n",media);
                    }else{
                        System.out.println("ID não encontrado");
                    }
                    eleContinou=true;
                    break;
                case 4:
                    System.out.println("saindo do sistema");
                    input.close();
                    break;
            }
        }
    }
}
