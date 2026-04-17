package com.converted.cobol.exemplos.exercicios;

import java.util.Scanner;

/**
 * Classe convertida do programa COBOL: YOUR-PROGRAM-NAME
 * 
 * Arquivo original: exercicio-17.cbl
 * 
 * ⚠️ Conversão via regras - revisar manualmente
 *
 * @generated Conversão automática COBOL → Java 21
 * @since 2026-04-17
 */
public class Exercicio17 {

    // ========== Campos ==========

    /** Origem COBOL: n1
    PIC: 9(2) */
    private int n1;
    /** Origem COBOL: n2
    PIC: 9(2) */
    private int n2;
    /** Origem COBOL: soma
    PIC: 9(2) */
    private int soma;

    // ========== Construtor ==========

    public Exercicio17() {
        // Inicialização padrão
    }

    // ========== Métodos ==========

    /**
     * Origem COBOL: MAIN-PROCEDURE
     */
    public void mainProcedure() {
        System.out.println("digite o primeiro numero:");
                Scanner scanner = new Scanner(System.in);
        n1 = scanner.nextInt();
                System.out.println("digite o segundo numero:");
                Scanner scanner = new Scanner(System.in);
        n2 = scanner.nextInt();
                if (n1 == 0 || n2 == 0) {
                System.out.println("os dois numeros devem ser diferentes de 0");
                } else {
                soma = n1+n2;
                System.out.println("soma dos numeros\" soma");
                }
                return; // STOP RUN
                // TODO: [CONVERSÃO MANUAL NECESSÁRIA] Comando COBOL não suportado
                // Original: END PROGRAM YOUR-PROGRAM-NAME
                // Tipo: CobolCommandType.UNKNOWN
    }

    /**
     * Ponto de entrada do programa
     */
    public static void main(String[] args) {
        new Exercicio17().mainProcedure();
    }

    // ========== Getters e Setters ==========

    public int getN1() {
        return this.n1;
    }
    
    public void setN1(int n1) {
        this.n1 = n1;
    }

    public int getN2() {
        return this.n2;
    }
    
    public void setN2(int n2) {
        this.n2 = n2;
    }

    public int getSoma() {
        return this.soma;
    }
    
    public void setSoma(int soma) {
        this.soma = soma;
    }

}