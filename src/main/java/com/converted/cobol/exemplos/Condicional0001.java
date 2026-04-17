package com.converted.cobol.exemplos;

import java.util.Scanner;

/**
 * Classe convertida do programa COBOL: CONDICIONAL0001
 * 
 * Arquivo original: condicional-1.COB
 * 
 * ⚠️ Conversão via regras - revisar manualmente
 *
 * @generated Conversão automática COBOL → Java 21
 * @since 2026-04-17
 */
public class Condicional0001 {

    // ========== Campos ==========

    /** Origem COBOL: VALOR
    PIC: 9(5) */
    private int valor;

    // ========== Construtor ==========

    public Condicional0001() {
        // Inicialização padrão
    }

    // ========== Métodos ==========

    /**
     * Origem COBOL: MAIN-PROCEDURE
     */
    public void mainProcedure() {
        System.out.println("VALOR: ");
                Scanner scanner = new Scanner(System.in);
        valor = scanner.nextInt();
                if (valor != 10) {
                if (valor > 10) {
                System.out.println("VALOR EH MAIOR QUE 10!");
                } else {
                System.out.println("VALOR EH MENOR QUE 10!");
                }
                } else {
                System.out.println("VALOR EH IGUAL A 10!");
    }

    /**
     * Origem COBOL: END-IF
     */
    public void endIf() {
        return; // STOP RUN
                // TODO: [CONVERSÃO MANUAL NECESSÁRIA] Comando COBOL não suportado
                // Original: END PROGRAM CONDICIONAL0001
                // Tipo: CobolCommandType.UNKNOWN
    }

    /**
     * Ponto de entrada do programa
     */
    public static void main(String[] args) {
        new Condicional0001().mainProcedure();
    }

    // ========== Getters e Setters ==========

    public int getValor() {
        return this.valor;
    }
    
    public void setValor(int valor) {
        this.valor = valor;
    }

}