package com.converted.cobol.exemplos;

import java.io.*;
import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Convertido do programa COBOL: VARIAVEIS
 * @author auto-converted
 */
public class Variaveis {

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    private int num = 12345;
    private String evento = "FLASHCLIP";
    private String nome = "51&$A";
    private int num1 = -123;
    private BigDecimal num2 = new BigDecimal("-123.45");

    // ── Ponto de entrada ─────────────────────────────────────────────────
    public void run() {
        try {
            initialization();
        } catch (Exception e) {
            System.err.println("Erro: " + e.getMessage());
        }
    }

    // ── Parágrafos convertidos ────────────────────────────────────────────
    private void initialization() {
        display(num);
        display(evento);
        display(nome);
        display(num1);
        display(num2);
    }

    private void display(int value) {
        System.out.println(value);
    }

    private void display(String value) {
        System.out.println(value);
    }

    private void display(BigDecimal value) {
        System.out.println(value);
    }

    // ── main ─────────────────────────────────────────────────────────────
    public static void main(String[] args) throws Exception {
        new Variaveis().run();
    }
}