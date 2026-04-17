package com.converted.cobol.exemplos;

import java.io.*;
import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Convertido do programa COBOL: FATORIAL
 * @author auto-converted
 */
public class Fatorial {

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    private int fact = 0;
    private int n = 0;
    private int i = 0;
    private int ix = 0;
    private int factx = 0;

    // ── Ponto de entrada ─────────────────────────────────────────────────
    public void run() {
        try {
            initialization();
            processRecords();
            termination();
        } catch (Exception e) {
            System.err.println("Erro: " + e.getMessage());
        }
    }

    // ── Parágrafos convertidos ────────────────────────────────────────────
    private void initialization() {
        n = 5;
        i = 0;
        fact = 1;
        System.out.println("FATORIAL: ");
    }

    private void processRecords() {
        while (!(i > n)) {
            ix = i;
            factx = fact;
            System.out.println(ix + "!= " + factx);
            i = i + 1;
            try {
                fact = i * fact;
            } catch (ArithmeticException e) {
                System.out.println("VALOR MUITO GRANDE");
            }
        }
    }

    private void termination() {
        // Nenhuma operação de término necessária
    }

    // ── main ─────────────────────────────────────────────────────────────
    public static void main(String[] args) throws Exception {
        new Fatorial().run();
    }
}