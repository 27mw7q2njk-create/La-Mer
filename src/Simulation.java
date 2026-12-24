//MOUMOU SELMA 21412892

import java.util.ArrayList;
import java.util.Random;

public class Simulation {

    private Terrain terrain;
    private ArrayList<Agent> agents;
    private ArrayList<Poisson> poissons;
    private int nbLignes;
    private int nbColonnes;
    private boolean onePieceTrouve;
    private String[] noms = {"Monkey", "Roronoa", "Trafalgar", "Portgas", "Marshall", "Kozuki"};
    private String[] prenoms = {"Luffy", "Zoro", "Law", "Ace", "Teach", "Oden"};

    public Simulation(int nbLignes, int nbColonnes, int nbAgents) throws SimulationException{
        //verifie que les parametres du terrain sont correctes sinon on affiche un message derreur
        if(nbLignes< 3 || nbColonnes< 3){
            throw new SimulationException("le terrain est trop petit ");
        }
        if(nbAgents< 2){
            throw new SimulationException("il faut au moins 2 agents");
        }

        this.nbLignes = nbLignes;
        this.nbColonnes = nbColonnes;
        this.onePieceTrouve = false;
        terrain = new Terrain(nbLignes, nbColonnes);
        agents = new ArrayList<Agent>();
        poissons = new ArrayList<Poisson>(); // car besoin de les faire evolues 

        initialiserRessources(); // securité : comme ca on ne peut pas lancer run(10) sans avoir un terrain deja pret
        initialiserAgents(nbAgents);
    }

    private void initialiserRessources(){
        Random rand = new Random();

        for(int i = 0; i <20; i++){
            int l = (int) (Math.random()*nbLignes)+ 1;
            int c = (int) (Math.random()*nbColonnes)+ 1;

            if (terrain.caseEstVide(l, c)){
                if (i%2 ==0){
                    terrain.setCase(l, c, new Fruit(1));
                }else{
                    Poisson p = new Poisson(1);
                    terrain.setCase(l, c, p);
                    poissons.add(p);
                }
            }
        }

        int indiceOnePiece = (int)(Math.random() * 5);

        for(int i = 0; i < 5; i++){
            int l = (int)(Math.random()*nbLignes)+ 1;
            int c = (int)(Math.random()* nbColonnes)+ 1;

            if(terrain.caseEstVide(l, c)) {
                Ile ile = new Ile("Ile" + i);
                if(i == indiceOnePiece) {
                    ile.setOnePiece(true);
                }
                terrain.setCase(l, c, ile);
                System.out.println("ile placee en (" + l + "," + c + ") : " + ile);
            } else {
                i--;
            }
        }
        System.out.println();
    }

    private void initialiserAgents(int n){
        Random rand = new Random();

        for(int i =0; i < n; i++){
            String nom = noms[(int)(Math.random()*noms.length)];
            String prenom = prenoms[(int)Math.random()*prenoms.length];
            int l = (int) (Math.random()*nbLignes)+ 1;
            int c = (int) (Math.random()*nbColonnes)+ 1;
            Agent a;
            if(i%2 == 0){
                if(i == 0) {
                    a = new PirateElite(nom, prenom, terrain);
                }else{
                    a = new Pirate(nom, prenom, terrain);
                }
            }else{
                if(i == 1){
                    a = new ChasseurPrimeElite(nom, prenom, terrain);
                }else{
                    a = new ChasseurPrime(nom, prenom, terrain);
                }
            }

            a.seDeplacer(l, c);
            agents.add(a);
            System.out.println("agent cree : " + a);
        }
        System.out.println();
    }
//a chaque tour les agents se seplacent aleatoirement, combattent si ils se croisent sur une ile,ramassent des ressources si ils en trouve et les poissons se reproduisent
// condition d'arret: tous les pirates ou chasseurs sont morts->le camps adversse gagne ou quand les pirates trouvent le onepiece
    public void step(int tour){
        System.out.println("     TOUR " + tour + "    ");

        Random rand = new Random();

        for(int i = 0; i < agents.size(); i++){
            Agent a = agents.get(i);

            if(a.isDead() == false){
                int l = (int) (Math.random()*nbLignes)+ 1;
                int c = (int) (Math.random()*nbColonnes)+ 1;
                a.seDeplacer(l, c);
                System.out.println(a.prenom + " " + a.nom + " se deplace en (" + l + "," + c + ")");

                Ressource r = terrain.getCase(l, c);
                if(r instanceof Ile){
                    Ile ile = (Ile) r;
                    System.out.println(a.prenom + " " + a.nom + " arrive sur " + ile);
                    if (ile.possedeOnePiece() && a instanceof Pirate) {
                        System.out.println(a.prenom + " " + a.nom + " a trouve le ONE PIECE !!!");
                        onePieceTrouve = true;
                        return;
                    }
                }else{
                    a.ramasser();
                }
            }
        }

        for(int i = 0; i < agents.size(); i++){
            for (int j = i + 1; j< agents.size(); j++) {
                Agent a1 = agents.get(i);
                Agent a2 = agents.get(j);

                if(a1.isDead() == false && a2.isDead() == false){
                    if(a1.ligne == a2.ligne && a1.colonne == a2.colonne){
                        if(a1 instanceof Pirate && a2 instanceof ChasseurPrime){
                            a1.combat(a2);
                        }else if(a1 instanceof ChasseurPrime && a2 instanceof Pirate){
                            a1.combat(a2);
                        }
                    }
                }
            }
        }

        for(int i = 0; i < poissons.size(); i++){
            poissons.get(i).evoluer();
        }

        System.out.println();
    }

    public void run(int nbTours){
        for(int i = 1; i <= nbTours; i++){
            step(i);
            if(onePieceTrouve == true){
                break;
            }
            if(conditionFin() == true){ //affiche les gagnant 
                break;
            }
        }

        System.out.println("    BILAN FINAL    ");
        for (int i = 0; i < agents.size(); i++) {
            System.out.println(agents.get(i).lifeLeft());
        }

        int totalPrimes = 0;
        for(int i = 0; i < agents.size(); i++){
            if (agents.get(i) instanceof ChasseurPrime){
                ChasseurPrime c = (ChasseurPrime) agents.get(i);
                totalPrimes = totalPrimes + c.totalPrimes();
            }
        }
        System.out.println("total primes recuperees : " + totalPrimes + " Berry");

        if(onePieceTrouve == true){
            System.out.println("le One Piece a ete trouve !");
        }else {
            System.out.println("le One Piece n'a pas ete trouve");
        }
    }

    private boolean conditionFin(){
        boolean piratesVivants = false;
        boolean chasseursVivants = false;

        for(int i = 0; i < agents.size(); i++){
            Agent a = agents.get(i);
            if(a.isDead() == false){
                if(a instanceof Pirate){
                    piratesVivants = true;
                }
                if(a instanceof ChasseurPrime){
                    chasseursVivants = true;
                }
            }
        }

        if (piratesVivants == false){
            System.out.println("tous les pirates sont morts, les chasseurs gagnent !");
            return true;
        }
        if (chasseursVivants == false){
            System.out.println("tous les chasseurs sont morts, les pirates gagnent !");
            return true;
        }

        return false;
    }
}