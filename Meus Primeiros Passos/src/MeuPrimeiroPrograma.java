import javax.swing.*;
import java.awt.*;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import java.util.Scanner;

public class MeuPrimeiroPrograma {
    static void soma (int a, int b){
        int s=a+b;
        //return
        System.out.println("A soma é " + s);
    }

    public static void main(String[] args) {

        System.out.println("começou o programa!");
        soma(5,2);


/*
        System.out.println("Óla, André");
        Date HORARIO = new Date();
        System.out.println("O horario é");
        System.out.println(HORARIO.toString());

        String IDIOMA = Locale.getDefault().getLanguage();
        String PAÍS = Locale.getDefault().getCountry();

        System.out.println(IDIOMA);
        System.out.println(PAÍS);

        Toolkit toolkit = Toolkit.getDefaultToolkit();
        Dimension screenSize = toolkit.getScreenSize();
        int largura = screenSize.width;
        int altura = screenSize.height;
        System.out.println("a resolução da tela é: "
                + largura + "x" + altura);

        String nome = "André";
        System.out.println("---------------------------VARIAVEIS--------------------");

        int anos = 54; //idade

        System.out.println(" ele(a) tem " + anos + " anos de idade ");

        int idade = (int) 33; // "typecast"

        System.out.println("Jesus tinha " + idade + " anos");

        Integer Idade = new Integer(12); //Wrapper Class

        System.out.println("Pedro tem um filho de " + Idade + " anos de idade");

        // divisoria ---------------------
        float salario = 1500.79f;
        System.out.println(salario);

        float Salario = (float) 1200.50f;
        System.out.println(Salario);

        float dinheiro = new Float(10.000f);
        System.out.println(dinheiro);

        // divisoria---------------------------------------
        char letra = 'A';
        System.out.println(letra);

        char Letra = (char) 'B';
        System.out.println(Letra);

        Character LETRA = new Character('C');
        System.out.println(LETRA);

        //divisoria ------------------------------
        boolean rico = true;
        System.out.println(rico);


        boolean casado = (boolean) true;
        System.out.println(casado);


        boolean ComFome = new Boolean(false);
        System.out.println(ComFome);

        /*  System.out.println("MeuPrimeiroPrograma.main");
         *'ln' é quebra de linha.
         * System.out.printlf é formatação EX: ("nota é 2.%," nota); casas decimais
         * System.out.printlf EX: ("nota de %s é 2.%,", nome,  nota); esse "S" é de String
         * System.out.format EX: ("nota de %s é 2.%,", nome,  nota);
         */


       /* Scanner dados = new Scanner(System.in);


        System.out.print("Qual o nome do colaborador?");
        String NOME =  dados.nextLine();
        System.out.println("Digite o salario do colaborador");
        Float SALARIO = dados.nextFloat();
*/
       // System.out.format("O salario de %s é de %.2f \n",  NOME , SALARIO); */
       // System.out.println("o salario é R$:" + salario);
       // System.out.printf("o salario é %.5f \n ", salario);

        // \n é a quebra da linha, e printf e para as casas decimais

       // System.out.format("O salario de %s é de %.2f \n", nome, salario);

        System.out.println("-----------------INCOMPATIBILIDADES NÚMEROSOS <-> STRING -----------------------");
    /*int valor =20;
    String data= valor; */

        System.out.println("-----------------TESTANDO TIPOS -----------------------");

        /*
         /*int idade = 20;

         *String valor= Integer.toString(idade);
         *System.out.println(idade);
         */
        /*String valor = "25";
         *int idade = Integer.parseInt(valor);
         *System.out.println(valor);

         *String valor = "50";
         *float idade = Float.parseFloat(valor);*System.out.printf( "%.2f", idade);
         */


        System.out.println("-----------------OPERADORES ARITMETICOS----------------------------");
        int numero = 20;
        numero--;
//'o ++ adiciona mais um N, mesma coisa com --'
        int numero2 = 19;
        float m = (numero + numero2) / 5; // o 'm' é de média
        System.out.println("o valor medio é de " + m);

//----------------------OPERAÇÃO DE ATRIBUIÇÃO--------------------------

        /*  += SOMAR E ATRIBUIR  ex: a+=b | a=a+b
         *  -= SUBITRAIR E ATRIBUIR ex: a-=b | a=a-b
         *  *= MULTIPLICAR E ATRIBUIR ex: a*=b | a=a*b
         *  /= DIVIDIR E ATRIBUIR ex: a/=b | a=a/b
         *  %= RESTO E ATRIBUIR ex: a%=b | a=a%b
         */
        double nada = 5;
        nada /= 4;
        System.out.printf("%.2f \n", nada);


        System.out.println("-----------------CLASSES MATH----------------------------");

        /* PI | Math.PI = 3,1415...
         * pow |exponenciação Math.pow(5,2) =  25
         * sqrt |raiz quadrada Math.sqrt(25) =  5
         * cbrt | raiz cúbica Math.cbrt(27) = 3
         *
         * abs | valor absoluto Math.abs(-10) = 10
         * floor | arredonda para baixo Math.floor (3,9) = 3
         * ceil | arredonda para cima Math.ceil (4,2) = 5
         * round | arredonda aritmeticamente Math.round (5,6) = 6
         *
         * Math.random() gera um N de 0,0 a 1,0
         * doble ale = Math.random()
         * int n= (int 15 + ale * (50-15)   ); //vai gerar um N aleatorio de 15 a 50
         *
         */

       /* System.out.printf("%.1f",PI);
        System.out.printf(pow(5,5));

        */

        System.out.println("-----------------OPERADORES TERNÁRIO----------------------------");
        int h1, h2, r;
        h1 = 5;
        h2 = 7;
        r = (h1 > h2) ? h1 : h2; // ou eu poderia colocar "(h1>h2)?0:1" e ele iria receber 0 ou 1
        System.out.println(r);

        /* OPERADORES RELACIONAIS
         *  > | Maior que | 5>2 | true
         *  < | Menor que | 4<1 | false
         *  >= | Maior ou igual a | 8>=3 | true
         *  <= | Menor ou igual a | 6<=6 |true
         *  == | Igual a | 9==8 |false
         *  != | Diferente que | 4!= 5 |true
         */

        String name1 = "André";
        String name2 = "André";
        String name3 = new String("André");
        String Resultado;
        Resultado = (name1.equals(name2)) ? "Igual" : "Diferente";
        System.out.println(Resultado);

        /*  OPERADORES LÓGICOS
         * && -  .E. - TRUE && FALSE - FALSE
         * || -  .OU. - FALSE||TRUE - TRUE
         * ^ -  .XOU. - TRUE ^ TRUE - FALSE
         * ! -  .NAO. - !FALSE - TRUE
         *
         * p | q | p&&q
         * V | V | T
         * V | F | F
         * F | V | F
         * F | F | F
         *
         *
         * p | q | p||q
         * V | V | T
         * V | F | T
         * F | V | T
         * F | F | F
         *
         *
         * p | q | p^q
         * V | V | F
         * V | F | T
         * F | V | T
         * F | F | F
         *
         *
         * p | !p
         * V | F
         * F | V
         *
         */


        // ? OPERADOR TERNARIO

        int one = 4;
        int two = 55;
        int tre = 64;
        boolean o;
        o = (one < two ^ two >= tre) ? true : false;
        System.out.println(o);

       /* Scanner dados = new Scanner(System.in);
        System.out.println("digite a sua idade");
        int maturidade = dados.nextInt();
        int anoNascimento = 2026 - maturidade;

        System.out.println("Você nasceu em: " + anoNascimento);

        String maiorIdade = (idade >= 18) ? "Maior de idade" : "Menor de idade";
        System.out.println(maiorIdade);
       */

        System.out.println("----------------- ESTRUTURAS CONDICIONAIS ----------------------------");
        //CONDIÇÃO SIMPLES
        /*
         *
         * float n1=teclado.nextFloat();
         * float n2=teclado.nextFloat();
         * float m= (n1+n2)/2;
         * System.out.println (m);
         * if (m>9) {
         *  System.out.println ("parabéns");
         *  }
         *
         */


      /*  Scanner school = new Scanner(System.in);

        System.out.print("Digite a sua primeira nota:");
        float nota1 = school.nextFloat();

        System.out.print("Digite a sua segunda nota:");
        float nota2 = school.nextFloat();

        System.out.print("Digite a sua terceira nota:");
        float nota3 = school.nextFloat();

        float average = (nota1+nota2+nota3) /3;

        System.out.printf("Sua media foi de: %.1f \n " , average);
        if (average >=8) {
            System.out.print("Parabéns você passou");
        }
        else {
                System.out.println("Que pena, você não atingiu a média");
            }
    */

// ----------------------------------------------CONDIÇÃO COMPOSTA--------------------------------------------------------

        /*
         * Scanner input = new Scanner(System.in);
         * System.out.printl ("Write down the year you were born.");
         * int birth= teclado.nextInt();
         * int age= 2026 - birth;
         * if (age>=18){
         * System.out.print ("of legal age");
         * }
         * else {
         * System.out.print ("minor of age");
         * }
         */
// -----------------------------------DESAFIO DE EQUAÇÃO DE SEGUNDO GRAU ------------------------------
        /* int a = Integer.parseInt(); //colocar o valor ou o borão
         * int b = Integer.parseInt();
         * int c = Integer.parseInt();
         *
         * double delta  = Math.pow (b,2) - 4 * a * c;
         * String.format("%.1,d");
         *
         * if (d<0) {
         *System.out.print("tem raiz");
         * }
         * else {
         * System.out.print("não tem raiz");
         * }
         *
         * //resultado
         *
         */

    /*    Scanner voto = new Scanner(System.in);
        System.out.println("Qual a data do seu nascimento? \n");
        int nascimento = voto.nextInt();
        int ano= 2026-nascimento;
        if { (nascimento <16)
            System.out.println("Não vota");
        }
        else{
            if ((nascimento>=16 && nascimento>=18) || (nascimento>70)) {
            System.out.println("Obrigatorio");
        } else {
                System.out.println("Obrigatorio");
            }

 */

     /*   Scanner voto = new Scanner(System.in);
        System.out.println("Em que ano você nasceu?");
        int anoNascimento = voto.nextInt();
        int calculo=2026-anoNascimento;

        System.out.println("Você tem " + calculo + (" anos "));

        int years = 2026 - anoNascimento; // Calculo da idade

        if (years < 16) {
            System.out.println(" Não vota");
        }
        else if ((years >= 16 && years < 18) || (years > 70)) {
            // Se tem 16 ou 17 ANOS, OU se tem mais de 70
            System.out.println("Voto Opcional");
        }
        else {
            // Se não é menor que 16 e não é opcional, só pode ser obrigatório
            System.out.println("Voto Obrigatório");
        }
*/
        System.out.println("----------------- CONDIÇÃO DE MÚLTIPLA ESCOLHA ----------------------------");

  /*          Scanner tec = new Scanner(System.in);
        System.out.println("digite quantas pernas vocês tem");
        int perna = tec.nextInt();
        String tipo;
        switch(perna){
            case 1:
                tipo = "duas";
                break;
            case 2:
                tipo = "três";
                break;
            case 3:
                tipo = "quatro";
                break;
            case 4:
                tipo = "cinco";
                break;
            case 6:
                tipo = "diferente";
                break;
            default:
                tipo = "fora do comum em questão as pernas";
                break;

        }
        System.out.println("ele (a) é uma pessoas com " + tipo + " pernas");
    */
        System.out.println("----------------- ESTRUTURA DE REPETIÇÃO ----------------------------");

        int cc = 0;
        while (cc < 3) {
            cc++;
        }
        System.out.println("cambalhota" + cc);


            /* EXEMPLO DO IF (TEM ALGUMAS FORMAS DE FAZER
            int cc =0;
        while (cc<10) {
            cc++;
            if (cc== 5 || cc==7 || 9) {
            continue
            }
            System.out.println("cambalhota" + cc);


             */

  /* EXEMPLO DO IF (TEM ALGUMAS FORMAS DE FAZER
            int cc =0;
        while (cc<10) {
            cc++;
            if (cc== 5 || cc==7 || 9) {
            continue;
            }
            if (cc==7) {
            break;
            }
            System.out.println("cambalhota" + cc);

   */


        System.out.println("----------------- ESTRUTURA DE REPETIÇÃO - 2 ----------------------------");
/*
            int ca=1;
            do {
                System.out.println(ca);
                ca++;
            }while(ca<=4);

    int n, s=0;
    String resp;
    Scanner teck = new Scanner(System.in);
        do {
        System.out.print("digite um N: ");
     n = teck.nextInt();
     s += n; // s=s+n;
     System.out.print("quer continuar S/N ?");
     resp = teck.next();
 } while (resp.equals("S"));
        System.out.print("A soma de todos os valores é" + s);

*/
        System.out.println("----------------- EXERCICIO ----------------------------");
    /*    int n, s = 0;
        do {
            n = Integer.parseInt(JOptionPane.showInputDialog(null,
                    "<html> informe um número: (valor 0 interrompe)<html>"));
            s += n;
        } while (n != 0);
        JOptionPane.showInternalMessageDialog(null, "<html>Resultado final <br> --------" + "<br>Somatório vale " + s + "</html>");
        if (n % 2 == 0 && n == 0) {
            s += n;
        }while (m ==0);

 JOptionPane.showMessageDialog(null, "<html> Resultado final <br> --------" + "<br> Os números PARES são " + s + "</html>");

        if (n % 2 != 0 && n != 0) {
            s += n;
        }while (m !=0);

        JOptionPane.showMessageDialog(null, "<html> Resultado final <br> --------" + "<br> Os números IMPAR são " + s + "</html>");
*/
        // O CODIGO ACIMA TENTEI MAS PEDI AJUDA DO GPT

        /*
        for (int AB= 1 ; AB<= 10; AB ++) {
            System.out.println(AB);


        for (int dez = 4;  dez<=15; dez++)
            System.out.println(dez);
        }
        }

         */

        DefaultListModel<String> lista1 = new DefaultListModel<>();
        for (int AB= 1 ; AB<= 10; AB ++) {
            System.out.println(AB);
            lista1.addElement(String.valueOf(AB));
        }
        System.out.println("----------------- VETORES ----------------------------");

      /*  int v[] = {12,7,3,8,1,2}; //são 6 casas
        System.out.println("total de casas em v é " + v.length);
        for (int G=0; G <5; G++) {
            System.out.println("Na posição " + G + " temos o valor : " + v [G]);
        }
        */
//OU
       /* int v[] = {12,7,3,8,1,2}; //são 6 casaS
        for (int G=0; G <=v.length-1; G++) {
            System.out.println("Na posição " + G + " temos o valor : " + v [G]);
        }
*/
     /*   String mes[] = {"jan","fev","mar","abr","mai","jun","jul","ago","set","out","nov","dez"};
        int total[] = {31,28,31,30,31,30,31,31,30,31,30,31};
        for (int c=0; c<mes.length; c++) {
            System.out.println("o mês de " + mes[c] + " Tem " +  total[c] + " dias no mês" );
        }

        int v[] = {12,7,3,8,1,2}; //são 6 casas
        Arrays.sort(v); // para colocar em ordem
        for (int valor: v) {
            System.out.println( valor);
        }
*/
       /*  int vet[] = {3,2,0,4,1,8,7,6,9};
        for (int v : vet) {
            System.out.print(v);
        }
        System.out.println("");
        int p =  Arrays.binarySearch(vet, 7);
        System.out.println("Encontrei o valor na posição " + p); // indices negativos EX: -8, NÃO exixtem
       */
    /*
       int num[] = new int[5];
       Arrays.fill(num, 33);
       for (int valor: num) {
           System.out.print(valor + ",");
       }

     */
        System.out.println("----------------- METODOS ----------------------------");
        // Void= não vai ter retorno

    }
    }