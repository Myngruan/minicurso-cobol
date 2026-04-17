package com.converted.cobol.exemplos;

import java.util.Scanner;

/**
 * Classe convertida do programa COBOL: CONDICIONAL0002
 * 
 * Arquivo original: condicional-2.COB
 * 
 * ⚠️ Conversão via regras - revisar manualmente
 *
 * @generated Conversão automática COBOL → Java 21
 * @since 2026-04-17
 */
public class Condicional0002 {

    // ========== Campos ==========

    /** Origem COBOL: NOTA
    PIC: 9(2) */
    private int nota;

    // ========== Construtor ==========

    public Condicional0002() {
        // Inicialização padrão
    }

    // ========== Métodos ==========

    /**
     * Origem COBOL: MENU
     */
    public void menu() {
        System.out.println("NOTA: ");
                Scanner scanner = new Scanner(System.in);
        nota = scanner.nextInt();
                switch (forneceUmaNotaOAbreviadaParaUmaSRieDeDeclaraEsIf) {
                switch (nota) {
                case < 5:
                System.out.println("REPROVADO");
                case >= 5 AND < 7:
                System.out.println("RECUPERACAO");
                case >= 7 AND <= 10:
                System.out.println("APROVADO");
                default:
                System.out.println("NOTA INVALIDA");
                return; // STOP RUN
                // TODO: [CONVERSÃO MANUAL NECESSÁRIA] Comando COBOL não suportado
                // Original: END PROGRAM CONDICIONAL0002
                // Tipo: CobolCommandType.UNKNOWN
    }

    /**
     * Ponto de entrada do programa
     */
    public static void main(String[] args) {
        new Condicional0002().menu();
    }

    // ========== Getters e Setters ==========

    public int getNota() {
        return this.nota;
    }
    
    public void setNota(int nota) {
        this.nota = nota;
    }

}