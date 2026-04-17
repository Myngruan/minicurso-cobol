package com.converted.cobol.exemplos.exercicios;

import java.util.Scanner;

/**
 * Classe convertida do programa COBOL: YOUR-PROGRAM-NAME
 * 
 * Arquivo original: exercicio-6.cbl
 * 
 * ⚠️ Conversão via regras - revisar manualmente
 *
 * @generated Conversão automática COBOL → Java 21
 * @since 2026-04-17
 */
public class Exercicio6 {

    // ========== Campos ==========

    /** Origem COBOL: ANOS
    PIC: 9(3) */
    private int anos;
    /** Origem COBOL: MES
    PIC: 9(3) */
    private int mes;
    /** Origem COBOL: DIA
    PIC: 9(3) */
    private int dia;
    /** Origem COBOL: TOTAL
    PIC: 9(4) */
    private int total;

    // ========== Construtor ==========

    public Exercicio6() {
        // Inicialização padrão
    }

    // ========== Métodos ==========

    /**
     * Origem COBOL: MAIN-PROCEDURE
     */
    public void mainProcedure() {
        System.out.println("DIGITE SUA IDADE:");
                Scanner scanner = new Scanner(System.in);
        anos = scanner.nextInt();
                System.out.println("DIGITE OS MESES:");
                Scanner scanner = new Scanner(System.in);
        mes = scanner.nextInt();
                System.out.println("DIGITE OS DIAS:");
                Scanner scanner = new Scanner(System.in);
        dia = scanner.nextInt();
                total = (anos*365)+(mes*30)+dia;
                System.out.println("SUA IDADE EM DIAS É: \"TOTAL");
                return; // STOP RUN
                // TODO: [CONVERSÃO MANUAL NECESSÁRIA] Comando COBOL não suportado
                // Original: END PROGRAM YOUR-PROGRAM-NAME
                // Tipo: CobolCommandType.UNKNOWN
    }

    /**
     * Ponto de entrada do programa
     */
    public static void main(String[] args) {
        new Exercicio6().mainProcedure();
    }

    // ========== Getters e Setters ==========

    public int getAnos() {
        return this.anos;
    }
    
    public void setAnos(int anos) {
        this.anos = anos;
    }

    public int getMes() {
        return this.mes;
    }
    
    public void setMes(int mes) {
        this.mes = mes;
    }

    public int getDia() {
        return this.dia;
    }
    
    public void setDia(int dia) {
        this.dia = dia;
    }

    public int getTotal() {
        return this.total;
    }
    
    public void setTotal(int total) {
        this.total = total;
    }

}