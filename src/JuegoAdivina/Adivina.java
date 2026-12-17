package JuegoAdivina;

import java.util.Random;
import java.util.Scanner;

public class Adivina {
    static void main() {
        Scanner sc = new Scanner(System.in);
        Random randi = new Random();
        boolean jugarOtraVez = true;

        System.out.print("== JUEGA A ADIVINA EL NUMERO == ");

        while (jugarOtraVez) {
            System.out.print("\n Elige una dificultad:: ");
            System.out.print("1- Facil (1 al 10, 5 intentos)");
            System.out.print("2- Medio (1 al 50, 7 intentos)");
            System.out.print("3- Dificil (1 al 100, 8 intentos)");
            System.out.print("\n == Nivel==");
            int opcion = sc.nextInt();

            int Maximo = 10;
            int intentosMax = 5;
            if (opcion == 2) {
                Maximo = 50;
                intentosMax = 7;

            }
            if (opcion == 3) {
                Maximo = 100;
                intentosMax = 8;

            }
            int numeroSecreto = randi.nextInt(Maximo);
            int intentos = 0;
            boolean acertado = false;
            System.out.println(" He pensado un número del 1 al " + Maximo + " . ¡Adivina!");
            while (intentos < intentosMax && !acertado) {
                System.out.print(": intentos:" + (intentos + 1) + "/" + intentosMax);
                int intento = sc.nextInt();
                intentos++;

                if (intento == numeroSecreto) {
                    System.out.print(" ¡Has Ganado! Lo has acertado en " + intentos + " intentos");
                    acertado = true;
                } else if (intento < numeroSecreto) {
                    System.out.print("El numero es Mayor:");

                } else {
                    System.out.print("El numero es Menor: ");
                }
            }
            if (!acertado) {
                System.out.print("Has perdido el numero era : " + numeroSecreto);
            }
            System.out.print("\n ¿Quieres jugar otra vez? (s/n)");
            String respuesta = sc.next();
            if (!respuesta.equalsIgnoreCase("s")) {
                jugarOtraVez = false;

            }

        }
        System.out.print("¡Gracias por jugar!");
        sc.close();


    }
}
