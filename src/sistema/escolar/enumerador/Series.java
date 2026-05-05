package sistema.escolar.enumerador;

public enum Series {
    PRIMEIRO(1,"Primeiro ano do fundamental"),
    SEGUNDO(2,"Segundo ano do fundamental"),
    TERCEIRO(3,"Terceiro ano do fundamental"),
    QUARTO(4,"Quarto ano do fundamental"),
    QUINTO(5,"Quinto ano do fundamental"),
    SEXTO(6,"Sexto ano do fundamental"),
    SETIMO(7,"Setimo ano do fundamental"),
    OITAVO(8,"Oitavo ano do fundamental"),
    NONO(9,"Nono ano do fundamental"),
    PRIMEIRO_DO_ENSINO_MEDIO(10,"Primeiro ano do ensino medio"),
    SEGUNDO_DO_ENSINO_MEDIO(11,"Segundo ano do ensino medio"),
    TERCEIRO_DO_ENSINO_MEDIO(12,"Terceiro ano do ensino medio");

    public final int ano;
    public final String nome;

    Series(int ano, String nome) {
        this.ano = ano;
        this.nome=nome;
    }
}
