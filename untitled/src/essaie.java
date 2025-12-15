import java.util.Scanner;

public class essaie {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
//        System.out.print(" Bienvenue samuel adida ! ");


        //    System.out.print("Entrez la température en °C : ");
        //  int temperature = input.nextInt();

        //if (temperature < 0) {
        //  System.out.println("Il fait très froid !");
        //  } //else if (temperature <= 20) {
        //System.out.println("Il fait frais.");
        //} //else if (temperature <= 30) {
        //System.out.println("Température agréable.");
        //} //else {
        //System.out.println("Il fait chaud !");
        //}



        System.out.print("Entrez votre note (0 à 20) : ");
        int note =  input.nextInt();

        if (note >= 0 && note <= 9) {
            System.out.println("Insuffisant ");
        } else if (note <= 13) {
            System.out.println("Peut mieux faire ");
        } else if (note <= 16) {
            System.out.println("Bien ");
        } else if (note <= 20) {
            System.out.println("Excellent ");
        } else {
            System.out.println("Note invalide ");
        }
    }



}

