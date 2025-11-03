import java.util.Scanner;

public class Exo5 {

    public static void main(String[] args) {



        for(int i = 2; i<=100; i++){

            boolean nbr = true;
            for (int j = 2 ; j < i; j++ ){

              if( i%j == 0){
                    nbr = false;
                    break;
              }
            }

            if(nbr){
                System.out.println(i +"est premier");
            }


            }



    }
}


