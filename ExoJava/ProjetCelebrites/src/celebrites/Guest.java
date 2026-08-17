//on rassemble les infos des invités
package celebrites;
public class Guest {

    int id;          //chacun a un numero
    String name;     //un prenom
    int[] knows;     //tableau contenant les IDs des personnes qu'il connaît
       
    public Guest(int id, String name, int[] knows) { //sert pour creer un invité

        this.id = id;       //JAVA prendra par ex 1 et le mettra dans this.id
        this.name = name;    //prendra Albert puis le mettra dans this.name
        this.knows = knows;   //prendra [2,5,6] puis le mettra dans this.knows

    }

}