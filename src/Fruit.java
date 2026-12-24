//MOUMOU SELMA 21412892


//les fruit sont une ressources statique et font gagner 0.5 vie a un agent quand il le ramasse
public class Fruit extends Ressource {

    public Fruit(int q){
        super("fruit", q);
    }

    public String toString(){
        return "Fruit(quantite=" + getQuantite() + ")";
    }
}
