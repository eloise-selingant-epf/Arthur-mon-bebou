/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mi.amore;

import java.util.Random;
import java.util.Scanner;

public class MiAmore {

    public static void main(String[] args) {
        
Scanner clavier = new Scanner(System.in);
int rejouer;

do {
   
        System.out.println("Bienvenue Mi Amore !");
        System.out.println("Ici, pas de Bernoulli ni de Poiseuille.");
        System.out.println("Juste un nombre entre 1 et 100 à deviner.");
        System.out.println("Normalement, c'est plus facile que le partiel de physique.");

System.out.println("Choisis ton niveau de souffrance Mi Amore :");
System.out.println("1 - Bernoulli sans pertes de charge");
System.out.println("2 - Poiseuille sous pression");
System.out.println("3 - Partiel de physique sans calculatrice");
System.out.println("4 - Diagonalisation de l'enfer");

int niveau = clavier.nextInt();
int maximum;

switch (niveau) {
    case 1:
        maximum = 10;
        break;

    case 2:
        maximum = 100;
        break;

    case 3:
        maximum = 1000;
        break;

    case 4:
        maximum = 10000;
        break;

    default:
        maximum = 100;
        System.out.println("Même choisir un niveau est compliqué Mi Amore !");
}

Random hasard = new Random();
int nombreSecret = hasard.nextInt(maximum) + 1;

System.out.println("Devine un nombre entre 1 et " + maximum);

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
System.out.println("Alors Mi Amore, on remet la pression ?");
    System.out.println("1 - Rejouer, Bernoulli croit en moi !");
    System.out.println("2 - Quitter, j'ai assez souffert.");

    rejouer = clavier.nextInt();

} while (rejouer == 1);

System.out.println("Arrivederci Mi Amore !");
System.out.println("Que la résultante des forces soit avec toi.");

Clavier.close();
}}
