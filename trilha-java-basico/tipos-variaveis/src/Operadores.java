public class Operadores {
    public static void main(String[] args) throws Exception {
        
        // Operadores aritméticos
        int soma = 5 + 3; // Adição
        int subtracao = 5 - 3; // Subtração
        int multiplicacao = 5 * 3; // Multiplicação
        double divisao = 5.0 / 3.0; // Divisão
        int restoDivisao = 5 % 3; // Resto da divisão ou módulo

        System.out.println("Soma: " + soma);
        System.out.println("Subtração: " + subtracao);
        System.out.println("Multiplicação: " + multiplicacao);
        System.out.println("Divisão: " + divisao);
        System.out.println("Resto da divisão: " + restoDivisao);

        // Operadores de incremento e decremento
        int numero = 5;
        numero++; // Incremento
        System.out.println("Número após incremento: " + numero);
        numero--; // Decremento
        System.out.println("Número após decremento: " + numero);

        // Operadores de comparação e negação
        boolean igual = (5 == 3); // Igualdade
        boolean diferente = (14 != 8); // Diferença
        boolean maiorQue = (6 > 5); // Maior que
        boolean menorQue = (10 < 8); // Menor que
        boolean maiorOuIgual = (5 >= 5); // Maior ou igual
        boolean menorOuIgual = (3 <= 7); // Menor ou igual
        boolean negacao = !(2 == 9); // Negação

        System.out.println("Igualdade: " + igual);
        System.out.println("Diferença: " + diferente);
        System.out.println("Maior que: " + maiorQue);
        System.out.println("Menor que: " + menorQue);
        System.out.println("Maior ou igual: " + maiorOuIgual);
        System.out.println("Menor ou igual: " + menorOuIgual);
        System.out.println("Negação: " + negacao);

        // Concatenando strings
        String meuNome = "Marcus";
        String sobrenome = "Assunção";
        String nomeCompleto = meuNome + " " + sobrenome; // Concatenando strings com sinal de adição (+)
        System.out.println("Nome completo: " + nomeCompleto);

        String concatenacao = 1+1+1+"1"; // O resultado será "31" pois a soma dos números é feita primeiro e depois concatenada com a string
        System.out.println("Resultado da concatenação: " + concatenacao);

        String concatenacao2 = 1+"1"+1+1; // O resultado será "1111" pois a primeira operação é a concatenação do número 1 com a string "1", e depois os números são concatenados com a string resultante
        System.out.println("Resultado da concatenação 2: " + concatenacao2);

        String concatenacao3 = "1"+(1+1+1); // O resultado será "13" pois a soma dos números é feita primeiro e depois concatenada com a string
        System.out.println("Resultado da concatenação 3: " + concatenacao3);

        // Operador ternário
        int a = 5;
        int b = 10;
        int c = (a > b) ? a : b; // Se a for maior que b, atribui o valor de a em c, caso contrário atribui o valor de b em c
        System.out.println("Maior valor: " + c);

        // Operadores lógicos
        boolean condicao1 = true;
        boolean condicao2 = false;
        boolean resultadoAnd = condicao1 && condicao2; // E/AND lógico
        boolean resultadoOr = condicao1 || condicao2; // OU/OR lógico
        System.out.println("E lógico: " + resultadoAnd);
        System.out.println("OU lógico: " + resultadoOr);

    }
}
