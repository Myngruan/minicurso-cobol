package com.converted.cobol.exemplos;

import java.io.*;
import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Convertido do programa COBOL: CALCULAR-AREA
 * @author auto-converted
 */
public class CalcularArea {

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    private int largura = 0;
    private int altura = 0;
    private int resultado = 0;

    // ── Ponto de entrada ─────────────────────────────────────────────────
    public void run() {
        try {
            inicio();
        } catch (IOException e) {
            System.err.println("Erro de I/O: " + e.getMessage());
        }
    }

    // ── Parágrafos convertidos ────────────────────────────────────────────
    private void inicio() throws IOException {
        // DISPLAY "LARGURA: "
        System.out.print("LARGURA: ");
        // ACCEPT LARGURA
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String inputLargura = reader.readLine();
        largura = Integer.parseInt(inputLargura.trim());

        // DISPLAY "ALTURA : "
        System.out.print("ALTURA : ");
        // ACCEPT ALTURA
        String inputAltura = reader.readLine();
        altura = Integer.parseInt(inputAltura.trim());

        // MULTIPLY LARGURA BY ALTURA GIVING RESULTADO
        resultado = largura * altura;

        // DISPLAY "AREA : " RESULTADO
        System.out.println("AREA : " + resultado);

        // STOP RUN
        return;
    }

    // ── main ─────────────────────────────────────────────────────────────
    public static void main(String[] args) throws Exception {
        new CalcularArea().run();
    }
}