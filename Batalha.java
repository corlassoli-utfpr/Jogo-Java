import java.util.Scanner;

public class Batalha {
    private Personagem p1;
    private Personagem p2;
    private Scanner ent = new Scanner(System.in);

    Batalha(Personagem p1, Personagem p2) {
        this.p1 = p1;
        this.p2 = p2;
        System.out.println("Instância batalha criada");
    }

    public void iniciarBatalha() {
        System.out.println("\nIniciando batalha entre "+p1.getNome()+" e "+p2.getNome()+"\n");
        while (true) {
            turno(p1, p2);
                if (!p2.estaVivo()) {
                    break;
                }
            turno(p2, p1);
                if (!p1.estaVivo()) {
                    break;
                }
        }
        if (p1.estaVivo()) {
            System.out.println(p2.getNome()+" foi derrotado!\n"+p1.getNome()+" ganhou!");
        }
        else {
            System.out.println(p1.getNome()+" foi derrotado!\n"+p2.getNome()+" ganhou!");
        }
    }

    private void turno(Personagem jogador, Personagem rival) {
        System.out.println("Turno de "+jogador.getNome()+"\nVida de "+jogador.getNome()+": "+jogador.getVida()+"\nVida de "+ rival.getNome()+": "+rival.getVida()+"\n");
        jogador.mostrarAcoes();
        System.out.print("Escolha a próxima ação para "+jogador.getNome()+": ");
        int escolha = ent.nextInt();
        double dano = jogador.realizarAcao(escolha);
        rival.receberDano(dano);
    }

    public Personagem getP1() {
        return p1;
    }

    public void setP1(Personagem p1) {
        this.p1 = p1;
    }

    public Personagem getP2() {
        return p2;
    }

    public void setP2(Personagem p2) {
        this.p2 = p2;
    }
}
