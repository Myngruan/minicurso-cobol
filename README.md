# Minicurso Cobol

Projeto Java 21 convertido automaticamente de código COBOL legado.

## Descrição

Este projeto contém código Java 21 convertido automaticamente de programas COBOL legados.

## Funcionalidades

- Funcionalidades do programa COBOL original convertidas

## Origem COBOL

| Item | Valor |
|------|-------|
| **Arquivos COBOL convertidos** | exercicio-17.cbl, fatorial.cbl, condicional-2.COB, calculadora.cob, variaveis.COB, exercicio-3.cbl, repeticao-3.COB, condicional-1.COB, exercicio-12.cbl, fibonacci.cbl, nivel.COB, exercicio-4.cbl, repeticao-2.COB, exercicio-1.cbl, exercicio-18.cbl, exercicio-13.cbl, exercicio-16.cbl, exercicio-15.cbl, exercicio-14.cbl, exercicio-11.cbl, repeticao-1.COB, calcular-area.cbl, exercicio-10.cbl, exercicio-5.cbl, exercicio-6.cbl, exercicio-2.cbl, exercicio-8.cbl, exercicio-7.cbl, exercicio-9.cbl |
| **Data da conversão** | 2026-04-17 10:35:08 |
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
mvn exec:java -Dexec.mainClass="com.converted.cobol.Exercicio17"

# Ou via Java diretamente
java -cp target/classes com.converted.cobol.Exercicio17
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
