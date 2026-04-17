package com.converted.cobol.exemplos.exercicios;

import java.io.*;
import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Convertido do programa COBOL: YOUR-PROGRAM-NAME
 * @author auto-converted
 */
public class Exercicio2 {

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    private int qtdCavalo = 0;
    private int qtdFerraduras = 0;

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
        System.out.println("DIGITE A QUANTIDADE DE CAVALOS");
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        qtdCavalo = scanner.nextInt();
        qtdFerraduras = qtdCavalo * 4;
        System.out.println("QUANTIDADE DE FERRADURAS NECESSARIAS: " + qtdFerraduras);
    }

    // ── main ─────────────────────────────────────────────────────────────
    public static void main(String[] args) throws Exception {
        new Exercicio2().run();
    }
}