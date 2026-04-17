package com.converted.cobol.exemplos;

import java.io.*;
import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Convertido do programa COBOL: NIVEL
 * @author auto-converted
 */
public class Nivel {

    // ── Inner classes para estruturas de dados (nível 01) ─────────────────
    static class WsData {
        int dia = 27;
        int mes = 10;
        int ano = 2018;
    }

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    private WsData wsData = new WsData();
    private String cor = "AZUL";
    private static final double PI = 3.14159;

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
        displayWsData();
        displayDia();
        displayDiaMes();
    }

    private void displayWsData() {
        System.out.println(wsData.dia + "/" + wsData.mes + "/" + wsData.ano);
    }

    private void displayDia() {
        System.out.println(wsData.dia);
    }

    private void displayDiaMes() {
        System.out.println(wsData.dia + "/" + wsData.mes);
    }

    // ── main ─────────────────────────────────────────────────────────────
    public static void main(String[] args) throws Exception {
        new Nivel().run();
    }
}