import java.util.InputMismatchException;
import java.util.Scanner;

public class Celcius {

    public static void main (String [] args){

        System.out.println("Saisi la température à convertir en Farenheit :");
        Scanner scann = new Scanner(System.in);
        double degre = scann.nextDouble();

        double fr =  (degre * 9/5) + 32;


        System.out.println("La température en faranheit est "+ fr);
    }
}
