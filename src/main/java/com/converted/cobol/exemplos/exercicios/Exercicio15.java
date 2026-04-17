package com.converted.cobol.exemplos.exercicios;

import java.util.Scanner;

/**
 * Classe convertida do programa COBOL: YOUR-PROGRAM-NAME
 * 
 * Arquivo original: exercicio-15.cbl
 * 
 * ⚠️ Conversão via regras - revisar manualmente
 *
 * @generated Conversão automática COBOL → Java 21
 * @since 2026-04-17
 */
public class Exercicio15 {

    // ========== Campos ==========

    /** Origem COBOL: HORAS
    PIC: 9(4) */
    private int horas;
    /** Origem COBOL: MINUTOS
    PIC: 9(4) */
    private int minutos;
    /** Origem COBOL: RESULTADO
    PIC: 9(4) */
    private int resultado;

    // ========== Construtor ==========

    public Exercicio15() {
        // Inicialização padrão
    }

    // ========== Métodos ==========

    /**
     * Origem COBOL: MAIN-PROCEDURE
     */
    public void mainProcedure() {
        System.out.println("DIGITE AS HORAS:");
                Scanner scanner = new Scanner(System.in);
        horas = scanner.nextInt();
                System.out.println("DIGITE OS MINUTOS:");
                Scanner scanner = new Scanner(System.in);
        minutos = scanner.nextInt();
                resultado = (horas*60)+minutos;
                System.out.println("TOTAL DE MINUTOS:\"RESULTADO");
                return; // STOP RUN
                // TODO: [CONVERSÃO MANUAL NECESSÁRIA] Comando COBOL não suportado
                // Original: END PROGRAM YOUR-PROGRAM-NAME
                // Tipo: CobolCommandType.UNKNOWN
    }

    /**
     * Ponto de entrada do programa
     */
    public static void main(String[] args) {
        new Exercicio15().mainProcedure();
    }

    // ========== Getters e Setters ==========

    public int getHoras() {
        return this.horas;
    }
    
    public void setHoras(int horas) {
        this.horas = horas;
    }

    public int getMinutos() {
        return this.minutos;
    }
    
    public void setMinutos(int minutos) {
        this.minutos = minutos;
    }

    public int getResultado() {
        return this.resultado;
    }
    
    public void setResultado(int resultado) {
        this.resultado = resultado;
    }

}