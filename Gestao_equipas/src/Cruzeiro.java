public class Cruzeiro extends Barco {

    private int numerodequartos = 12;
    private int numerodepisos = 2;
    private String nomedocruzeiro = "muamba";

    public void setNumerodequartos(int numerodequartos) {
        this.numerodequartos = numerodequartos;
    }

    public void setNumerodepisos(int numerodepisos) {
        this.numerodepisos = numerodepisos;
    }

    public void setNomedocruzeiro(String nomedocruzeiro) {
        this.nomedocruzeiro = nomedocruzeiro;
    }

    public int getNumerodequartos() {
        return numerodequartos;
    }

    public int getNumerodepisos() {
        return numerodepisos;
    }

    public String getNomedocruzeiro() {
        return nomedocruzeiro;
    }

    public void mostraInfoCruzeiro() {
        System.out.println("número de quartos: " + getNumerodequartos());
        System.out.println("número de pisos: " + getNumerodepisos());
        System.out.println("nome do cruzeiro: " + getNomedocruzeiro());
    }
}
