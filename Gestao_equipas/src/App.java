public class App {
    
    public static void main (String[]  args ) throws Exception{
    
        //System.out.println( ");
        
        Viatura carro = new Viatura();
        carro.setNumerorodas(4);
        carro.setTipo("carro Desportivo");
        carro.setMaxvelocity(120);

        carro.mostraInfo();
    }
}