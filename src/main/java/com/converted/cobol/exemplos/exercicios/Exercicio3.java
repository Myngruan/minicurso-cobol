package com.converted.cobol.exemplos.exercicios;

import java.math.BigDecimal;
import java.util.Scanner;

/**
 * Classe convertida do programa COBOL: YOUR-PROGRAM-NAME
 * 
 * Arquivo original: exercicio-3.cbl
 * 
 * ⚠️ Conversão via regras - revisar manualmente
 *
 * @generated Conversão automática COBOL → Java 21
 * @since 2026-04-17
 */
public class Exercicio3 {

    // ========== Campos ==========

    /** Origem COBOL: N1
    PIC: 9(2) */
    private int n1;
    /** Origem COBOL: N2
    PIC: 9(2) */
    private int n2;
    /** Origem COBOL: MEDIA
    PIC: 9(2)V99 */
    private BigDecimal media;

    // ========== Construtor ==========

    public Exercicio3() {
        // Inicialização padrão
    }

    // ========== Métodos ==========

    /**
     * Origem COBOL: MAIN-PROCEDURE
     */
    public void mainProcedure() {
        System.out.println("DIGITE A PRIMEIRA MEDIA DO ALUNO(A):");
                Scanner scanner = new Scanner(System.in);
        n1 = scanner.nextInt();
                System.out.println("DIGITE A SEGUNDA NOTA DO ALUNO(A)");
                Scanner scanner = new Scanner(System.in);
        n2 = scanner.nextInt();
                media = (n1+n2)/2;
                System.out.println("MEDIA FINAL DO ALUNO: \"MEDIA");
                return; // STOP RUN
                // TODO: [CONVERSÃO MANUAL NECESSÁRIA] Comando COBOL não suportado
                // Original: END PROGRAM YOUR-PROGRAM-NAME
                // Tipo: CobolCommandType.UNKNOWN
    }

    /**
     * Ponto de entrada do programa
     */
    public static void main(String[] args) {
        new Exercicio3().mainProcedure();
    }

    // ========== Getters e Setters ==========

    public int getN1() {
        return this.n1;
    }
    
    public void setN1(int n1) {
        this.n1 = n1;
    }

    public int getN2() {
        return this.n2;
    }
    
    public void setN2(int n2) {
        this.n2 = n2;
    }

    public BigDecimal getMedia() {
        return this.media;
    }
    
    public void setMedia(BigDecimal media) {
        this.media = media;
    }

}