import java.util.Scanner;

public class MainLuta {
    
    public static void main(String[] args) {
        Scanner ent = new Scanner(System.in);
        Personagem p1, p2;

        System.out.print("\n1 - Guerreiro\n2 - Arqueiro\n3 - Mago\n4 - Ladrão\nEscolha a classe para o primeiro jogador: ");
        int classe = ent.nextInt();
        switch (classe) {
            case 1:
                p1 = new Guerreiro("Guerreiro 1",220,5,2,65,40,5);
                break;
            case 2:
                p1 = new Arqueiro("Arqueiro 1",160,25,1.75,45,25, 40);
                break;
            case 3:
                p1 = new Mago("Mago 1",120,35,3,18,5, 35);
                break;
            case 4:
                p1 = new Ladrao("Ladrão 1",140,50,2,35,15, 70);
                break;
            default:
                System.out.println("Nenhuma classe foi selecionada, gerando personagem genérico");
                p1 = new Personagem("Personagem 1",170,15,1.5,45,20, 20);
        }

        System.out.print("\n1 - Guerreiro\n2 - Arqueiro\n3 - Mago\n4 - Ladrão\nEscolha a classe para o primeiro jogador: ");
        int classe2 = ent.nextInt();
        switch (classe2) {
            case 1:
                p2 = new Guerreiro("Guerreiro 2",220,5,2,65,40,5);
                break;
            case 2:
                p2 = new Arqueiro("Arqueiro 2",160,25,1.75,45,25, 40);
                break;
            case 3:
                p2 = new Mago("Mago 2",120,35,3,18,5, 35);
                break;
            case 4:
                p2 = new Ladrao("Ladrão 2",140,50,2,35,15, 70);
                break;
            default:
                System.out.println("Nenhuma classe foi selecionada, gerando personagem genérico");
                p2 = new Personagem("Personagem 2",170,15,1.5,45,20, 20);
        }

        Batalha Batalha = new Batalha(p1,p2);
        Batalha.iniciarBatalha();
    }
}
