package org.example;

import java.util.Random;
import java.util.Scanner;

public class Gra {
    private final Random r = new Random();

    public int ruchNaLiczbe(String s) {
        if (s.equals("A") || s.equals("X")) return 2; // Papier
        if (s.equals("B") || s.equals("Y")) return 1; // Kamień
        return 3; // Nożyce
    }

    public int wynikRundy(String opp, String ja) {
        int o = ruchNaLiczbe(opp);
        int j = ruchNaLiczbe(ja);
        if (o == j) return 3;
        if ((j == 1 && o == 3) || (j == 2 && o == 1) || (j == 3 && o == 2)) return 6;
        return 0;
    }

    public int pktZaRunde(String opp, String ja) {
        return ruchNaLiczbe(ja) + wynikRundy(opp, ja);
    }

    public int suma(String[] linie) {
        int sum = 0;
        for (String l : linie) {
            String[] t = l.split(" ");
            sum += pktZaRunde(t[0], t[1]);
        }
        return sum;
    }

    public String losuj() {
        int x = r.nextInt(3) + 1;
        if (x == 2) return "A";
        if (x == 1) return "B";
        return "C";
    }

    public void graj() {
        Scanner sc = new Scanner(System.in);
        int sumaPkt = 0;

        while (true) {
            System.out.println("Twój ruch (X/Y/Z) lub Q żeby wyjść:");
            String ja = sc.nextLine().trim().toUpperCase();
            if (ja.equals("Q")) break;
            if (!ja.equals("X") && !ja.equals("Y") && !ja.equals("Z")) {
                System.out.println("Błędny ruch.");
                continue;
            }

            String opp = losuj();
            System.out.println("Przeciwnik: " + opp);

            int pkt = pktZaRunde(opp, ja);
            sumaPkt += pkt;

            System.out.println("Punkty tej rundy: " + pkt);
            System.out.println("Suma punktów: " + sumaPkt);
            System.out.println();
        }

        System.out.println("Koniec gry, wynik: " + sumaPkt);
    }
}
