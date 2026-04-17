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
    private String diaMes = "";
    private String cor = "AZUL";
    private double pi = 3.14159;

    // ── Ponto de entrada ─────────────────────────────────────────────────
    public void run() {
        initialization();
        mainProcedure();
        termination();
    }

    // ── Parágrafos convertidos ────────────────────────────────────────────
    private void initialization() {
        // Inicialização de variáveis já feita nas declarações
        diaMes = String.format("%02d%02d", wsData.dia, wsData.mes);
    }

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
        System.out.println(diaMes);
    }

    private void termination() {
        // Nenhuma operação de limpeza necessária
    }

    // ── main ─────────────────────────────────────────────────────────────
    public static void main(String[] args) throws Exception {
        new Nivel().run();
    }
}