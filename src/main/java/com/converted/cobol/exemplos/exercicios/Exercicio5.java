package com.converted.cobol.exemplos.exercicios;

import java.math.BigDecimal;
import java.util.Scanner;

/**
 * Classe convertida do programa COBOL: YOUR-PROGRAM-NAME
 * 
 * Arquivo original: exercicio-5.cbl
 * 
 * ⚠️ Conversão via regras - revisar manualmente
 *
 * @generated Conversão automática COBOL → Java 21
 * @since 2026-04-17
 */
public class Exercicio5 {

    // ========== Campos ==========

    /** Origem COBOL: PRECO_UNIDADE
    PIC: 9(4)v99 */
    private BigDecimal precoUnidade;
    /** Origem COBOL: PRECO_VENDA
    PIC: 9(4)v99 */
    private BigDecimal precoVenda;
    /** Origem COBOL: QTD_VENDIDA
    PIC: 9(4)v99 */
    private BigDecimal qtdVendida;
    /** Origem COBOL: LUCRO
    PIC: 9(4)v99 */
    private BigDecimal lucro;
    /** Origem COBOL: RESULTADO
    PIC: 9(4)v99 */
    private BigDecimal resultado;

    // ========== Construtor ==========

    public Exercicio5() {
        // Inicialização padrão
    }

    // ========== Métodos ==========

    /**
     * Origem COBOL: MAIN-PROCEDURE
     */
    public void mainProcedure() {
        System.out.println("DIGITE O PRECO DA UNIDADE DO PAO DE MEL:");
                Scanner scanner = new Scanner(System.in);
        precoUnidade = scanner.nextBigDecimal();
                System.out.println("DIGITE O PRECO DE VENDA DO PAO DE MEL:");
                Scanner scanner = new Scanner(System.in);
        precoVenda = scanner.nextBigDecimal();
                System.out.println("DIGITE A QUANTIDADE VENDIDA");
                Scanner scanner = new Scanner(System.in);
        qtdVendida = scanner.nextBigDecimal();
                lucro = (precoVenda - precoUnidade) * qtdVendida;
                resultado = lucro - 500;
                System.out.println("LUCRO DE VENDA: \" RESULTADO");
                return; // STOP RUN
                // TODO: [CONVERSÃO MANUAL NECESSÁRIA] Comando COBOL não suportado
                // Original: END PROGRAM YOUR-PROGRAM-NAME
                // Tipo: CobolCommandType.UNKNOWN
    }

    /**
     * Ponto de entrada do programa
     */
    public static void main(String[] args) {
        new Exercicio5().mainProcedure();
    }

    // ========== Getters e Setters ==========

    public BigDecimal getPrecoUnidade() {
        return this.precoUnidade;
    }
    
    public void setPrecoUnidade(BigDecimal precoUnidade) {
        this.precoUnidade = precoUnidade;
    }

    public BigDecimal getPrecoVenda() {
        return this.precoVenda;
    }
    
    public void setPrecoVenda(BigDecimal precoVenda) {
        this.precoVenda = precoVenda;
    }

    public BigDecimal getQtdVendida() {
        return this.qtdVendida;
    }
    
    public void setQtdVendida(BigDecimal qtdVendida) {
        this.qtdVendida = qtdVendida;
    }

    public BigDecimal getLucro() {
        return this.lucro;
    }
    
    public void setLucro(BigDecimal lucro) {
        this.lucro = lucro;
    }

    public BigDecimal getResultado() {
        return this.resultado;
    }
    
    public void setResultado(BigDecimal resultado) {
        this.resultado = resultado;
    }

}