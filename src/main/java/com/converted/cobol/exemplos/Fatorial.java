package com.converted.cobol.exemplos;

/**
 * Classe convertida do programa COBOL: FATORIAL
 * 
 * Arquivo original: fatorial.cbl
 * 
 * ⚠️ Conversão via regras - revisar manualmente
 *
 * @generated Conversão automática COBOL → Java 21
 * @since 2026-04-17
 */
public class Fatorial {

    // ========== Campos ==========

    /** Origem COBOL: FACT
    PIC: 9(4) */
    private int fact;
    /** Origem COBOL: N
    PIC: 9(2) */
    private int n;
    /** Origem COBOL: I
    PIC: 9(1) */
    private int i;
    /** Origem COBOL: IX
    PIC: 9(2) */
    private int ix;
    /** Origem COBOL: FACTX
    PIC: 9(3) */
    private int factx;

    // ========== Construtor ==========

    public Fatorial() {
        // Inicialização padrão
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
        new Fatorial().endPerform();
    }

    // ========== Getters e Setters ==========

    public int getFact() {
        return this.fact;
    }
    
    public void setFact(int fact) {
        this.fact = fact;
    }

    public int getN() {
        return this.n;
    }
    
    public void setN(int n) {
        this.n = n;
    }

    public int getI() {
        return this.i;
    }
    
    public void setI(int i) {
        this.i = i;
    }

    public int getIx() {
        return this.ix;
    }
    
    public void setIx(int ix) {
        this.ix = ix;
    }

    public int getFactx() {
        return this.factx;
    }
    
    public void setFactx(int factx) {
        this.factx = factx;
    }

}