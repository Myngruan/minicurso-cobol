package com.converted.cobol.exemplos;

/**
 * Classe convertida do programa COBOL: NIVEL
 * 
 * Arquivo original: nivel.COB
 * 
 * ⚠️ Conversão via regras - revisar manualmente
 *
 * @generated Conversão automática COBOL → Java 21
 * @since 2026-04-17
 */
public class Nivel {

    // ========== Campos ==========

    /** Origem COBOL: WS-DATA */
    private Object wsData;
    /** Origem COBOL: DIA
    PIC: 9(2) */
    private int dia;
    /** Origem COBOL: MES
    PIC: 9(2) */
    private int mes;
    /** Origem COBOL: ANO
    PIC: 9(4) */
    private int ano;
    /** Origem COBOL: DIA-MES */
    private Object diaMes;
    /** Origem COBOL: COR
    PIC: A(4) */
    private String cor;
    /** Origem COBOL: PI */
    private Object pi;

    // ========== Construtor ==========

    public Nivel() {
        // Inicialização padrão
        this.dia = 27;
        this.mes = 10;
        this.ano = 2018;
        this.cor = "AZUL";
        this.pi = 3;
    }

    // ========== Métodos ==========

    /**
     * Origem COBOL: MAIN-PROCEDURE
     */
    public void mainProcedure() {
        System.out.println(wsData);
                System.out.println(dia);
                System.out.println(diaMes);
                return; // STOP RUN
                // TODO: [CONVERSÃO MANUAL NECESSÁRIA] Comando COBOL não suportado
                // Original: END PROGRAM NIVEL
                // Tipo: CobolCommandType.UNKNOWN
    }

    /**
     * Ponto de entrada do programa
     */
    public static void main(String[] args) {
        new Nivel().mainProcedure();
    }

    // ========== Getters e Setters ==========

    public Object getWsData() {
        return this.wsData;
    }
    
    public void setWsData(Object wsData) {
        this.wsData = wsData;
    }

    public int getDia() {
        return this.dia;
    }
    
    public void setDia(int dia) {
        this.dia = dia;
    }

    public int getMes() {
        return this.mes;
    }
    
    public void setMes(int mes) {
        this.mes = mes;
    }

    public int getAno() {
        return this.ano;
    }
    
    public void setAno(int ano) {
        this.ano = ano;
    }

    public Object getDiaMes() {
        return this.diaMes;
    }
    
    public void setDiaMes(Object diaMes) {
        this.diaMes = diaMes;
    }

    public String getCor() {
        return this.cor;
    }
    
    public void setCor(String cor) {
        this.cor = cor;
    }

    public Object getPi() {
        return this.pi;
    }
    
    public void setPi(Object pi) {
        this.pi = pi;
    }

}