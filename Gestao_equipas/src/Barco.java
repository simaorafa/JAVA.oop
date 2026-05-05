public class Barco extends Viatura {

    private boolean tempiscina;

 public Barco (){
    super(0, "Barco", 0, "");
 }
 public boolean isTempiscina(){
    return tempiscina;
 }
 @Override 
 public void mostraInfo(){
    System.out.println("tipo: " + getTipo());
    System.out.println("tem piscina: " + isTempiscina());
    System.out.println("matricula: " + getMatricula());
    System.out.println("velocidade máxima: " + getMaxvelocity());
    System.out.println("número de rodas: " + getNumerorodas());
 }
}
