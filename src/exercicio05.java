import java.util.Scanner;

public class exercicio05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double vlrHora, dsctInss, prcdescontoInss;
        double slrBruto, slrLiquido;
        int nht;


        System.out.print("Informe o valor da aula: ");
        vlrHora = sc.nextDouble();
        System.out.print("Informe o total de horas trabalhadas: ");
        nht = sc.nextInt();
        slrBruto = vlrHora * nht;
        System.out.println("O valor do salário bruto é: R$" + slrBruto);

        System.out.print("Informe a porcentagem de desconto do INSS: ");
        prcdescontoInss = sc.nextDouble();

        dsctInss = slrBruto * prcdescontoInss / 100;
        slrLiquido = slrBruto - dsctInss;

        System.out.println("Salário Liquido: R$" +
                String.format("%.2f", slrLiquido));





    }
}
