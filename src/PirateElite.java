//MOUMOU SELMA 21412892

//un pirate elite possede un niveau superieur : 2
public class PirateElite extends Pirate {

    public PirateElite(String n, String p, Terrain t){
        super(n, p, t);
    }

    public double getNiveau(){
        return 2.0;
    }

    public String toString(){
        return super.toString().replace("Pirate", "PirateElite");
    }
}
