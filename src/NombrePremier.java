public class NombrePremier {

    public static void main(String[] args) {

        System.out.println("Les nombres premiers de 1 à 100 ");
        boolean estPremier;
        for(int i = 2; i<=100; i++){
            estPremier = true;
            for(int j =2; j<i ; j++){
                if(i % j == 0 ){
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
