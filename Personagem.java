import java.util.Random;

public class Personagem {
    private String nome;
    private double vida;
    private double cc;
    private double dc;
    private double str;
    private double def;
    private double dex;
    protected Random random = new Random();

    Personagem(String nome, double vida, double cc, double dc, double str, double def, double dex) {
        this.nome = nome;
        this.vida = vida;
        this.cc = cc;
        this.dc = dc;
        this.str = str;
        this.def = def;
        this.dex = dex;
        System.out.println("Personagem instanciado");
    }

    protected double ataqueBasico() {
        double danoBase = 0.5*getStr();
        double altCritico = 0;
        return calcular(danoBase,altCritico);
    }

    protected double calcular(double danoBase, double altCritico) {
        double danoFinal = 0;
        double chance = random.nextDouble();
        if (chance<((getCc()+altCritico)/100)) {
            System.out.println("Ataque crítico!");
            danoFinal = danoBase * getDc();
        }
        else {
            danoFinal = danoBase;
        }
        return danoFinal;
    }

    public void mostrarAcoes() {
        System.out.println("1 - Ataque Básico");
    }

    public double realizarAcao(int escolha) {
        switch (escolha) {
            case 1:
                return ataqueBasico();
        
            default:
                return 0;
        }
    }

    public void receberDano(double dano) {
        double chance = random.nextDouble();
        double desvio = getDex()/2.5;
        if (chance<(desvio/100)) {
            System.out.println("Ataque esquivado! (-100%)");
            dano = 0;
        }
        else {
            double chance2 = random.nextDouble();
            double defesa = getDef()/1.5;
            if (chance2<(defesa/100)) {
                System.out.println("Ataque bloqueado (-50%)");
                dano = dano/2;
            }
        }
        this.vida = getVida() - dano;
        System.out.println("Dano recebido: "+dano+"\n");
    }

    public boolean estaVivo() {
        return this.vida > 0;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setVida(double vida) {
        this.vida = vida;
    }

    public double getVida() {
        return vida;
    }

    public void setCc(double cc) {
        this.cc = cc;
    }

    public double getCc() {
        return cc;
    }
    
    public void setDc(double dc) {
        this.dc = dc;
    }

    public double getDc() {
        return dc;
    }

    public void setDef(double def) {
        this.def = def;
    }

    public double getDef() {
        return def;
    }
    
    public void setDex(double dex) {
        this.dex = dex;
    }

    public double getDex() {
        return dex;
    }

    public void setStr(double str) {
        this.str = str;
    }

    public double getStr() {
        return str;
    }
}
