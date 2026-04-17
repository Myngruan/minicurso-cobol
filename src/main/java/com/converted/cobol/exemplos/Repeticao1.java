package com.converted.cobol.exemplos;

/**
 * Classe convertida do programa COBOL: YOUR-PROGRAM-NAME
 * 
 * Arquivo original: repeticao-1.COB
 * 
 * ⚠️ Conversão via regras - revisar manualmente
 *
 * @generated Conversão automática COBOL → Java 21
 * @since 2026-04-17
 */
public class Repeticao1 {

    // ========== Construtor ==========

    public Repeticao1() {
        // Inicialização padrão
    }

    // ========== Métodos ==========

    /**
     * Origem COBOL: MAIN-PROCEDURE
     */
    public void mainProcedure() {
        for (int i = 0; i < 5; i++) { b(); }
                return; // STOP RUN
    }

    /**
     * Origem COBOL: B
     */
    public void b() {
        System.out.println("FlashCLIP");
                // TODO: [CONVERSÃO MANUAL NECESSÁRIA] Comando COBOL não suportado
                // Original: END PROGRAM YOUR-PROGRAM-NAME
                // Tipo: CobolCommandType.UNKNOWN
    }

    /**
     * Ponto de entrada do programa
     */
    public static void main(String[] args) {
        new Repeticao1().mainProcedure();
    }

}