package com.converted.cobol.exemplos.exercicios;

import java.math.BigDecimal;
import java.util.Scanner;

/**
 * Classe convertida do programa COBOL: YOUR-PROGRAM-NAME
 * 
 * Arquivo original: exercicio-18.cbl
 * 
 * ⚠️ Conversão via regras - revisar manualmente
 *
 * @generated Conversão automática COBOL → Java 21
 * @since 2026-04-17
 */
public class Exercicio18 {

    // ========== Campos ==========

    /** Origem COBOL: SEXO
    PIC: A(1) */
    private String sexo;
    /** Origem COBOL: PESO
    PIC: 9(3) */
    private int peso;
    /** Origem COBOL: ALTURA
    PIC: 9(1)V99 */
    private BigDecimal altura;
    /** Origem COBOL: RESULTADO
    PIC: 9(3)V99 */
    private BigDecimal resultado;

    // ========== Construtor ==========

    public Exercicio18() {
        // Inicialização padrão
    }

    // ========== Métodos ==========

    /**
     * Origem COBOL: MAIN-PROCEDURE
     */
    public void mainProcedure() {
        System.out.println("DIGITE O SEXO:");
                Scanner scanner = new Scanner(System.in);
        sexo = scanner.nextLine();
                System.out.println("DIGITE O PESO:");
                Scanner scanner = new Scanner(System.in);
        peso = scanner.nextInt();
                System.out.println("DIGITE A ALTURA:");
                Scanner scanner = new Scanner(System.in);
        altura = scanner.nextBigDecimal();
                if (sexo == 'M' || sexo == 'm') {
                System.out.println("SEXO MASACULINO");
                resultado = (peso/(Math.pow(altura, 2)));
                System.out.println(resultado);
                if (resultado > 22) {
                System.out.println("VOCÊ ESTÁ ACIMA DO PESO IDEAL");
                } else {
                if (resultado == 22) {
                System.out.println("VOCẼ ESTÁ NO PESO IDEAL");
                } else {
                System.out.println("VOCÊ ESTÁ ABAIXO DO PESO IDEAL");
                }
                } else {
                if (sexo == 'F' || sexo == 'f') {
                System.out.println("SEXO FEMININO");
                resultado = (peso/(Math.pow(altura, 2)));
                if (resultado > 20) {
                System.out.println("VOCÊ ESTÁ ACIMA DO PESO IDEAL");
                } else {
                if (resultado == 20) {
                System.out.println("VOCÊ ESTÁ NO PESO IDEAL");
                } else {
                System.out.println("VOCÊ ESTÁ ABAIXO DO PESO IDEAL");
                }
                } else {
                System.out.println("DIGITE 'F' OU 'M' PARA O SEXO! - OU - INFOR\" -\"MAÇÕES EQUIVOCADAS");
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
        new Exercicio18().mainProcedure();
    }

    // ========== Getters e Setters ==========

    public String getSexo() {
        return this.sexo;
    }
    
    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public int getPeso() {
        return this.peso;
    }
    
    public void setPeso(int peso) {
        this.peso = peso;
    }

    public BigDecimal getAltura() {
        return this.altura;
    }
    
    public void setAltura(BigDecimal altura) {
        this.altura = altura;
    }

    public BigDecimal getResultado() {
        return this.resultado;
    }
    
    public void setResultado(BigDecimal resultado) {
        this.resultado = resultado;
    }

}