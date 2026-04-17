package com.converted.cobol.exemplos;

/**
 * Classe convertida do programa COBOL: REPETICAO003
 * 
 * Arquivo original: repeticao-3.COB
 * 
 * ⚠️ Conversão via regras - revisar manualmente
 *
 * @generated Conversão automática COBOL → Java 21
 * @since 2026-04-17
 */
public class Repeticao003 {

    // ========== Campos ==========

    /** Origem COBOL: I
    PIC: 9 */
    private int i;

    // ========== Construtor ==========

    public Repeticao003() {
        // Inicialização padrão
        this.i = 0;
    }

    // ========== Métodos ==========

    /**
     * Origem COBOL: A
     */
    public void a() {
        for (i = 1; !(i==5); i += 1) { b(); }
                return; // STOP RUN
    }

    /**
     * Origem COBOL: B
     */
    public void b() {
        System.out.println(i);
                // TODO: [CONVERSÃO MANUAL NECESSÁRIA] Comando COBOL não suportado
                // Original: END PROGRAM REPETICAO003
                // Tipo: CobolCommandType.UNKNOWN
    }

    /**
     * Ponto de entrada do programa
     */
    public static void main(String[] args) {
        new Repeticao003().a();
    }

    // ========== Getters e Setters ==========

    public int getI() {
        return this.i;
    }
    
    public void setI(int i) {
        this.i = i;
    }

}