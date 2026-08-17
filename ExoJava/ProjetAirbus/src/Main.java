import java.util.Scanner;     //Parce que plus tard le programme devra demander a l utilisateur de taper qq chose
import java.util.InputMismatchException;

public class Main {          //Parce qu'en Java tout le code est dans une classe
	
	//4 tableaus car on n uitilise pas encore les objets
	//stocke les identifiants
	static int[] ids = {1, 2, 3, 4};  //main() est une méthode statique (static)
	                                 //donc si les tableaux ne sont pas static, main() ne pourra pas les utiliser directement
    //stocke les programmes                          
	static String[] programs = {
	    "A320",
	    "A400M",
	    "A380",
	    "A300"
	};

	//stocke les phases
	static String[] phases = {
	    "Construction",
	    "In Service",
	    "Design",
	    "Feasibility"
	};
    
	//stocke le type
	static String[] types = {
	    "Passenger",
	    "Military",
	    "Passenger",
	    "Freight"
	};
	
	// DONNEES DES PIECES (4 avions et 10 piecepar ex)

	static String[][] partNames = new String[4][10]; //string car le nom d'une pièce est du texte
                              //deux fois des crochets : un tableau de tableaux car plusieurs avions possedent plusieurs pieces
	                        //premier nombre les avions et seconde les pieces
	static String[][] partCategories = new String[4][10];

	static double[][] partPrices = new double[4][10];

	
	 // Scanner pour lire les réponses de l'utilisateur
    static Scanner scanner = new Scanner(System.in);
	
    public static void main(String[] args) {  //Java cherche automatiquement cette méthode, ici que le progrqmme commence

    	int choice;


        do {

            displayMenu();
            
            try {

            choice = scanner.nextInt(); //Java essaie de lire un entier
            scanner.nextLine();  //si l utilisateur tape abc par ex ca se garde en memoire c est pour ca qu il faut cette ligne pour vider la memoire
            
            //Si une erreur de saisie se produit, je viens ici au lieu de planter
            } catch (InputMismatchException e) {      //Je ne peux pas transformer abc en nombre si l utilisateur saisie des lettres donc exception
              
                System.out.println("Error : please enter a number.");

                scanner.nextLine(); // supprime la mauvaise saisie

                choice = -1; //parce que le switch attend forcement une valeur et comm mon menu n a pas d option un ca passera dans invalid choice pour que le menu re apparaisse

            }


            switch(choice) {   //comme un standard téléphonique qui va attendre un choix

                case 1:
                    displayAircraft();
                    break;


                case 2:
                    searchAircraft();
                    break;
                    
                case 3:
                    addPart();
                    break;
                    
                case 4:
                    removePart();
                    break;
                    
                case 5:
                    displayAircraftDetails();
                    break;


                case 0:
                    System.out.println("Goodbye!");
                    break;


                default:
                    System.out.println("Invalid choice."); //gestion d erreur

            }


        } while(choice != 0);


    }



    // ==========================
    // MENU
    // ==========================

    public static void displayMenu() {

        System.out.println("\n===== AIRBUS PLM =====");
        System.out.println("1 - Display aircraft");
        System.out.println("2 - Search aircraft");
        System.out.println("3 - Add part");
        System.out.println("4 - Remove part");
        System.out.println("5 - Display aircraft details");
        System.out.println("0 - Exit");
        System.out.print("Choice : ");

    }



    // AFFICHER TOUS LES AVIONS
    public static void displayAircraft() {

        System.out.println("\n===== AIRCRAFT LIST =====");


        // Boucle sur les avions
        for(int i = 0; i < ids.length; i++) {


            System.out.println(
                "\nID : " + ids[i]
                + " | Program : " + programs[i]
                + " | Phase : " + phases[i]
                + " | Type : " + types[i]
            );


            System.out.println("Parts :");


            // Boucle sur les pièces de cet avion
            for(int j = 0; j < partNames[i].length; j++) {


                if(partNames[i][j] != null) {


                    System.out.println(
                        "- " + partNames[i][j]
                    );


                }

            }

        }

    }
    
    
    public static void searchAircraft() {


        System.out.print("Enter keyword : ");

        String keyword = scanner.nextLine();

        boolean found = false;    //si je trouve pas d avion
        
        System.out.println("\nSearch results :");


        for(int i = 0; i < programs.length; i++) {


            if(programs[i].contains(keyword)) {


                System.out.println(
                        "ID : " + ids[i]
                        + " | Program : " + programs[i]
                        + " | Phase : " + phases[i]
                        + " | Type : " + types[i]
                );

                found = true;  //si je trouve un avion
                
            }


        }	
    	
        if (!found) {

            System.out.println("No aircraft found.");  //si ID inexistant ca affiche ca
            
        }
        
    }
    
    

            //methode pour rendre le code plus propre plutot que de faires des copier coller pour quasiment la meme chose 5(add et supp une piece)
    public static int findAircraftIndex(){

        System.out.print("Aircraft ID : ");

        int aircraftId = scanner.nextInt();
        scanner.nextLine();

        for(int i = 0; i < ids.length; i++){

            if(ids[i] == aircraftId){

                return i;

            }

        }

        return -1;

    }
    

  
    public static void addPart(){

        int aircraftIndex = findAircraftIndex();

        if(aircraftIndex == -1){

            System.out.println("Aircraft not found.");

            return; //parce qu on a trouvé donc inutile de continuer a chercher

        }  
    	
    	 // Demander les informations de la pièce
        System.out.print("Part name : ");  //le programme attend que l utilisateur tape le nom de la piece
        String partName = scanner.nextLine(); //on recup ce que l utilisateur tape et on le stocke dans la variable

        System.out.print("Category : ");   //meme principe
        String category = scanner.nextLine();

        System.out.print("Price : ");  //pareil mais pour chiffre
        double price = scanner.nextDouble();  //double pour deux chiffres apres la virgule ok
        scanner.nextLine();

        // Chercher une case libre
        for(int j = 0; j < partNames[aircraftIndex].length; j++) {  //j car i est deja pris pour les avions 
                             //ex partNames[1].length : regarde combien de cases de pièces possède le deuxième avion, ici 10 donc la boucle ira de 0 a 9 
            if(partNames[aircraftIndex][j] == null) {  //le mot nul signifie cette case est vide
                           //case vide le programme entre dans le if
                partNames[aircraftIndex][j] = partName;
                partCategories[aircraftIndex][j] = category;
                partPrices[aircraftIndex][j] = price;

                System.out.println("Part added successfully.");

                break; //sans le break le programme continuerait à parcourir les autres cases inutilement

    	    }

    	}
    	
    }
    
    public static void removePart() {

        int aircraftIndex = findAircraftIndex(); //pareil que pour add, pour retrouver l avion on utilise le meme code que dans add part

        if (aircraftIndex == -1) {

            System.out.println("Aircraft not found.");
            return;

        }

        System.out.print("Part name : ");  //demander la nom de la piece
        String partName = scanner.nextLine();

        for (int j = 0; j < partNames[aircraftIndex].length; j++) {   //chercher cette piece
                     //on va comparer avec les elements de la boucle
            if (partNames[aircraftIndex][j] != null &&   //Elle vérifie que la case contient bien une pièce parce que si la case est vide (null), on ne peut pas comparer son contenu
                partNames[aircraftIndex][j].equals(partName)) { //Le nom de la pièce dans le tableau est-il égal au nom saisi par l'utilisateur ?

            	//Quand on a trouvé la bonne pièce, on remet les valeurs par défaut
                partNames[aircraftIndex][j] = null;
                partCategories[aircraftIndex][j] = null;
                partPrices[aircraftIndex][j] = 0;  //car un double ne peut pas contenir null

                System.out.println("Part removed successfully."); 

                break; //Parce qu'on a trouvé et supprimé la pièce inutile de parcourir les autres cases

            }

        }

    }
    
    public static void displayAircraftDetails(){  //public car cette méthode peut être appelée depuis le main
                                                   //static car on peut utiliser la methode sans creer d'objet
    	//void car la methode ne renvoie encore aucune valeur elle fait juste une action 
    	//ici displayAircraftDetails afficher les details de l avion
    	
        int aircraftIndex = findAircraftIndex();  //appelle la methode findAircraftIndex() , methode qui demande l aircraft ID l utilisatuer tape 3 par ex et la methode renvoie l indice 2 donc aircraftIndex = 2;
                                 //on garde l indice pour pouvoir recup toutes les infos
        if(aircraftIndex == -1){ //verif si l avion existe car dans findAircraftIndex() returni -1 signifie j ai trouvé aucun avion

            System.out.println("Aircraft not found.");
            return; //pour quitter immediatement la methode

        }

        System.out.println("\n===== AIRCRAFT DETAILS =====");

        System.out.println("ID : " + ids[aircraftIndex]);
        System.out.println("Program : " + programs[aircraftIndex]);
        System.out.println("Phase : " + phases[aircraftIndex]);
        System.out.println("Type : " + types[aircraftIndex]);

        System.out.println("\nParts :");

        for(int j = 0; j < partNames[aircraftIndex].length; j++){

            if(partNames[aircraftIndex][j] != null){    //verifie qu'il y a une piece car au depart tout est vide
                    //partNames[aircraftIndex][j] signifie la pièce numéro j de l'avion choisi
            	
                System.out.println("------------------------");
                System.out.println("Name : " + partNames[aircraftIndex][j]);
                System.out.println("Category : " + partCategories[aircraftIndex][j]);
                System.out.println("Price : " + partPrices[aircraftIndex][j]);

            }

        }

    }

}