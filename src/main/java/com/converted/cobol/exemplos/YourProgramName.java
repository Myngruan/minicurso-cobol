package com.converted.cobol.exemplos;

import java.io.*;
import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Convertido do programa COBOL: YOUR-PROGRAM-NAME
 * @author auto-converted
 */
public class YourProgramName {

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    private int contador = 0;

    // ── Ponto de entrada ─────────────────────────────────────────────────
    public void run() {
        try {
            initialization();
            termination();
        } catch (Exception e) {
            System.err.println("Erro: " + e.getMessage());
        }
    }

    // ── Parágrafos convertidos ────────────────────────────────────────────
    private void initialization() {
        // COBOL: MAIN-PROCEDURE
        for (int i = 0; i < 5; i++) {
            b();
        }
    }

    private void b() {
        // COBOL: B
        System.out.println("FlashCLIP");
    }

    private void termination() {
        // COBOL: STOP RUN
        System.exit(0);
    }

    // ── main ─────────────────────────────────────────────────────────────
    public static void main(String[] args) throws Exception {
        new YourProgramName().run();
    }
}