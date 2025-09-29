import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean quitter = false;

        while (!quitter) {

            int choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {
                case 1:
                    // Créer un projet
                    break;

                case 0:
                    // Quitter l'application
                    quitter = true;
                    System.out.println("Fermeture de l'application...");
                    break;

                default:
                    System.out.println("Choix invalide. Veuillez réesayer");
            }
        }

        sc.close();
    }
}