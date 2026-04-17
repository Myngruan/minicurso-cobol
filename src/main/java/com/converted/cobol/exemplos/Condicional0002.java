package com.converted.cobol.exemplos;

import java.io.*;
import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Convertido do programa COBOL: CONDICIONAL0002
 * @author auto-converted
 */
public class Condicional0002 {

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    private int nota = 0;

    // ── Ponto de entrada ─────────────────────────────────────────────────
    public void run() {
        try {
            menu();
        } catch (Exception e) {
            System.err.println("Erro: " + e.getMessage());
        }
    }

    // ── Parágrafos convertidos ────────────────────────────────────────────
    private void menu() {
        System.out.print("NOTA: ");
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        nota = scanner.nextInt();

        // O comando EVALUATE fornece uma notação abreviada para uma série
        // de declarações IF.
        if (nota < 5) {
            System.out.println("REPROVADO");
        } else if (nota >= 5 && nota < 7) {
            System.out.println("RECUPERACAO");
        } else if (nota >= 7 && nota <= 10) {
            System.out.println("APROVADO");
        } else {
            System.out.println("NOTA INVALIDA");
        }
    }

    // ── main ─────────────────────────────────────────────────────────────
    public static void main(String[] args) throws Exception {
        new Condicional0002().run();
    }
}