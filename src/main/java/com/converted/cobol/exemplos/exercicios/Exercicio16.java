package com.converted.cobol.exemplos.exercicios;

import java.util.Scanner;

/**
 * Classe convertida do programa COBOL: YOUR-PROGRAM-NAME
 * 
 * Arquivo original: exercicio-16.cbl
 * 
 * ⚠️ Conversão via regras - revisar manualmente
 *
 * @generated Conversão automática COBOL → Java 21
 * @since 2026-04-17
 */
public class Exercicio16 {

    // ========== Campos ==========

    /** Origem COBOL: VM
    PIC: 9(4) */
    private int vm;
    /** Origem COBOL: VC
    PIC: 9(4) */
    private int vc;

    // ========== Construtor ==========

    public Exercicio16() {
        // Inicialização padrão
    }

    // ========== Métodos ==========

    /**
     * Origem COBOL: MAIN-PROCEDURE
     */
    public void mainProcedure() {
        System.out.println("DIGITE A VELOCIDADE MAXIMA PERMITIDA:");
                Scanner scanner = new Scanner(System.in);
        vm = scanner.nextInt();
                System.out.println("DIGITE A VELOCIDADE DO CARRO:");
                Scanner scanner = new Scanner(System.in);
        vc = scanner.nextInt();
                if (vc <= vm) {
                System.out.println("VELOCIDADE DENTRO DO PERMITIDO");
                } else {
                System.out.println("MOTORISTA ULTRAPASSOU A VELOCIDADE MÁXIMA");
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
        new Exercicio16().mainProcedure();
    }

    // ========== Getters e Setters ==========

    public int getVm() {
        return this.vm;
    }
    
    public void setVm(int vm) {
        this.vm = vm;
    }

    public int getVc() {
        return this.vc;
    }
    
    public void setVc(int vc) {
        this.vc = vc;
    }

}