public class Exo6 {
    public static void main(String[] args) {

      for(int s = 0; s<=60*60*24; s++){

          System.out.println(s/3600 % 24 +":"+s/60 %60 +":"+s % 60);
      }

            }



}
