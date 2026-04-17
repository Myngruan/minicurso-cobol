package com.converted.cobol.exemplos.exercicios;

import java.math.BigDecimal;
import java.util.Scanner;

/**
 * Classe convertida do programa COBOL: YOUR-PROGRAM-NAME
 * 
 * Arquivo original: exercicio-8.cbl
 * 
 * ⚠️ Conversão via regras - revisar manualmente
 *
 * @generated Conversão automática COBOL → Java 21
 * @since 2026-04-17
 */
public class Exercicio8 {

    // ========== Campos ==========

    /** Origem COBOL: CUSTO-FABRICA
    PIC: 9(5)V99 */
    private BigDecimal custoFabrica;
    /** Origem COBOL: PRECO-CONSUMIDOR
    PIC: 9(5)V99 */
    private BigDecimal precoConsumidor;
    /** Origem COBOL: IMPOSTO
    PIC: 9(5)V99 */
    private BigDecimal imposto;

    // ========== Construtor ==========

    public Exercicio8() {
        // Inicialização padrão
    }

    // ========== Métodos ==========

    /**
     * Origem COBOL: MAIN-PROCEDURE
     */
    public void mainProcedure() {
        System.out.println("DIGITE O CUSTO DE FABRICA");
                Scanner scanner = new Scanner(System.in);
        custoFabrica = scanner.nextBigDecimal();
                imposto = (custoFabrica*0;
                precoConsumidor = custoFabrica+imposto;
                System.out.println("PRECO FINAL: \"PRECO-CONSUMIDOR");
                return; // STOP RUN
                // TODO: [CONVERSÃO MANUAL NECESSÁRIA] Comando COBOL não suportado
                // Original: END PROGRAM YOUR-PROGRAM-NAME
                // Tipo: CobolCommandType.UNKNOWN
    }

    /**
     * Ponto de entrada do programa
     */
    public static void main(String[] args) {
        new Exercicio8().mainProcedure();
    }

    // ========== Getters e Setters ==========

    public BigDecimal getCustoFabrica() {
        return this.custoFabrica;
    }
    
    public void setCustoFabrica(BigDecimal custoFabrica) {
        this.custoFabrica = custoFabrica;
    }

    public BigDecimal getPrecoConsumidor() {
        return this.precoConsumidor;
    }
    
    public void setPrecoConsumidor(BigDecimal precoConsumidor) {
        this.precoConsumidor = precoConsumidor;
    }

    public BigDecimal getImposto() {
        return this.imposto;
    }
    
    public void setImposto(BigDecimal imposto) {
        this.imposto = imposto;
    }

}