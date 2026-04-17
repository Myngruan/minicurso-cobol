package com.converted.cobol.exemplos;

/**
 * Classe convertida do programa COBOL: REPETICAO002
 * 
 * Arquivo original: repeticao-2.COB
 * 
 * ⚠️ Conversão via regras - revisar manualmente
 *
 * @generated Conversão automática COBOL → Java 21
 * @since 2026-04-17
 */
public class Repeticao002 {

    // ========== Campos ==========

    /** Origem COBOL: I
    PIC: 9(2) */
    private int i;

    // ========== Construtor ==========

    public Repeticao002() {
        // Inicialização padrão
        this.i = 1;
    }

    // ========== Métodos ==========

    /**
     * Origem COBOL: MAIN
     */
    public void main() {
        while (!(i==10)) { a(); }
    }

    /**
     * Origem COBOL: A
     */
    public void a() {
        System.out.println(i);
                i = i + 1;
                // TODO: [CONVERSÃO MANUAL NECESSÁRIA] Comando COBOL não suportado
                // Original: END PROGRAM REPETICAO002
                // Tipo: CobolCommandType.UNKNOWN
    }

    // ========== Getters e Setters ==========

    public int getI() {
        return this.i;
    }
    
    public void setI(int i) {
        this.i = i;
    }

}