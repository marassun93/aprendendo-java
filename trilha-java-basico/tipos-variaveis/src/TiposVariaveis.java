public class TiposVariaveis {
    public static void main(String[] args) throws Exception {
        
        // Tipos de variáveis
        short numeroCurto = 1;
        int numeroInteiro = 2500; // É o tipo de variável mais utilizado para números inteiros
        float numeroFloat = 1.5f; // Ao declarar um float, é necessário adicionar o sufixo 'f' ao valor
        double numeroDouble = 2.5; // É o tipo de variável mais utilizado para números decimais 
        long numeroLongo = 1000000000L; // Ao declarar um long, é necessário adicionar o sufixo 'L' ao valor    

        String meuNome = "Marcus";
        
        System.out.println("Número longo: " + numeroLongo);
        System.out.println("Número float: " + numeroFloat);
        System.out.println("Número double: " + numeroDouble);
        System.out.println("Meu nome: " + meuNome);

        // Conversão de tipos
        int numeroInt = (int) numeroDouble; // Conversão explícita de double para int
        System.out.println("Número int (após conversão): " + numeroInt);
        double numeroDoubleConvertido = numeroInt; // Conversão implícita de int para double
        System.out.println("Número double (após conversão): " + numeroDoubleConvertido);

        // Constantes
        final double PI = 3.14159; // Ao declarar uma constante, é necessário utilizar a palavra-chave 'final' e o nome da constante deve ser escrito em letras maiúsculas  
        System.out.println("Valor de PI: " + PI);
    }
}
