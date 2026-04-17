package com.converted.cobol.exemplos.exercicios;

import java.util.Scanner;

/**
 * Classe convertida do programa COBOL: YOUR-PROGRAM-NAME
 * 
 * Arquivo original: exercicio-10.cbl
 * 
 * ⚠️ Conversão via regras - revisar manualmente
 *
 * @generated Conversão automática COBOL → Java 21
 * @since 2026-04-17
 */
public class Exercicio10 {

    // ========== Campos ==========

    /** Origem COBOL: DISTANCIA
    PIC: 9(4) */
    private int distancia;
    /** Origem COBOL: QTD-LITRO
    PIC: 9(4) */
    private int qtdLitro;
    /** Origem COBOL: CUSTO
    PIC: 9(4) */
    private int custo;

    // ========== Construtor ==========

    public Exercicio10() {
        // Inicialização padrão
    }

    // ========== Métodos ==========

    /**
     * Origem COBOL: MAIN-PROCEDURE
     */
    public void mainProcedure() {
        System.out.println("DIGITE A DISTANCIA ENTRE AS CIDADES:");
                Scanner scanner = new Scanner(System.in);
        distancia = scanner.nextInt();
                qtdLitro = distancia/10;
                custo = qtdLitro * 3;
                System.out.println("DISTANCIA PLANEJADA:\" DISTANCIA");
                System.out.println("QUANTIDADE DE GASOLINA NECESSARIA: \"QTD-LITRO");
                System.out.println("CUSTO TOTAL: \"CUSTO");
                return; // STOP RUN
                // TODO: [CONVERSÃO MANUAL NECESSÁRIA] Comando COBOL não suportado
                // Original: END PROGRAM YOUR-PROGRAM-NAME
                // Tipo: CobolCommandType.UNKNOWN
    }

    /**
     * Ponto de entrada do programa
     */
    public static void main(String[] args) {
        new Exercicio10().mainProcedure();
    }

    // ========== Getters e Setters ==========

    public int getDistancia() {
        return this.distancia;
    }
    
    public void setDistancia(int distancia) {
        this.distancia = distancia;
    }

    public int getQtdLitro() {
        return this.qtdLitro;
    }
    
    public void setQtdLitro(int qtdLitro) {
        this.qtdLitro = qtdLitro;
    }

    public int getCusto() {
        return this.custo;
    }
    
    public void setCusto(int custo) {
        this.custo = custo;
    }

}