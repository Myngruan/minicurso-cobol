package com.converted.cobol.exemplos.exercicios;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Convertido do programa COBOL: YOUR-PROGRAM-NAME
 * @author auto-converted
 */
public class YourProgramName {

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    private int n1 = 0;
    private int n2 = 0;
    private int n3 = 0;
    private BigDecimal mediaPond = BigDecimal.ZERO;

    // ── Ponto de entrada ─────────────────────────────────────────────────
    public void run() {
        try {
            mainProcedure();
        } catch (IOException e) {
            System.err.println("Erro de I/O: " + e.getMessage());
        }
    }

    // ── Parágrafos convertidos ────────────────────────────────────────────
    private void mainProcedure() throws IOException {
        display("DIGITE A PRIMERIA NOTA DO ALUNO");
        n1 = Integer.parseInt(readInput());
        display("DIGITE A SEGUNDA NOTA DO ALUNO");
        n2 = Integer.parseInt(readInput());
        display("DIGITE A TERCEIRA NOTA DO ALUNO");
        n3 = Integer.parseInt(readInput());
        computeMediaPond();
        display("RESULTADO: " + mediaPond);
    }

    private void computeMediaPond() {
        // COMPUTE MEDIA_POND = ((N1)+(N2*2)+(N3*3))/6
        BigDecimal n1BD = BigDecimal.valueOf(n1);
        BigDecimal n2BD = BigDecimal.valueOf(n2);
        BigDecimal n3BD = BigDecimal.valueOf(n3);
        mediaPond = n1BD.add(n2BD.multiply(BigDecimal.valueOf(2)))
                        .add(n3BD.multiply(BigDecimal.valueOf(3)))
                        .divide(BigDecimal.valueOf(6), 2, RoundingMode.HALF_UP);
    }

    private void display(String message) {
        System.out.println(message);
    }

    private String readInput() throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        return reader.readLine();
    }

    // ── main ─────────────────────────────────────────────────────────────
    public static void main(String[] args) throws Exception {
        new YourProgramName().run();
    }
}