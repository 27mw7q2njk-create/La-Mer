//MOUMOU SELMA 21412892

//un pirate simple possede un niveau de 1
public class Pirate extends Agent {

    public int prime;
    public static int cpt = 0;

    public Pirate(String n, String p, Terrain t){
        super(n, p, t);
        prime = (int)(Math.random() * 1000000) + 10000;
        cpt++;
    }

    public Pirate(Pirate autre){
        super(autre);
        this.prime = autre.prime;
    }

    public double getNiveau(){
        return 1.0;
    }

    public String toString(){
        return super.toString() + " [Pirate, prime=" + prime + "]";
    }
}
