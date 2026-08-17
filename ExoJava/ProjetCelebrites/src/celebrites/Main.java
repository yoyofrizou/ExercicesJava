package celebrites;  //Cette classe appartient au dossier/package "celebrites"
//Parce que Main et Guest doivent être dans le même espace pour se trouver facilement

import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

    	//on veut pouvoir dire voici tous mes invités donc on fait un tableau d'objets
    	//chaque cas peut contenir un objet Guest
    	//Je crée 8 cases capables de contenir des objets Guest
    	Guest[] guests = new Guest[8];    //Guest represente une personne
    	                               //Guest[] guests represente la fete entiere
    	
    	
    	guests[0] = new Guest(1, "Albert", new int[]{2, 5, 6});  //L'indice et l'ID sont deux choses différentes donc indice d'Albert 0 mais ID 1

    	guests[1] = new Guest(2, "Bénédicte", new int[]{3, 5, 6});

    	guests[2] = new Guest(3, "Christophe", new int[]{2, 4, 5, 6});

    	guests[3] = new Guest(4, "Delphine", new int[]{1, 2, 5, 6, 8});

    	guests[4] = new Guest(5, "Edouard", new int[]{6});

    	guests[5] = new Guest(6, "Françoise", new int[]{5});

    	guests[6] = new Guest(7, "Gaston", new int[]{2, 3, 5, 6, 8});

    	guests[7] = new Guest(8, "Heloïse", new int[]{2, 4, 5, 6, 7});
    	
    	
    	System.out.println("===== GUEST LIST =====");
    	
    	
    	for(int i = 0; i < guests.length; i++) { //Passe par tous les invités un par un
    		                //guests.length vaut 8 donc i=0 a i=7
    
                    //si i=0 alors guests[i] devient guests[0] donc guests[0].name c est Albert
            
    	System.out.println(
                guests[i].id + " - "
                + guests[i].name
                + " knows " 
                + Arrays.toString(guests[i].knows) //Afficher aussi les personnes connues
            );    //Arrays.toString() permet justement de transformer le tableau en quelque chose de lisible car guests[i].knows est un tableau 

       
        }

    /*
     * Tableau qui va mémoriser
     * qui est potentiellement une célébrité
     *
     * false = pas célébrité
     * true = célébrité
     */

    boolean[] celebrities = new boolean[guests.length];
    //tableau pour stocker les résultats de la boucle pour savoir qui est connu de tous
    //au depart false 8 fois


    // Première étape :
    // chercher ceux qui sont connus par tout le monde

      //en gros je prends chaque invité un par un demande est-ce une célébrité potentielle ? selon le resultat de la methode plus bas
    for(int i = 0; i < guests.length; i++) {


        if(isKnownByEveryone(guests, guests[i].id)) {  //pour chaque personne on appelle isKnownByEveryone(guests, guests[i].id)
                     //ex : isKnownByEveryone(guests,5) est ce que tout le monde connait l'ID 5

            celebrities[i] = true;


        }

    }



    // Deuxième étape :
    // vérifier qu'ils ne connaissent que des célébrités


    System.out.println("CELEBRITES");

//afficher les vrais celebrités apres avoir trouver les candidats potentiels
    //on a deja un tableau celebrités avec ceux qui ont passé le 1er test
    for(int i = 0; i < guests.length; i++) {
                //Je vais regarder tous les invités un par un, de 0 a 7 car 8 invités

        if(celebrities[i]) {   //Est-ce que la personne à cette position est déjà candidate ?
                                //si false on entre pas dans le bloc on passe a la personne suivante
        	                   //quand i=4 c est Edouard donc true on entre

            if(knowsOnlyCelebrities(guests[i], celebrities)) {  
            	//deuxieme test qui appelle la methode 
                //Est-ce que cette personne connaît uniquement des célébrités ?
                //par ex pour Edouard Java appelle knowsOnlyCelebrities(Edouard, celebrities)
            	//Edouard connait 6, la personne 6 est francoise et dans le tableau celebrities[5] vaut true donc knowsOnlyCelebrities() true
            	
                System.out.println(
                        guests[i].name  //Affiche le nom
                );


            }

            else {


                celebrities[i] = false;
                //Si cette personne était candidate mais qu'elle connaît un quidam, elle n'est finalement pas une célébrité
                //on retire son statut de celebrité

            }

        }

    }


}


        // Vérifie si une personne est connue par tous les invités
       //cette méthode qui fait la recherche doit répondre à une question qui a seulement deux réponses : Vrai ou Faux
       //en dehors du main, pour tester chaque personne une par une
       //pour ca la methode recoit guests soit toute la fete et personId la personne qu'on veut tester
    public static boolean isKnownByEveryone(Guest[] guests, int personId) {


            // On parcourt tous les invités

        for(int i = 0; i < guests.length; i++) {  //Je vais regarder chaque invité pour voir s'il connaît Edouard par ex
                                        //premier tour i=0, guests[0] c est Albert, Albert connaît : guests[0].knows qui vaut [2,5,6]
        	
        	
        	if(guests[i].id == personId){ //la personne na pas besoin de se connaitre elle meme

        	    continue;

        	}
        	
            boolean known = false;  //Pour l'instant, je considère que cette personne ne connaît pas encore personId



            // On regarde les personnes connues par cet invité
            //On regarde le tableau avec toutes les personnes connues par l'invité actuel
            for(int j = 0; j < guests[i].knows.length; j++) {
            //sert a parcourir [2,5,6] donc j = 0 on regarde 2 puis j = 1 on regarde 5 on trouve Edouard donc known = true;


                if(guests[i].knows[j] == personId) { //Est-ce que la personne que cet invité connaît est celle que je recherche (par l'ID) ?
                                         //Si personId = 5 : Albert connaît 2 → non ; Albert connaît 5 → oui ; Albert connaît 6 → non
                	                     //Quand on trouve 5 : known = true;

                   known = true;

//on appelle isKnownByEveryone(guests,6) ca signifie est ce que tout le monde connqit 6, on verif avec la boucle 
                }

           }



            //Si j'ai terminé la liste et que je ne l'ai pas trouvée, alors cet invité ne connaît pas la personne

           if(!known) {     //Le ! signifie "pas" donc know est faux

                 //si faux dans ce cas, inutile de continuer car pas connue de tout le monde donc pas une celebrité
               return false;


           }


      }


      // Tout le monde connaît la personne

      return true; //Si j'ai parcouru tout le monde sans trouver un seul problème, alors tout le monde la connaît
                 //en fait tout le monde connaît personId

    }

    
    
    //deuxieme regle, ne connaitre que les autres celebrités
    public static boolean knowsOnlyCelebrities(Guest guest, boolean[] celebrities) {
        //pour savoir si quelqu'un connaît uniquement des célébrités, il faut déjà connaître la liste des célébrités trouvées donc faut donner des parametres a la methode
        //On va donc utiliser un tableau qui indique qui est une célébrité
    	//via Guest guest recoit un invité puis la tableau des celebrités (tableau true or false)
        
    	for(int i = 0; i < guest.knows.length; i++) {
          //on regarde les personnes connues

            int knownId = guest.knows[i]; //on recup l'ID connue


            /*
             * Les IDs commencent à 1
             * Les tableaux commencent à 0
             *
             * Exemple :
             * ID 6 = case 5
             */
           if(!celebrities[knownId - 1]) {
           //La personne connue n'est PAS une célébrité ?

                return false;


            }

        }

// on appelle knowsOnlyCelebrities(guests[4], celebrities) 
    	//edouard connait [6] on revup knowId = 6 on regarde celebrities[6-1] donc celebrities[5] case 5 francoise = true donc !true donne false donc on ne retourne pas faux edouard passe
    	//on passe a francoise on regarde si elle connait edouard soit celibrities [5-1]
    	//resultat final edouard francoise
    	
        return true;

    }

}
    