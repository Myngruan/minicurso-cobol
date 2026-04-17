package com.converted.cobol.exemplos.exercicios;

import java.util.Scanner;

/**
 * Classe convertida do programa COBOL: YOUR-PROGRAM-NAME
 * 
 * Arquivo original: exercicio-9.cbl
 * 
 * ⚠️ Conversão via regras - revisar manualmente
 *
 * @generated Conversão automática COBOL → Java 21
 * @since 2026-04-17
 */
public class Exercicio9 {

    // ========== Campos ==========

    /** Origem COBOL: QTD-CRIANCAS
    PIC: 9(3) */
    private int qtdCriancas;
    /** Origem COBOL: QTD-LITROS
    PIC: 9(3) */
    private int qtdLitros;
    /** Origem COBOL: VALOR-TOTAL
    PIC: 9(3) */
    private int valorTotal;

    // ========== Construtor ==========

    public Exercicio9() {
        // Inicialização padrão
    }

    // ========== Métodos ==========

    /**
     * Origem COBOL: MAIN-PROCEDURE
     */
    public void mainProcedure() {
        System.out.println("DIGITE A QUANTIDADE DE CRIANCAS POR TURMA");
                Scanner scanner = new Scanner(System.in);
        qtdCriancas = scanner.nextInt();
                qtdLitros = (qtdCriancas*3)/5;
                valorTotal = (qtdLitros*3);
                System.out.println("QTD DE LITROS NECESSARIOS: \"QTD-LITROS");
                System.out.println("CUSTO FINAL: \"VALOR-TOTAL");
                return; // STOP RUN
                // TODO: [CONVERSÃO MANUAL NECESSÁRIA] Comando COBOL não suportado
                // Original: END PROGRAM YOUR-PROGRAM-NAME
                // Tipo: CobolCommandType.UNKNOWN
    }

    /**
     * Ponto de entrada do programa
     */
    public static void main(String[] args) {
        new Exercicio9().mainProcedure();
    }

    // ========== Getters e Setters ==========

    public int getQtdCriancas() {
        return this.qtdCriancas;
    }
    
    public void setQtdCriancas(int qtdCriancas) {
        this.qtdCriancas = qtdCriancas;
    }

    public int getQtdLitros() {
        return this.qtdLitros;
    }
    
    public void setQtdLitros(int qtdLitros) {
        this.qtdLitros = qtdLitros;
    }

    public int getValorTotal() {
        return this.valorTotal;
    }
    
    public void setValorTotal(int valorTotal) {
        this.valorTotal = valorTotal;
    }

}