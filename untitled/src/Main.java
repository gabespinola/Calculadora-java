import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        Calculadora calc = new Calculadora();

        int opcao;

        do{
            System.out.println("\n=== Cauculadora ===/");
            System.out.println("1 - Soma");
            System.out.println("2 - Subtração");
            System.out.println("3 - MUltiplicação");
            System.out.println("4 - Divisão");
            System.out.println("0 - Sair");

            System.out.println("Escolha uma opção ");
            opcao = sc.nextInt();

            if (opcao >= 1 && opcao <= 4 ){
                System.out.println("Digite o primeiro numero:");
                double num1 = sc.nextDouble();

                System.out.println("digite o segundo numero: ");
                double num2 = sc.nextDouble();

                switch (opcao){
                    case 1:
                        System.out.println("Resultado:" + calc.somar(num1,num2));
                        break;

                    case 2:
                        System.out.println("Resultado:" + calc.subtrair(num1,num2));
                        break;

                    case 3:
                        System.out.println("Resultado: " + calc.multiplicar(num1,num2));
                        break;

                    case 4:
                        if (num2 != 0){
                            System.out.println("Resultado: "+ calc.dividir(num1,num2));
                        }else {
                            System.out.println("Não é possivel dividir por zero!");
                        }
                        break;

                    default:
                        System.out.println("Opção invalida!");
                }
            }
        } while (opcao!=0);

        System.out.println("Programa encerrado.");

        sc.close();


    }
}