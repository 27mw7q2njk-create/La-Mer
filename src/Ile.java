//MOUMOU SELMA 21412892

//parmis les iles, une seule possede le one piece 
//quand un chasseur et un pirate se retrouvent sur une ile, ils se battent 
public class Ile extends Ressource {

    public String nomIle;
    private boolean onePiece;
    public static int cpt = 0;

    public Ile(String nom){
        super("ile", 0);
        nomIle = nom;
        onePiece = false;
        cpt++;
    }

    public boolean possedeOnePiece(){
        return onePiece;
    }

    public void setOnePiece(boolean b){
        onePiece = b;
    }

    public String toString(){
        if(onePiece == true){
            return "Ile(" + nomIle + " -> ONE PIECE ICI)";
        }else{
            return "Ile(" + nomIle + ")";
        }
    }
}
