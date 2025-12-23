package com.decoder.merrychristmas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Random;

@SpringBootApplication
public class MerryChristmasApplication {

    static final String RESET = "\u001B[0m";
    static final String VERDE = "\u001B[32m";
    static final String MARROM = "\u001B[33m";
    static final String AMARELO = "\u001B[33;1m";
    static final String VERMELHO = "\u001B[31m";
    static final String AZUL = "\u001B[34m";

    public static void main(String[] args) throws InterruptedException {
        SpringApplication.run(MerryChristmasApplication.class, args);

        Thread.sleep(10000);
        int altura = 9;
        int larguraTronco = 3;
        int larguraMaxima = altura * 2 - 1;

        Random random = new Random();

        // Estrela
        System.out.println(" ".repeat((larguraMaxima - 1) / 2)
                + AMARELO + "★" + RESET);
        Thread.sleep(300);

        // Copa da árvore
        for (int i = 0; i < altura; i++) {
            int larguraLinha = i * 2 + 1;
            int espacos = (larguraMaxima - larguraLinha) / 2;

            System.out.print(" ".repeat(espacos));

            for (int j = 0; j < larguraLinha; j++) {
                if (random.nextInt(10) < 2) {
                    String[] cores = {VERMELHO, AZUL, AMARELO};
                    System.out.print(cores[random.nextInt(cores.length)] + "o" + RESET);
                } else {
                    System.out.print(VERDE + "*" + RESET);
                }
            }

            System.out.println();
            Thread.sleep(200);
        }

        // Tronco centralizado
        int espacosTronco = (larguraMaxima - larguraTronco) / 2;
        for (int i = 0; i < 2; i++) {
            System.out.print(" ".repeat(espacosTronco));
            System.out.println(MARROM + "|||"+ RESET);
            Thread.sleep(200);
        }

        // Mensagem final
        Thread.sleep(400);
        System.out.println();
        System.out.println(AMARELO + "FELIZ NATAL, DEVS! ☕☕☕" + RESET);
        System.out.println(AMARELO + "🎄🎄🎄🎄🎄🎄🎄🎄🎄🎄" + RESET);
        Thread.sleep(800);
        System.out.println();
        System.out.println(AZUL + "Feito com Java e Spring" + RESET);
    }

}
