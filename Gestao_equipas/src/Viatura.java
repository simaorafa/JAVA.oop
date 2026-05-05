public class Viatura {
    int Maxvelocity = 60;
    String tipo = "roxo";
    int numerorodas = 4;
    String matricula = "22-22-22";

    public Viatura (){
        }

    public int getMaxvelocity() {
        return Maxvelocity;
    }

    public void setMaxvelocity(int maxvelocity) {
        this.Maxvelocity = maxvelocity;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getNumerorodas() {
        return numerorodas;
    }

    public void setNumerorodas(int numerorodas) {
        this.numerorodas = numerorodas;

    }

    
        public Viatura(int maxvelocity, String tipo, int numerorodas, String matricula) {
        Maxvelocity = maxvelocity;
        this.tipo = tipo;
        this.numerorodas = numerorodas;
        this.matricula = matricula;
    }

        public Viatura(int maxvelocity, String tipo, int numerorodas) {
        Maxvelocity = maxvelocity;
        this.tipo = tipo;
        this.numerorodas = numerorodas;
    }
    void mostraInfo (){
        System.out.println("Info do carro: \n Tipo viatura:" + tipo + "\n numRodas: " + numerorodas + "\n velMax. " + Maxvelocity);
    }
}
