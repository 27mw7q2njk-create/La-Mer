//MOUMOU SELMA 21412892


//les chasseurs elites ont un niveau superieur : 2
public class ChasseurPrimeElite extends ChasseurPrime {

    public ChasseurPrimeElite(String n, String p, Terrain t){
        super(n, p, t);
    }

    public double getNiveau(){
        return 2.0;
    }

    public String toString(){
        return super.toString().replace("ChasseurPrime", "ChasseurPrimeElite");
    }
}
