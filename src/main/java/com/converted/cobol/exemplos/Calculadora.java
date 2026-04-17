package com.converted.cobol.exemplos;

import java.io.*;
import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Convertido do programa COBOL: CALCULADORA
 * @author auto-converted
 */
public class Calculadora {

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    private int num1 = 0;
    private int num2 = 0;
    private int opcao = 0;
    private int result = 0;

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
        System.out.println("ENTRE COM 2 VALORES");
        num1 = readInt();
        num2 = readInt();

        System.out.println("====== OPCOES ======");
        System.out.println("1 - ADICAO");
        System.out.println("2 - SUBTRACAO");
        System.out.println("3 - MULTIPLICACAO");
        System.out.println("4 - DIVISAO");
        System.out.println("====================");
        opcao = readInt();

        switch (opcao) {
            case 1 -> soma();
            case 2 -> sub();
            case 3 -> mult();
            case 4 -> div();
            default -> System.out.println("OPCAO INVALIDA!");
        }
    }

    private void soma() {
        result = num1 + num2;
        System.out.println("SOMA: " + result);
    }

    private void sub() {
        result = num1 - num2;
        System.out.println("SUBTRACAO: " + result);
    }

    private void mult() {
        result = num1 * num2;
        System.out.println("MULTIPLICACAO: " + result);
    }

    private void div() {
        if (num2 != 0) {
            result = num1 / num2;
            System.out.println("DIVISAO: " + result);
        } else {
            System.out.println("ERRO: DIVISAO POR ZERO!");
        }
    }

    private int readInt() {
        try {
            BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
            return Integer.parseInt(reader.readLine());
        } catch (IOException e) {
            System.err.println("Erro na leitura: " + e.getMessage());
            return 0;
        }
    }

    // ── main ─────────────────────────────────────────────────────────────
    public static void main(String[] args) throws Exception {
        new Calculadora().run();
    }
}