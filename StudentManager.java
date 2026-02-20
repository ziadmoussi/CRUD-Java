import java.util.ArrayList;

public class StudentManager {
    ArrayList<Student> liste = new ArrayList<>();

    public void ajouter(int id, String nom) {
        liste.add(new Student(id, nom));
        System.out.println("Ajouté !");
    }

    public void afficher() {
        if (liste.isEmpty()) System.out.println("Liste vide.");
        for (Student s : liste) {
            System.out.println("ID: " + s.id + " | Nom: " + s.nom);
        }
    }

    public void modifier(int id, String nouveauNom) {
        for (Student s : liste) {
            if (s.id == id) {
                s.nom = nouveauNom;
                System.out.println("Modifié !");
                return;
            }
        }
        System.out.println("Non trouvé.");
    }

    public void supprimer(int id) {
        liste.removeIf(s -> s.id == id);
        System.out.println("Supprimé !");
    }
}
