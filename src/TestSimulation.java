//MOUMOU SELMA 21412892

public class TestSimulation {

    public static void main(String[] args) {
        //simulation 1
        System.out.println("    simulation 1 : 10x10, 6 agents    ");
        try {
            Simulation s1 = new Simulation(10, 10, 6);
            s1.run(15);
        } catch (SimulationException e) {
            System.out.println("erreur : " + e.getMessage());
        }

        System.out.println();

        //simulation 2 avec moins d'agents
        System.out.println("    simulation 2 : 8x8, 4 agents      ");
        try {
            Simulation s2 = new Simulation(8, 8, 4);
            s2.run(10);
        } catch (SimulationException e) {
            System.out.println("erreur : " + e.getMessage());
        }

        System.out.println();

        //test avec terrain trop petit pour voir l'exception
        System.out.println("    test exception     ");
        try {
            Simulation s3 = new Simulation(1, 1, 2);
            s3.run(5);
        } catch (SimulationException e) {
            System.out.println("exception attrapee : " + e.getMessage());
        }
    }
}
