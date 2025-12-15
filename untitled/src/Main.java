import javax.swing.*;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        Scanner input = new Scanner(System.in);
        int choix;
        do {


            do
            {
                //Afficher le menu
                System.out.println("0 : quitter le programme");
                System.out.println("1 : Bienvenue dans l'exo 1");
                System.out.println("2 : Bienvenue dans l'exo 2");
                System.out.println("3 : Bienvenue dans l'exo 3");
                System.out.println("4 : Bienvenue dans l'exo 4");
                System.out.println("5 : Bienvenue dans l'exo 5");
                System.out.println("6 : Bienvenue dans l'exo 6");
                System.out.println("7 : Bienvenue dans l'exo 7");
                System.out.println("8 : Bienvenue dans l'exo 8");
                System.out.println("Votre choix :");
                choix = input.nextInt();
            } while (choix < 0 || choix > 8);

            switch (choix)
            {case 0:
                System.out.println("on quitte le programme");
                break;
                case 1:
                    int nbkms ;
                    double frais;
                    do {
                        System.out.println("Veuillez choisir vos kms : ");
                        nbkms = input.nextInt();
                    }while (nbkms <=0 );

                    if (nbkms < 25000 )
                    {
                        frais = nbkms * 0.32;
                    }
                    else
                    {
                        frais = nbkms * 0.22;
                    }
                    System.out.println(" Vos frais sont de  : " + frais );

                case 2:
                    //exo 2
                    int ancienreleve;
                    int nouveaureleve;
                    int conso;
                    double montant;
                    do {
                        System.out.println("Veuillez choisir l'ancien releve : ");
                        ancienreleve = input.nextInt();
                    }while (ancienreleve <=0);

                    do {
                        System.out.println("Veuillez saisir le nouveau relve");
                        nouveaureleve = input.nextInt();
                    }while(nouveaureleve<ancienreleve);
                        conso = nouveaureleve-ancienreleve;
                        if (conso<=100)
                        {
                            montant = conso * 0.083;
                        }
                        else if (conso<=200)
                        {
                            montant = 100 * 0.083 +(conso - 100) * 0.076;
                        }
                        else {

                            montant = 100 *0.083 + 100 * 0.076 + (conso - 200) * 0.006;
                        }

                        System.out.println("Votre facture d'élécritcité est de : " +montant);
                    break;
                case 3:
                    int nb;
                    int somme = 0;
                    do {

                        System.out.println("Veuillez saisir le nombre");
                        nb = input.nextInt();
                    }while (nb<0 );
                    for (int i = 1 ; i<= nb ; i++)
                    {
                        somme = somme + i;

                    }
System.out.println("la somme est de : " + somme);




                    break;
                case 4:
                    int n2;
                    do {
                        System.out.println("Votre nombre");
                        n2=input.nextInt();
                    } while (n2< 0 );
                    int fact = 1;
                    for (int i = 1 ; i<= n2 ; i++) {
                        fact = fact * i;
                    }
                    System.out.println("la factorielle est de :" + fact);
                    break;
                case 5:
                 int nbetoile;
                 do {
                     System.out.print("veuillez saisir le nombre d'etoiles :");
                     nbetoile =  input.nextInt();
                 } while (nbetoile < 0 );
                 for (int i = 0 ; i <= nbetoile ; i++)
                 {
                     System.out.print("*");
                 }
                 System.out.println();
                    break;
                case 6:

                    int nl;
                    int nc;
                    do {
                        System.out.println("nombre de ligne  : ");
                        nl = input.nextInt();
                        System.out.println("nombre de colonnes : ");
                        nc = input.nextInt();

                    } while (nl + nc < 0);
                    for (int i = 0; i < nl; i++) {
                        for (int j = 0; j < nc; j++) {
                            System.out.print("*");
                        }
                    }
                    System.out.println();
                    break;

                case 7:
                    int du;
                    int jusqua;
                    do {
                        System.out.println("du : ");
                        du = input.nextInt();
                        System.out.println("jusqu'à : ");
                        jusqua = input.nextInt();
                    } while (jusqua + du < 0);
                    for (int i = 1; i <= jusqua; i++) {
                        System.out.println(i + "*" + du + "=" + (i * du));
                    }


                    break;
                case 8:

                    int nombreMystere = (int)(System.currentTimeMillis() % 100) + 1;
                    int essaisMax = 5;
                    int essais = 0;
                    boolean trouve = false;

                    while (essais < essaisMax) {
                        int proposition;

                        do {
                            System.out.print("Votre nombre : ");
                            proposition = input.nextInt();
                        } while (proposition <= 0);

                        essais++;

                        if (essais == essaisMax && proposition != nombreMystere) {
                            break;
                        }

                        if (proposition == nombreMystere) {
                            System.out.println("Bravo, vous avez trouvé en " + essais + " coup(s).");
                            trouve = true;
                            break;
                        } else if (proposition < nombreMystere) {
                            System.out.println(proposition + " : trop petit");
                        } else {
                            System.out.println(proposition + " : trop grand");
                        }
                    }

                    if (!trouve) {
                        System.out.println("Perdu : il fallait trouver le nombre " + nombreMystere + ".");
                    }
                    break;


            }

        }while(choix != 0);


        //exo 1
        System.out.println("quel nombre de kilometre a ete parcourus ");
        int kilometrage=input.nextInt();
        System.out.println("kms: "+kilometrage + 17540 * 0.32);













    }
    }
