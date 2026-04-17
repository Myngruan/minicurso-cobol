package com.converted.cobol.exemplos;

import java.util.Scanner;

/**
 * Classe convertida do programa COBOL: CALCULAR-AREA
 * 
 * Arquivo original: calcular-area.cbl
 * 
 * ⚠️ Conversão via regras - revisar manualmente
 *
 * @generated Conversão automática COBOL → Java 21
 * @since 2026-04-17
 */
public class CalcularArea {

    // ========== Campos ==========

    /** Origem COBOL: LARGURA
    PIC: 9(3) */
    private int largura;
    /** Origem COBOL: ALTURA
    PIC: 9(3) */
    private int altura;
    /** Origem COBOL: RESULTADO
    PIC: 9(6) */
    private int resultado;

    // ========== Construtor ==========

    public CalcularArea() {
        // Inicialização padrão
        this.largura = 0;
        this.altura = 0;
        this.resultado = 0;
    }

    // ========== Métodos ==========

    /**
     * Origem COBOL: INICIO
     */
    public void inicio() {
        System.out.println("LARGURA: ");
                Scanner scanner = new Scanner(System.in);
        largura = scanner.nextInt();
                System.out.println("ALTURA : ");
                Scanner scanner = new Scanner(System.in);
        altura = scanner.nextInt();
                resultado = largura * altura;
                System.out.println("AREA : \" RESULTADO");
                return; // STOP RUN
                // TODO: [CONVERSÃO MANUAL NECESSÁRIA] Comando COBOL não suportado
                // Original: END PROGRAM CALCULAR-AREA
                // Tipo: CobolCommandType.UNKNOWN
    }

    /**
     * Ponto de entrada do programa
     */
    public static void main(String[] args) {
        new CalcularArea().inicio();
    }

    // ========== Getters e Setters ==========

    public int getLargura() {
        return this.largura;
    }
    
    public void setLargura(int largura) {
        this.largura = largura;
    }

    public int getAltura() {
        return this.altura;
    }
    
    public void setAltura(int altura) {
        this.altura = altura;
    }

    public int getResultado() {
        return this.resultado;
    }
    
    public void setResultado(int resultado) {
        this.resultado = resultado;
    }

}