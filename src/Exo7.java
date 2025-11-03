import java.util.Scanner;

public class Exo7 {

    public static void main(String[] args) {


        int nbrAleatoire = (int) (Math.random()*100);
        int nbrTentative = 5;
        System.out.println("nbr aleatoire "+ nbrAleatoire);
        System.out.println("Saisir un nombre entre 0 et 100");

        while(nbrTentative != 0){

            Scanner scann = new Scanner(System.in);
            int nbrUtil = scann.nextInt();

            if(nbrUtil == nbrAleatoire){
                System.out.println("Bravo tu as trouvé le nombre");
                break;
            } else if (nbrUtil < nbrAleatoire) {
                System.out.println("Le nombre est plus grand");
                nbrTentative --;
            }else{
                System.out.println("Le nombre est petit");
                nbrTentative --;
            }
        }
        System.out.println("Tu as perdu !!");
        System.out.println("Tu as perdu !!");


    }
}
