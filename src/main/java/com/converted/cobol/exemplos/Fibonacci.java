package com.converted.cobol.exemplos;

/**
 * Classe convertida do programa COBOL: FIBONACCI
 * 
 * Arquivo original: fibonacci.cbl
 * 
 * ⚠️ Conversão via regras - revisar manualmente
 *
 * @generated Conversão automática COBOL → Java 21
 * @since 2026-04-17
 */
public class Fibonacci {

    // ========== Campos ==========

    /** Origem COBOL: I
    PIC: 9(4) */
    private int i;
    /** Origem COBOL: FIRST-NUMBER
    PIC: 9(4) */
    private int firstNumber;
    /** Origem COBOL: SECOND-NUMBER
    PIC: 9(4) */
    private int secondNumber;
    /** Origem COBOL: TEMP-NUMBER
    PIC: 9(4) */
    private int tempNumber;
    /** Origem COBOL: DISPLAY-NUMBER
    PIC: 9(4) */
    private int displayNumber;

    // ========== Construtor ==========

    public Fibonacci() {
        // Inicialização padrão
        this.i = 0;
        this.firstNumber = 0;
        this.secondNumber = 1;
        this.tempNumber = 1;
    }

    // ========== Métodos ==========

    /**
     * Origem COBOL: END-PERFORM
     */
    public void endPerform() {
        return; // STOP RUN
    }

    /**
     * Ponto de entrada do programa
     */
    public static void main(String[] args) {
        new Fibonacci().endPerform();
    }

    // ========== Getters e Setters ==========

    public int getI() {
        return this.i;
    }
    
    public void setI(int i) {
        this.i = i;
    }

    public int getFirstNumber() {
        return this.firstNumber;
    }
    
    public void setFirstNumber(int firstNumber) {
        this.firstNumber = firstNumber;
    }

    public int getSecondNumber() {
        return this.secondNumber;
    }
    
    public void setSecondNumber(int secondNumber) {
        this.secondNumber = secondNumber;
    }

    public int getTempNumber() {
        return this.tempNumber;
    }
    
    public void setTempNumber(int tempNumber) {
        this.tempNumber = tempNumber;
    }

    public int getDisplayNumber() {
        return this.displayNumber;
    }
    
    public void setDisplayNumber(int displayNumber) {
        this.displayNumber = displayNumber;
    }

}