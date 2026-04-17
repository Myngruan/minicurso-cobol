package com.converted.cobol.exemplos;

import java.io.*;
import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Convertido do programa COBOL: FIBONACCI
 * @author auto-converted
 */
public class Fibonacci {

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    private int i = 0;
    private int firstNumber = 0;
    private int secondNumber = 1;
    private int tempNumber = 1;
    private int displayNumber = 0;

    // ── Ponto de entrada ─────────────────────────────────────────────────
    public void run() {
        try {
            initialization();
            processFibonacci();
            termination();
        } catch (Exception e) {
            System.err.println("Erro: " + e.getMessage());
        }
    }

    // ── Parágrafos convertidos ────────────────────────────────────────────
    private void initialization() {
        // Inicialização dos valores já está nos campos
    }

    private void processFibonacci() {
        // MOVE FIRST-NUMBER TO DISPLAY-NUMBER
        displayNumber = firstNumber;
        // DISPLAY DISPLAY-NUMBER
        System.out.println(displayNumber);

        // MOVE SECOND-NUMBER TO DISPLAY-NUMBER
        displayNumber = secondNumber;
        // DISPLAY DISPLAY-NUMBER
        System.out.println(displayNumber);

        // PERFORM VARYING I FROM 1 BY 1 UNTIL I = 8
        for (i = 1; i <= 8; i++) {
            // ADD FIRST-NUMBER TO SECOND-NUMBER GIVING TEMP-NUMBER
            tempNumber = firstNumber + secondNumber;
            // MOVE SECOND-NUMBER TO FIRST-NUMBER
            firstNumber = secondNumber;
            // MOVE TEMP-NUMBER TO SECOND-NUMBER
            secondNumber = tempNumber;
            // MOVE TEMP-NUMBER TO DISPLAY-NUMBER
            displayNumber = tempNumber;
            // DISPLAY DISPLAY-NUMBER
            System.out.println(displayNumber);
        }
    }

    private void termination() {
        // Nada a fazer na terminação
    }

    // ── main ─────────────────────────────────────────────────────────────
    public static void main(String[] args) throws Exception {
        new Fibonacci().run();
    }
}