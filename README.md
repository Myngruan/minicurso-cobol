# Minicurso Cobol

Projeto Java 21 convertido automaticamente de código COBOL legado.

## Descrição

Este projeto contém código Java 21 convertido automaticamente de programas COBOL legados.

## Funcionalidades

- Funcionalidades do programa COBOL original convertidas

## Origem COBOL

| Item | Valor |
|------|-------|
| **Arquivos COBOL convertidos** | fatorial.cbl, exercicio-10.cbl, exercicio-13.cbl, exercicio-12.cbl, exercicio-6.cbl, exercicio-5.cbl, exercicio-8.cbl, exercicio-7.cbl, exercicio-9.cbl, repeticao-2.COB, repeticao-3.COB, variaveis.COB, repeticao-1.COB, condicional-1.COB, exercicio-1.cbl, calcular-area.cbl, exercicio-11.cbl, exercicio-3.cbl, exercicio-15.cbl, condicional-2.COB, exercicio-16.cbl, exercicio-14.cbl, nivel.COB, exercicio-17.cbl, exercicio-2.cbl, exercicio-4.cbl, fibonacci.cbl, calculadora.cob, exercicio-18.cbl |
| **Data da conversão** | 2026-04-17 10:09:11 |
| **Ferramenta** | Agente de Conversão COBOL → Java 21 |
| **Método de conversão** | Regras básicas (requer revisão) |

## Como Executar

### Pré-requisitos

- Java 21 ou superior
- Maven 3.8 ou superior

### Compilação

```bash
mvn clean compile
```

### Execução

```bash
# Via Maven
mvn exec:java -Dexec.mainClass="com.converted.cobol.Fatorial"

# Ou via Java diretamente
java -cp target/classes com.converted.cobol.Fatorial
```



## Estrutura do Projeto

```
minicurso-cobol/
├── pom.xml                    # Configuração Maven
├── README.md                  # Este arquivo
├── conversion-report.json     # Relatório de conversão
└── src/
    └── main/
        └── java/
            └── com/converted/cobol/
                └── *.java     # Classes Java geradas
```



## Notas de Conversão

- Conversão automática via Agente de Conversão COBOL → Java 21
- Código gerado via regras básicas de conversão
- **Recomenda-se revisão manual do código**
- Features Java 21 aplicadas (records, pattern matching, etc.)
- BigDecimal usado para valores monetários (precisão garantida)
- Nomenclatura convertida de COBOL-STYLE para camelCase

## TODOs e Revisão Manual

Nenhum TODO encontrado. O código foi convertido completamente pela LLM.

---

*Gerado automaticamente pelo Agente de Conversão COBOL → Java 21*
