import java.util.Scanner;

public class exercicio04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double salario;
        int watts;
        double valorwatts, conta;

        System.out.print("Informe o valor do salário mínimo R$: ");
        salario = sc.nextDouble();
        System.out.print("Informe a quantidade de quilowtts: ");
        watts = sc.nextInt();

        valorwatts = salario / 7 / 100;
        conta = watts * valorwatts;

        System.out.println("Valor da conta R$ " + conta);
        System.out.println("Valor do quilowwat R$" + valorwatts);
        System.out.println("Valor da conta com 10% de desconto R$ " + conta * 0.90);
    }
}
