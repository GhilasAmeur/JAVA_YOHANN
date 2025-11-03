import java.util.Scanner;

public class DivisiblePar3 {




        public static void main (String [] args){
            // exo 2
            System.out.println("Saisi un nombre ");
            Scanner scan = new Scanner(System.in);
            int nombre = scan.nextInt();

           if (nombre % 3 == 0){
               System.out.println(nombre + "est divible par 3");
           }else if( nombre % 3 == 1){
               System.out.println("Le reste de la division par 3 est 1");

           }
           else{
               System.out.println("Le reste de la division par 3 est 2");

           }

            }
        }





