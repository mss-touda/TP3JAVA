package tp3;

public class Testparking {
    public static void main(String[] args) {

        Vehicule[] v = new Vehicule[4];

        v[0] = new Voiture("A123", "Toyota", 4);
        v[1] = new Voiture("B456", "Renault", 2);
       // v[2] = new Moto("yahama", "C789", true);
       v[2]= new Moto("Yamaha", "Rouge", true);
       
        v[3] = new Camion("D111", "Volvo", 12.5);
     

        // Polymorphisme
        for (Vehicule veh : v) {
            veh.stationner();
          //  ((Moto)veh).faireWheelie();
            veh.afficher();
            System.out.println("-------------------");
        }

        // Afficher seulement les voitures
        System.out.println("=== Les voitures uniquement ===");
        for (Vehicule veh : v) {
            if (veh instanceof Voiture) {
                veh.afficher();
            }
        }
    }
    
}
	
	

	
	
	







