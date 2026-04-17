package com.converted.cobol.exemplos.exercicios;

import java.util.Scanner;

/**
 * Classe convertida do programa COBOL: YOUR-PROGRAM-NAME
 * 
 * Arquivo original: exercicio-11.cbl
 * 
 * ⚠️ Conversão via regras - revisar manualmente
 *
 * @generated Conversão automática COBOL → Java 21
 * @since 2026-04-17
 */
public class Exercicio11 {

    // ========== Campos ==========

    /** Origem COBOL: N1
    PIC: 9(4) */
    private int n1;
    /** Origem COBOL: RESULT
    PIC: 9(4) */
    private int result;
    /** Origem COBOL: RESTO
    PIC: 9(4) */
    private int resto;

    // ========== Construtor ==========

    public Exercicio11() {
        // Inicialização padrão
    }

    // ========== Métodos ==========

    /**
     * Origem COBOL: MAIN-PROCEDURE
     */
    public void mainProcedure() {
        System.out.println("DIGITE UM NÚMERO:");
                Scanner scanner = new Scanner(System.in);
        n1 = scanner.nextInt();
                result = n1 / 2;
                System.out.println("RESTO DA DIVISAO:\" RESTO");
                if (resto == 1) {
                System.out.println("ESSE NUMERO EH IMPAR");
                } else {
                System.out.println("ESSE NUMERO EH PAR");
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
        new Exercicio11().mainProcedure();
    }

    // ========== Getters e Setters ==========

    public int getN1() {
        return this.n1;
    }
    
    public void setN1(int n1) {
        this.n1 = n1;
    }

    public int getResult() {
        return this.result;
    }
    
    public void setResult(int result) {
        this.result = result;
    }

    public int getResto() {
        return this.resto;
    }
    
    public void setResto(int resto) {
        this.resto = resto;
    }

}