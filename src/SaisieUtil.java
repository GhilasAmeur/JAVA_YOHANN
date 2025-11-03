import java.util.Scanner;

public class SaisieUtil {
    public static void main(String [] args){

        System.out.println("Quel age as-tu ?");
        Scanner scan = new Scanner(System.in);
        int age = scan.nextInt();
        System.out.println("Ha ok tu as "+age+ " ans.");
    }
}
