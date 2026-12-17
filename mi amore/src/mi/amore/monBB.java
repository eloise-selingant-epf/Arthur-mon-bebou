/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mi.amore;

import java.util.Random;
import java.util.Scanner;

public class MiAmore {

    public static void main(String[] args) {

        System.out.println("Bienvenue Mi Amore !");
        System.out.println("Ici, pas de Bernoulli ni de Poiseuille.");
        System.out.println("Juste un nombre entre 1 et 100 à deviner.");
        System.out.println("Normalement, c'est plus facile que le partiel de physique.");

        Random hasard = new Random();
        int nombreSecret = hasard.nextInt(100) + 1;

        Scanner clavier = new Scanner(System.in);

        System.out.println("Alors Mi Amore, fais chauffer tes neurones !");
        System.out.println("Bernoulli compte sur toi, propose un nombre :");

        int proposition = clavier.nextInt();
int tentatives = 1;

while (proposition != nombreSecret) {

    if (proposition < nombreSecret) {
        System.out.println("Trop petit Mi Amore !");
        System.out.println("Même le débit de Poiseuille est plus élevé.");
    } else {
        System.out.println("Trop grand Mi Amore !");
        System.out.println("Doucement, tu vas exploser la pression !");
    }

    if (tentatives == 5) {
        System.out.println("Ton cerveau subit des pertes de charge !");
    }

    if (tentatives == 10) {
        System.out.println("Ton raisonnement passe en régime turbulent !");
    }

    System.out.println("Bernoulli te laisse une autre chance :");
    proposition = clavier.nextInt();
    tentatives++;
}

System.out.println("Bravo Mi Amore, tu as trouvé !");
System.out.println("Même Newton serait fier de toi.");
System.out.println("Nombre de tentatives : " + tentatives);

if (tentatives <= 3) {
    System.out.println("Bernoulli veut ton autographe !");
} else if (tentatives <= 7) {
    System.out.println("Pas mal Mi Amore, tu valides ton semestre !");
} else {
    System.out.println("Même Poiseuille aurait trouvé plus vite.");
    System.out.println("Direction les rattrapages Mi Amore !");
}
}}
