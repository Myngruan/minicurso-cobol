package com.converted.cobol.exemplos;

import java.io.*;
import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Convertido do programa COBOL: CONDICIONAL0001
 * @author auto-converted
 */
public class Condicional0001 {

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    private int valor = 0;

    // ── Ponto de entrada ─────────────────────────────────────────────────
    public void run() {
        try {
            mainProcedure();
        } catch (Exception e) {
            System.err.println("Erro: " + e.getMessage());
        }
    }

    // ── Parágrafos convertidos ────────────────────────────────────────────
    private void mainProcedure() {
        System.out.print("VALOR: ");
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        valor = scanner.nextInt();

        if (valor != 10) {
            if (valor > 10) {
                System.out.println("VALOR EH MAIOR QUE 10!");
            } else {
                System.out.println("VALOR EH MENOR QUE 10!");
            }
        } else {
            System.out.println("VALOR EH IGUAL A 10!");
        }
    }

    // ── main ─────────────────────────────────────────────────────────────
    public static void main(String[] args) throws Exception {
        new Condicional0001().run();
    }
}