//MOUMOU SELMA 21412892

import java.util.ArrayList;
// un chasseur simple a un niveau de 1
public class ChasseurPrime extends Agent {

    public ArrayList<Integer> listePrimes;

    public ChasseurPrime(String n, String p, Terrain t){
        super(n, p, t);
        listePrimes = new ArrayList<Integer>();
    }
    public ChasseurPrime(ChasseurPrime autre){
        super(autre);
        this.listePrimes = new ArrayList<Integer>(autre.listePrimes);
    }

    public double getNiveau(){
        return 1.0;
    }
    //les chasseurs recuperent la prime du pirate quand ils gagnent
    public void gagner(Agent a){
        if(a instanceof Pirate){
            Pirate p = (Pirate) a;
            listePrimes.add(p.prime);
            System.out.println(prenom + " " + nom + " recupere la prime de " + p.prime + " Berry");
            
        }
    }

    public int totalPrimes(){
        int total = 0;
        for (int i = 0; i < listePrimes.size(); i++){
            total = total + listePrimes.get(i);
        }
        return total;
    }

    public String toString(){
        return super.toString() + " [ChasseurPrime, primes=" + totalPrimes() + " Berry]";
    }
}
