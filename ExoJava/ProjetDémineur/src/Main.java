public class Main {

    public static void main(String[] args) {

    	//creer une partie
	    Demineur game = new Demineur();

	    //placer les bombes
	    game.placeBombs();

	    //afficher la grille
	    game.displayGrid();
	    
	    //premier coup 
	    game.playTurn(); 
	    
	    //réafficher la grille 
	    game.displayGrid();
	}
}
	
	
	