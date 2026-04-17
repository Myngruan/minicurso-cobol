package com.converted.cobol.exemplos;

import java.math.BigDecimal;

/**
 * Classe convertida do programa COBOL: VARIAVEIS
 * 
 * Arquivo original: variaveis.COB
 * 
 * ⚠️ Conversão via regras - revisar manualmente
 *
 * @generated Conversão automática COBOL → Java 21
 * @since 2026-04-17
 */
public class Variaveis {

    // ========== Campos ==========

    /** Origem COBOL: NUM
    PIC: 9(5) */
    private int num;
    /** Origem COBOL: EVENTO
    PIC: A(9) */
    private String evento;
    /** Origem COBOL: NOME
    PIC: X(10) */
    private String nome;
    /** Origem COBOL: NUM1
    PIC: S9(3) */
    private int num1;
    /** Origem COBOL: NUM2
    PIC: S9(3)V9(2) */
    private BigDecimal num2;

    // ========== Construtor ==========

    public Variaveis() {
        // Inicialização padrão
        this.num = 12345;
        this.evento = "FLASHCLIP";
        this.nome = "51&$A";
        this.num1 = -123;
        this.num2 = new BigDecimal("-123");
    }

    // ========== Getters e Setters ==========

    public int getNum() {
        return this.num;
    }
    
    public void setNum(int num) {
        this.num = num;
    }

    public String getEvento() {
        return this.evento;
    }
    
    public void setEvento(String evento) {
        this.evento = evento;
    }

    public String getNome() {
        return this.nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getNum1() {
        return this.num1;
    }
    
    public void setNum1(int num1) {
        this.num1 = num1;
    }

    public BigDecimal getNum2() {
        return this.num2;
    }
    
    public void setNum2(BigDecimal num2) {
        this.num2 = num2;
    }


    // ========== Main ==========

    public static void main(String[] args) {
        new Variaveis();
    }
}