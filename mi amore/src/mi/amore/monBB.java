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
    }
    
}
