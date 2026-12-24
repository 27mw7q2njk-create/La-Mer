//MOUMOU SELMA 21412892

import java.util.ArrayList;

public abstract class Agent implements Deplacement{

    protected Terrain terrain;
    public String nom;
    public String prenom;
    protected double vie;
    protected int ligne;
    protected int colonne;
    protected static int tourGlobal = 0;
    public static int vie_depart = 3;
    public static double bonus_fruit = 0.5;
    public static double bonus_poisson = 1.0;

    public Agent(String n, String p, Terrain t){
        terrain = t;
        nom = n;
        prenom = p;
        vie = vie_depart;
        ligne = 0;
        colonne = 0;
    }
    public Agent(Agent a){
        this.terrain = a.terrain;
        this.nom = a.nom;
        this.prenom = a.prenom;
        this.vie = a.vie;
        this.ligne = a.ligne;
        this.colonne = a.colonne;
    }
    public int distance(int lig, int col){
        return Math.abs( ligne -lig )+ Math.abs( colonne - col);
    }

    public void seDeplacer(int lig, int col){
        ligne = lig;
        colonne = col;
    }
    // ramasse la ressource sur la case courante
    public void ramasser(){
        Ressource r = terrain.getCase(ligne, colonne);

        if(r !=null){
            if(r instanceof Fruit){
                vie = vie + bonus_fruit;
                System.out.println(prenom + " " + nom + " ramasse un fruit, vie = " + vie);
            }else if(r instanceof Poisson){
                vie = vie + bonus_poisson;
                System.out.println(prenom + " " + nom + " ramasse un poisson, vie = " + vie);
            }else{
                System.out.println(prenom + " " + nom + " ne peut pas ramasser " + r);
            }

            if(!(r instanceof Ile)){
                terrain.viderCase(ligne, colonne);
            }
        }
    }
    //verifie si l'agent est vivant
    public boolean isDead(){
        if(vie <= 0){
            return true;
        }else{
            return false;
        }
    }
    //affiche le nombre de vie restante de l'agent 
    public String lifeLeft(){
        if(this.isDead()){
            return prenom + " " + nom + " est mort";
        }else {
            return prenom + " " + nom + " a " + vie + " vie(s)";
        }
    }
    //appel differentes methodes gagner propres a chaques agents
    public void combat(Agent a){
        System.out.println(prenom + " " + nom + " combat contre " + a.prenom + " " + a.nom);
        //le niveau de plus ou moin élevé de l'agent augmente ses chances de gagner 
        double score1 = this.getNiveau() + Math.random() * 10;
        double score2 = a.getNiveau() + Math.random() * 10;

        if(score1 > score2){
            System.out.println(prenom + " " + nom + " a gagne !");
            this.gagner(a);
            a.perdu(this);
        } else if(score2 > score1){
            System.out.println(a.prenom + " " + a.nom + " a gagne !");
            a.gagner(this);
            this.perdu(a);
        }else {
            System.out.println("match nul");
        }
        tourGlobal++;
    }

    public void perdu(Agent a){
        vie = vie - 1;
        System.out.println(lifeLeft());
    }

    public void gagner(Agent a){
    }
    public abstract double getNiveau();

    public String toString(){
        return prenom + " " + nom + " (vie=" + vie + ", niveau=" + getNiveau() + ")";
    }
}