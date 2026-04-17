package com.converted.cobol.exemplos.exercicios;

import java.util.Scanner;

/**
 * Classe convertida do programa COBOL: YOUR-PROGRAM-NAME
 * 
 * Arquivo original: exercicio-12.cbl
 * 
 * ⚠️ Conversão via regras - revisar manualmente
 *
 * @generated Conversão automática COBOL → Java 21
 * @since 2026-04-17
 */
public class Exercicio12 {

    // ========== Campos ==========

    /** Origem COBOL: N1
    PIC: S9(4) */
    private int n1;

    // ========== Construtor ==========

    public Exercicio12() {
        // Inicialização padrão
    }

    // ========== Métodos ==========

    /**
     * Origem COBOL: MAIN-PROCEDURE
     */
    public void mainProcedure() {
        System.out.println("DIGITE UM NUMERO");
                Scanner scanner = new Scanner(System.in);
        n1 = scanner.nextInt();
                if (n1 == 0) {
                System.out.println("ESSE NUMERO EH IGUAL A 0");
                } else {
                if (n1 > 0) {
                System.out.println("ESSE NUMERO EH POSITIVO");
                } else {
                System.out.println("ESSE NUMERO EH NEGATIVO");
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
        new Exercicio12().mainProcedure();
    }

    // ========== Getters e Setters ==========

    public int getN1() {
        return this.n1;
    }
    
    public void setN1(int n1) {
        this.n1 = n1;
    }

}