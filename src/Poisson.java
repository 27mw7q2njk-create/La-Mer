//MOUMOU SELMA 21412892

//les poissons sont des ressources dynamiques car ils se reproduisent et leur quantite augmentent
//les poissons accorde un bonus de vie superieur a celui des fruit : 1 lorsqu'ils sont ramassés
public class Poisson extends Ressource {

    public Poisson(int q){
        super("poisson", q);
    }

    public void evoluer(){
        double r = Math.random();
        if (r < 0.3) {
            if(getQuantite() < 5){
                setQuantite(getQuantite() + 1);
                System.out.println("un banc de poissons se reproduit ! quantite = " + getQuantite());
            }
        }
    }

    public String toString(){
        return "Poisson(quantite=" + getQuantite() + ")";
    }
}
