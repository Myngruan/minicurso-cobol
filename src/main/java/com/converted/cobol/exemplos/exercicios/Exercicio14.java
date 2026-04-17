package com.converted.cobol.exemplos.exercicios;

import java.util.Scanner;

/**
 * Classe convertida do programa COBOL: YOUR-PROGRAM-NAME
 * 
 * Arquivo original: exercicio-14.cbl
 * 
 * ⚠️ Conversão via regras - revisar manualmente
 *
 * @generated Conversão automática COBOL → Java 21
 * @since 2026-04-17
 */
public class Exercicio14 {

    // ========== Campos ==========

    /** Origem COBOL: LADO1
    PIC: 9(4) */
    private int lado1;
    /** Origem COBOL: LADO2
    PIC: 9(4) */
    private int lado2;

    // ========== Construtor ==========

    public Exercicio14() {
        // Inicialização padrão
    }

    // ========== Métodos ==========

    /**
     * Origem COBOL: MAIN-PROCEDURE
     */
    public void mainProcedure() {
        System.out.println("DIGITE O LADO 1:");
                Scanner scanner = new Scanner(System.in);
        lado1 = scanner.nextInt();
                System.out.println("DIGITE O LADO 2:");
                Scanner scanner = new Scanner(System.in);
        lado2 = scanner.nextInt();
                if (lado1 == lado2) {
                System.out.println("ESTE É UM QUADRADO PERFEITO");
                } else {
                System.out.println("ESTE É UM RETANGULO");
                }
                return; // STOP RUN
                // TODO: [CONVERSÃO MANUAL NECESSÁRIA] Comando COBOL não suportado
                // Original: END PROGRAM YOUR-PROGRAM-NAME
                // Tipo: CobolCommandType.UNKNOWN
    }

    /**
     * Ponto de entrada do programa
     */
    public static void main(String[] args) {
        new Exercicio14().mainProcedure();
    }

    // ========== Getters e Setters ==========

    public int getLado1() {
        return this.lado1;
    }
    
    public void setLado1(int lado1) {
        this.lado1 = lado1;
    }

    public int getLado2() {
        return this.lado2;
    }
    
    public void setLado2(int lado2) {
        this.lado2 = lado2;
    }

}