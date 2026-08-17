
import java.util.Random;
import java.util.Scanner;

public class Demineur {
	
	//donnees du jeu a connaitre
	private static final int ROWS = 6;
	private static final int COLS = 12;
	private static final int NUMBER_OF_BOMBS = 9;

	//tableau qui dit ou se trouve les bombes
	private boolean[][] bombs;
	
	//tableau qui indique quelles cqses ont été découvertes
	private boolean[][] discovered;
	
	// Scanner pour lire les réponses du joueur 
	private Scanner scanner;
	
	
	
	public Demineur() { 
		// Création des deux tableaux 6 x 12 
		bombs = new boolean[ROWS][COLS]; 
		discovered = new boolean[ROWS][COLS]; 
		// Création du Scanner 
		scanner = new Scanner(System.in); 
	}
	
	public void placeBombs() {

		Random random = new Random();
		
		int bombsPlaced = 0;    //Je n'ai encore placé aucune bombe

		while (bombsPlaced < 9) {  //Tant que je n'ai pas placé mes 9 bombes, je continue
		
			//On choisit une case au hasard
			int row = random.nextInt(6);  //on veut un chiffre aleatoire sur 6 donc 0 a 5
			int col = random.nextInt(12); //* sur 12 donc 0 a 11
		
		 
			if (!bombs[row][col]) {  //Le ! signifie "pas" donc Si cette case ne contient pas déjà une bombe

		        bombs[row][col] = true;   //Cette case contient maintenant une bombe
		        bombsPlaced++;      //Une nouvelle bombe est placée, quand on arrive à 9 la boucle s arrete

		    }
		}
	}

	public int countBombsAround(int row, int col) {   //on a besoin de recevoir la ligne et la colonne

		int count = 0;  //au depart 0

		for (int r = row - 1; r <= row + 1; r++) {  //autour c est la ligne au dessus la ligne en dessous et la colonne a gauche puis la colonne a droite soit r-1 r+1 et C-1 c+1

		        for (int c = col - 1; c <= col + 1; c++) { //puis regarder les colonnes autour

		            // Ne pas compter la case elle-même
		            if (r == row && c == col) {
		                continue;
		            }

		            // Vérifier que la case existe parfois que parfois on est au bord
		            if (r >= 0 && r < 6 && c >= 0 && c < 12) {

		                // Si la case existe et qu'elle contient une bombe
		                if (bombs[r][c]) {
		                    count++;
		                }
		            }
		        }
		    }

		    return count;
		}
		
	
	
	public void displayGrid() { 
		
		System.out.println(); 
		
		for (int row = 0; row < ROWS; row++) { 
			
			for (int col = 0; col < COLS; col++) {

	            //la case est elle decouverte? si elle n'est pas découverte, le joueur ne doit rien voir de son contenu
		        if (!discovered[row][col]) {

		            System.out.print("[ ]");   //on affiche alors une case cachee

		        } else {      //sinon il faut maintenant regarder ce qu'elle contient

		            if (bombs[row][col]) {  //Est ce une bombe?
	                                              //bombs[row][col] == true ca veut dire oui
		                                          //Mais attention : dans le jeu normal, une bombe ne sera affichée qu'après une défaite
		            	System.out.print("[💣]");

		            } else {  //si ce n est pas une bombe, c est une case vide mais il faut afficher combien y a de bombes autour
		            	      
	                      //On appellera notre future méthode countBombsAround
		                int count = countBombsAround(row, col);

		                if (count == 0) {    //si le resultat est 0 bombe autour alors on remplace l affichage par une petite croix 

		                    System.out.print("[×]");

		                } else {     //sinon on affiche le chiffre

		                    System.out.print("[" + count + "]");

		                }

		            }

		        }

		    }

		    System.out.println(); // Passer à la ligne suivante

		}

	}


	//jouer un clique
	public boolean playTurn() { 
		
		// Demander la ligne 
		System.out.print("Enter row (1-6): "); 
		int row = scanner.nextInt(); // Demander la colonne 
		
		System.out.print("Enter column (1-12): "); 
		int col = scanner.nextInt(); 
		
		// Transformer les coordonnées du joueur 
		// en indices Java qui commencent à 0 
		row--; 
		col--; 
		
		// Vérifier que les coordonnées sont valides 
		if (row < 0 || row >= ROWS || col < 0 || col >= COLS) { 
			System.out.println("Invalid coordinates."); 
			
			return true; 
			
		} 
		
		// Vérifier si la case a déjà été découverte 
		if (discovered[row][col]) { 
			System.out.println("This case is already discovered."); 
			
			return true; 
		} 
		
		// Découvrir la case 
		discovered[row][col] = true; 
		
		// Vérifier si c'est une bombe 
		if (bombs[row][col]) { 
			System.out.println(); 
			System.out.println("BOOM! You lost!"); 
			
			return false; 
		} 
		
		// La case ne contient pas de bombe 
		int count = countBombsAround(row, col); 
		System.out.println( 
			"There are " + count + " bomb(s) around this case." ); 
		
		return true;
	}
}
