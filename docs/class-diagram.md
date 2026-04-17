classDiagram
%% Diagrama gerado automaticamente pelo agente de conversão COBOL → Java
    class Calculadora {
        <<Service>>
        +int num1
        +int num2
        +int opcao
        +int result
        +void mainProcedure()
        +void endEvaluate()
        +void soma()
        +void sub()
        +void mult()
        +void div()
    }
    class CalcularArea {
        <<Service>>
        +int largura
        +int altura
        +int resultado
        +void inicio()
        +void main(String args)
    }
    class Condicional0001 {
        <<Service>>
        +int valor
        +void mainProcedure()
        +void endIf()
        +void main(String args)
    }
    class Condicional0002 {
        <<Service>>
        +int nota
        +void menu()
        +void main(String args)
    }
    class Exercicio1 {
        <<Service>>
        +int areaQuadrado
        +int resultado
        +void mainProcedure()
        +void main(String args)
    }
    class Exercicio10 {
        <<Service>>
        +int distancia
        +int qtdLitro
        +int custo
        +void mainProcedure()
        +void main(String args)
    }
    class Exercicio11 {
        <<Service>>
        +int n1
        +int result
        +int resto
        +void mainProcedure()
        +void main(String args)
    }
    class Exercicio12 {
        <<Service>>
        +int n1
        +void mainProcedure()
        +void main(String args)
    }
    class Exercicio13 {
        <<Service>>
        +int wrkHomens
        +int wrkMulheres
        +int total
        +void mainProcedure()
        +void main(String args)
    }
    class Exercicio14 {
        <<Service>>
        +int lado1
        +int lado2
        +void mainProcedure()
        +void main(String args)
    }
    class Exercicio15 {
        <<Service>>
        +int horas
        +int minutos
        +int resultado
        +void mainProcedure()
        +void main(String args)
    }
    class Exercicio16 {
        <<Service>>
        +int vm
        +int vc
        +void mainProcedure()
        +void main(String args)
    }
    class Exercicio17 {
        <<Service>>
        +int n1
        +int n2
        +int soma
        +void mainProcedure()
        +void main(String args)
    }
    class Exercicio18 {
        <<Service>>
        +BigDecimal altura
        +BigDecimal resultado
        +String sexo
        +int peso
        +void mainProcedure()
        +void main(String args)
    }
    class Exercicio2 {
        <<Service>>
        +int qtdCavalo
        +int qtdFerraduras
        +void mainProcedure()
        +void main(String args)
    }
    class Exercicio3 {
        <<Service>>
        +BigDecimal media
        +int n1
        +int n2
        +void mainProcedure()
        +void main(String args)
    }
    class Exercicio4 {
        <<Service>>
        +BigDecimal mediaPond
        +int n1
        +int n2
        +int n3
        +void mainProcedure()
        +void main(String args)
    }
    class Exercicio5 {
        <<Entity>>
        +BigDecimal precoUnidade
        +BigDecimal qtdVendida
        +BigDecimal precoVenda
        +BigDecimal lucro
        +BigDecimal resultado
        +void mainProcedure()
        +void main(String args)
    }
    class Exercicio6 {
        <<Service>>
        +int anos
        +int mes
        +int dia
        +int total
        +void mainProcedure()
        +void main(String args)
    }
    class Exercicio7 {
        <<Service>>
        +BigDecimal salario
        +BigDecimal qwatts
        +BigDecimal valor
        +void mainProcedure()
        +void main(String args)
    }
    class Exercicio8 {
        <<Entity>>
        +BigDecimal precoConsumidor
        +BigDecimal custoFabrica
        +BigDecimal imposto
        +void mainProcedure()
        +void main(String args)
    }
    class Exercicio9 {
        <<Service>>
        +int qtdCriancas
        +int qtdLitros
        +int valorTotal
        +void mainProcedure()
        +void main(String args)
    }
    class Fatorial {
        <<Service>>
        +int fact
        +int n
        +int i
        +int ix
        +int factx
        +void endPerform()
        +void main(String args)
    }
    class Fibonacci {
        <<Service>>
        +int firstNumber
        +int secondNumber
        +int tempNumber
        +int displayNumber
        +int i
        +void endPerform()
        +void main(String args)
    }
    class Nivel {
        <<Service>>
        +Object wsData
        +Object diaMes
        +Object pi
        +int dia
        +int mes
        +int ano
        +String cor
        +void mainProcedure()
        +void main(String args)
    }
    class Repeticao002 {
        <<Service>>
        +int i
        +void main()
        +void a()
    }
    class Repeticao003 {
        <<Service>>
        +int i
        +void a()
        +void b()
        +void main(String args)
    }
    class Repeticao1 {
        <<Service>>
        +void mainProcedure()
        +void b()
        +void main(String args)
    }
    class Variaveis {
        <<Service>>
        +BigDecimal num2
        +int num
        +String evento
        +String nome
        +int num1
    }
