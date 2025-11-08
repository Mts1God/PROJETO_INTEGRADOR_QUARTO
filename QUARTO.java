import java.util.Scanner;

public class Quarto  {
	public static void entrar() {
		
        Scanner sc = new Scanner(System.in);
        
        int escolha;

        System.out.println("=== QUARTO ===");
        System.out.println("Ao entrar no quarto um calafrio me subiu a espinha...");
        System.out.println("Há um corpo na cama, pálido, sem sinais de luta..");
        System.out.println("Um pano estranho na mesa de cabeceira...");
        System.out.println("Talvez este pano tenha sido usado para sufocar e matar o velho...");
        System.out.println();

        do {
            System.out.println("O que você deseja fazer agora?");
            System.out.println("1 - Ir para a Sala de Jantar");
            System.out.println("2 - Ir para a Cozinha");
            System.out.println("3 - Ir para a Varanda");
            System.out.println("4 - Examinar o pano");
            System.out.println("0 - Sair do cômodo");
            System.out.print("Escolha: ");
            
            escolha = sc.nextInt();
            System.out.println();

            switch (escolha) {
                case 1:
                    System.out.println("Você segue em direção à Sala de Jantar...");
                    SalaJantar.entrar();
                    break;
                case 2:
                    System.out.println("Você vai até a Cozinha...");
                    Cozinha.entrar();
                    break;
                case 3:
                    System.out.println("Você caminha até a Varanda...");
                    Varanda.entrar();
                    break;
                case 4:
                    System.out.println("O pano realmente foi usado para sufocar alguém, tem sangue nele...");
                    System.out.println("existem pequenas marcas de dedos nas bordas do tecido.");
                    System.out.println("na parte de trás do pano existe uma digital sobre o sangue seco.");
                    break;
                case 0:
                    System.out.println("Você decide sair do quarto.");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
            System.out.println();
        } while (escolha != 0);

        sc.close();
    }
}