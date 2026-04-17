package com.converted.cobol.exemplos.exercicios;

import java.math.BigDecimal;
import java.util.Scanner;

/**
 * Classe convertida do programa COBOL: YOUR-PROGRAM-NAME
 * 
 * Arquivo original: exercicio-4.cbl
 * 
 * ⚠️ Conversão via regras - revisar manualmente
 *
 * @generated Conversão automática COBOL → Java 21
 * @since 2026-04-17
 */
public class Exercicio4 {

    // ========== Campos ==========

    /** Origem COBOL: N1
    PIC: 9(2) */
    private int n1;
    /** Origem COBOL: N2
    PIC: 9(2) */
    private int n2;
    /** Origem COBOL: N3
    PIC: 9(2) */
    private int n3;
    /** Origem COBOL: MEDIA_POND
    PIC: 9(2)V99 */
    private BigDecimal mediaPond;

    // ========== Construtor ==========

    public Exercicio4() {
        // Inicialização padrão
    }

    // ========== Métodos ==========

    /**
     * Origem COBOL: MAIN-PROCEDURE
     */
    public void mainProcedure() {
        System.out.println("DIGITE A PRIMERIA NOTA DO ALUNO");
                Scanner scanner = new Scanner(System.in);
        n1 = scanner.nextInt();
                System.out.println("DIGITE A SEGUNDA NOTA DO ALUNO");
                Scanner scanner = new Scanner(System.in);
        n2 = scanner.nextInt();
                System.out.println("DIGITE A TERCEIRA NOTA DO ALUNO");
                Scanner scanner = new Scanner(System.in);
        n3 = scanner.nextInt();
                mediaPond = ((n1)+(n2*2)+(n3*3))/6;
                System.out.println("RESULTADO: \"MEDIA_POND");
                return; // STOP RUN
                // TODO: [CONVERSÃO MANUAL NECESSÁRIA] Comando COBOL não suportado
                // Original: END PROGRAM YOUR-PROGRAM-NAME
                // Tipo: CobolCommandType.UNKNOWN
    }

    /**
     * Ponto de entrada do programa
     */
    public static void main(String[] args) {
        new Exercicio4().mainProcedure();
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

    public int getN3() {
        return this.n3;
    }
    
    public void setN3(int n3) {
        this.n3 = n3;
    }

    public BigDecimal getMediaPond() {
        return this.mediaPond;
    }
    
    public void setMediaPond(BigDecimal mediaPond) {
        this.mediaPond = mediaPond;
    }

}