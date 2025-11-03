import java.util.Scanner;

public class Exo4 {

    public static void main(String [] args){

        System.out.println("Vous voulez la table de quel chiffre ? ");
        Scanner scan = new Scanner(System.in);
        int nombre = scan.nextInt();

        System.out.println("La table de multipliction de "+nombre + " est :");

        for(int i = 0; i<= 10 ; i++){

            System.out.println(i + " x "+nombre +" = " +i*nombre);
        }

    }
}
