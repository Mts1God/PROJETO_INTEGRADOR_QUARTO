import java.util.Scanner;

public class SalaJantar {
    public static void entrar() {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== SALA DE JANTAR ===");
        System.out.println("A mesa está posta, mas o jantar nunca aconteceu...");
        System.out.println();

        System.out.println("1 - Voltar para o Quarto");
        int escolha = sc.nextInt();

        if (escolha == 1) Quarto.entrar();
    }
}
