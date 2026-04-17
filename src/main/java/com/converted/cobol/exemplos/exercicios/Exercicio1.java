package com.converted.cobol.exemplos.exercicios;

import java.util.Scanner;

/**
 * Classe convertida do programa COBOL: YOUR-PROGRAM-NAME
 * 
 * Arquivo original: exercicio-1.cbl
 * 
 * ⚠️ Conversão via regras - revisar manualmente
 *
 * @generated Conversão automática COBOL → Java 21
 * @since 2026-04-17
 */
public class Exercicio1 {

    // ========== Campos ==========

    /** Origem COBOL: AREA_QUADRADO
    PIC: 9(3) */
    private int areaQuadrado;
    /** Origem COBOL: RESULTADO
    PIC: 9(3) */
    private int resultado;

    // ========== Construtor ==========

    public Exercicio1() {
        // Inicialização padrão
    }

    // ========== Métodos ==========

    /**
     * Origem COBOL: MAIN-PROCEDURE
     */
    public void mainProcedure() {
        System.out.println("DIGITE A AREA DO QUADRADO:");
                Scanner scanner = new Scanner(System.in);
        areaQuadrado = scanner.nextInt();
                resultado = areaQuadrado*areaQuadrado;
                System.out.println("RESULTADO \" RESULTADO");
                return; // STOP RUN
                // TODO: [CONVERSÃO MANUAL NECESSÁRIA] Comando COBOL não suportado
                // Original: END PROGRAM YOUR-PROGRAM-NAME
                // Tipo: CobolCommandType.UNKNOWN
    }

    /**
     * Ponto de entrada do programa
     */
    public static void main(String[] args) {
        new Exercicio1().mainProcedure();
    }

    // ========== Getters e Setters ==========

    public int getAreaQuadrado() {
        return this.areaQuadrado;
    }
    
    public void setAreaQuadrado(int areaQuadrado) {
        this.areaQuadrado = areaQuadrado;
    }

    public int getResultado() {
        return this.resultado;
    }
    
    public void setResultado(int resultado) {
        this.resultado = resultado;
    }

}