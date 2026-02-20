import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentManager gestion = new StudentManager();
        Scanner sc = new Scanner(System.in);
        int choix = 0;

        while (choix != 5) {
            System.out.println("\n1.Ajouter 2.Afficher 3.Modifier 4.Supprimer 5.Quitter");
            System.out.print("Action : ");
            choix = sc.nextInt();

            if (choix == 1) {
                System.out.print("ID: ");
                int id = sc.nextInt();
                System.out.print("Nom: ");
                String nom = sc.next();
                gestion.ajouter(id, nom);
            } else if (choix == 2) {
                gestion.afficher();
            } else if (choix == 3) {
                System.out.print("ID à modifier: ");
                int id = sc.nextInt();
                System.out.print("Nouveau nom: ");
                String nom = sc.next();
                gestion.modifier(id, nom);
            } else if (choix == 4) {
                System.out.print("ID à supprimer: ");
                gestion.supprimer(sc.nextInt());
            }
        }
        System.out.println("Bye !");
    }
}
