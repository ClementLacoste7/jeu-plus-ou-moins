import java.util.*;

public class Main {
    public static void main(String[] args) {
        Random aleatoire = new Random();
        Scanner lecteur = new Scanner(System.in);
        int nombre = aleatoire.nextInt(100) + 1;
        System.out.println("Un nombre entre 1 et 100 a été généré aléatoirement. Proposez un nombre et nous vous dirons si c'est plus ou moins afin de trouver notre nombre secret");
        int coup = 0;
        int proposition = 0;
        while (coup < 8) {
            if (coup > 6) {
                System.out.println("Tu t'es trompé 7 fois, tu as perdu et le nombre était : " + nombre);
                break;
            }
            System.out.println("Proposez un nombre : ");
            proposition = lecteur.nextInt();
            coup++;
            if (proposition == nombre) {
                System.out.println("Bravo, tu as réussi à trouver en " + coup + " coups");
                break;
            } else if (proposition > nombre) {
                System.out.println("C'est moins");
            } else {
                System.out.println("C'est plus");
            }
        }
    }
}