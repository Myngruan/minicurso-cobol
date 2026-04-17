package com.converted.cobol.exemplos.exercicios;

import java.util.Scanner;

/**
 * Classe convertida do programa COBOL: YOUR-PROGRAM-NAME
 * 
 * Arquivo original: exercicio-2.cbl
 * 
 * ⚠️ Conversão via regras - revisar manualmente
 *
 * @generated Conversão automática COBOL → Java 21
 * @since 2026-04-17
 */
public class Exercicio2 {

    // ========== Campos ==========

    /** Origem COBOL: QTD_CAVALO
    PIC: 9(4) */
    private int qtdCavalo;
    /** Origem COBOL: QTD_FERRADURAS
    PIC: 9(4) */
    private int qtdFerraduras;

    // ========== Construtor ==========

    public Exercicio2() {
        // Inicialização padrão
    }

    // ========== Métodos ==========

    /**
     * Origem COBOL: MAIN-PROCEDURE
     */
    public void mainProcedure() {
        System.out.println("DIGITE A QUANTIDADE DE CAVALOS");
                Scanner scanner = new Scanner(System.in);
        qtdCavalo = scanner.nextInt();
                qtdFerraduras = qtdCavalo*4;
                System.out.println("QUANTIDADE DE FERRADURAS NECESSARIAS: \" - QTD_FERRADURAS");
                return; // STOP RUN
                // TODO: [CONVERSÃO MANUAL NECESSÁRIA] Comando COBOL não suportado
                // Original: END PROGRAM YOUR-PROGRAM-NAME
                // Tipo: CobolCommandType.UNKNOWN
    }

    /**
     * Ponto de entrada do programa
     */
    public static void main(String[] args) {
        new Exercicio2().mainProcedure();
    }

    // ========== Getters e Setters ==========

    public int getQtdCavalo() {
        return this.qtdCavalo;
    }
    
    public void setQtdCavalo(int qtdCavalo) {
        this.qtdCavalo = qtdCavalo;
    }

    public int getQtdFerraduras() {
        return this.qtdFerraduras;
    }
    
    public void setQtdFerraduras(int qtdFerraduras) {
        this.qtdFerraduras = qtdFerraduras;
    }

}