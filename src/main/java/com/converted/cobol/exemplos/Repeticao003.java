package com.converted.cobol.exemplos;

import java.io.*;
import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Convertido do programa COBOL: REPETICAO003
 * @author auto-converted
 */
public class Repeticao003 {

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    private int i = 0;

    // ── Ponto de entrada ─────────────────────────────────────────────────
    public void run() {
        initialization();
        processLoop();
        termination();
    }

    // ── Parágrafos convertidos ────────────────────────────────────────────
    private void initialization() {
        // COBOL: A
        // Inicialização do loop
    }

    private void processLoop() {
        // COBOL: PERFORM B VARYING I FROM 1 BY 1 UNTIL I=5
        for (i = 1; i < 5; i++) {
            displayI();
        }
    }

    private void displayI() {
        // COBOL: DISPLAY I
        System.out.println(i);
    }

    private void termination() {
        // COBOL: STOP RUN
        return;
    }

    // ── main ─────────────────────────────────────────────────────────────
    public static void main(String[] args) throws Exception {
        new Repeticao003().run();
    }
}