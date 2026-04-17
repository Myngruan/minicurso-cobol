package com.converted.cobol.exemplos.exercicios;

import java.util.Scanner;

/**
 * Classe convertida do programa COBOL: YOUR-PROGRAM-NAME
 * 
 * Arquivo original: exercicio-13.cbl
 * 
 * ⚠️ Conversão via regras - revisar manualmente
 *
 * @generated Conversão automática COBOL → Java 21
 * @since 2026-04-17
 */
public class Exercicio13 {

    // ========== Campos ==========

    /** Origem COBOL: WRK-HOMENS
    PIC: 9(4) */
    private int wrkHomens;
    /** Origem COBOL: WRK-MULHERES
    PIC: 9(4) */
    private int wrkMulheres;
    /** Origem COBOL: TOTAL
    PIC: 9(4) */
    private int total;

    // ========== Construtor ==========

    public Exercicio13() {
        // Inicialização padrão
    }

    // ========== Métodos ==========

    /**
     * Origem COBOL: MAIN-PROCEDURE
     */
    public void mainProcedure() {
        System.out.println("DIGITE A QTD DE HOMENS");
                Scanner scanner = new Scanner(System.in);
        wrkHomens = scanner.nextInt();
                System.out.println("DIGITE A QTD DE MULHERES");
                Scanner scanner = new Scanner(System.in);
        wrkMulheres = scanner.nextInt();
                System.out.println("HOMENS:\" WRK-HOMENS \"MULHERES:\" WRK-MULHERES");
                // ADD não parseado
                if (wrkHomens == wrkMulheres) {
                System.out.println("IGUAIS");
                }
                if (wrkHomens > wrkMulheres) {
                System.out.println("HOMENS");
                }
                if (wrkMulheres > wrkHomens) {
                System.out.println("MULHERES");
                }
                System.out.println("TOTAL DE PESSOAS:\" TOTAL");
                return; // STOP RUN
                // TODO: [CONVERSÃO MANUAL NECESSÁRIA] Comando COBOL não suportado
                // Original: END PROGRAM YOUR-PROGRAM-NAME
                // Tipo: CobolCommandType.UNKNOWN
    }

    /**
     * Ponto de entrada do programa
     */
    public static void main(String[] args) {
        new Exercicio13().mainProcedure();
    }

    // ========== Getters e Setters ==========

    public int getWrkHomens() {
        return this.wrkHomens;
    }
    
    public void setWrkHomens(int wrkHomens) {
        this.wrkHomens = wrkHomens;
    }

    public int getWrkMulheres() {
        return this.wrkMulheres;
    }
    
    public void setWrkMulheres(int wrkMulheres) {
        this.wrkMulheres = wrkMulheres;
    }

    public int getTotal() {
        return this.total;
    }
    
    public void setTotal(int total) {
        this.total = total;
    }

}