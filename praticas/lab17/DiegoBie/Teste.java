import java.util.Date;

public class Teste {
    
    public static void itemInfo(Biblioteca item){
            if(item instanceof Filme){
                Filme itemNovo = (Filme) item;
                System.out.println(itemNovo.toString());
            } else if(item instanceof Software){
                Software itemNovo = (Software) item;
                System.out.println(itemNovo.toString());
            }
    }
    public static void main(String[] args) {
        Biblioteca item1 = new Filme(1,1, "os farofeiros", "sim", "Tarantino", new Date(), "Sony");
        Gravacao item2 = new Software(2,2, "Spotify", "nao", 2, "mobile");
        System.out.println("TESTANDO OBJETO FILME:");
        itemInfo(item1);
        System.out.println("TESTANDO OBJETO SOFTWARE::");
        itemInfo(item2);
    }
}
