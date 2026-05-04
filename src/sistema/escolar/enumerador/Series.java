package sistema.escolar.enumerador;

public enum Series {
    PRIMEIRO(1),
    SEGUNDO(2),
    TERCEIRO(3),
    QUARTO(4),
    QUINTO(5),
    SEXTO(6),
    SETIMO(7),
    OITAVO(8),
    NONO(9),
    PRIMEIRO_DO_ENSINO_MEDIO(10),
    SEGUNDO_DO_ENSINO_MEDIO(11),
    TERCEIRO_DO_ENSINO_MEDIO(12);

    public int ano;

    Series(int ano) {
        this.ano = ano;
    }
}
