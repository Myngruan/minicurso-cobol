package com.converted.cobol.exemplos;

import java.io.*;
import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Convertido do programa COBOL: REPETICAO002
 * @author auto-converted
 */
public class Repeticao002 {

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    private int i = 1;

    // ── Ponto de entrada ─────────────────────────────────────────────────
    public void run() {
        mainProcedure();
    }

    // ── Parágrafos convertidos ────────────────────────────────────────────
    private void mainProcedure() {
        performA();
    }

    private void performA() {
        while (i != 10) {
            displayI();
            add1ToI();
        }
    }

    private void displayI() {
        System.out.println(i);
    }

    private void add1ToI() {
        i = i + 1;
    }

    // ── main ─────────────────────────────────────────────────────────────
    public static void main(String[] args) throws Exception {
        new Repeticao002().run();
    }
}