package tarea1;

import java.util.Random;

public class Aleatorios {
    public static void main(String[] args) {
        Random random = new Random();
        for (int i = 0; i < 40; i++) {
            System.out.println(random.nextInt(101)); // entre 0 y 100
        }
    }
}