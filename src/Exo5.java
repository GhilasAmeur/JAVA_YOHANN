import java.util.Scanner;

public class Exo5 {

    public static void main(String[] args) {

        boolean estPremier;

        for(int i = 2; i<=100; i++){

           estPremier =true;
            for (int j = 2 ; j < i; j++ ){

              if( i%j == 0){
                  estPremier = false;
                    break;
              }
            }

            if(estPremier){
                System.out.println(i +" est premier");
            }


            }



    }
}


