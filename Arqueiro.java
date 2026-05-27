public class Arqueiro extends Personagem {

    Arqueiro(String nome, double vida, double cc, double dc, double str, double def, double dex) {
        super(nome, vida, cc, dc, str, def, dex);
        System.out.println("Arqueiro instanciado");
    }

    @Override
    public void mostrarAcoes() {
        System.out.println("1 - Ataque Básico\n2 - Ataque à distância\n3 - Chuva de Flechas\n4 - Tiro Preciso");
    }

    @Override
    public double realizarAcao(int escolha) {
        switch (escolha) {
            case 1:
                return ataqueBasico();
            case 2:
                return ataqueADistancia();
            case 3:
                return chuvaDeFlechas();
            case 4:
                return tiroPreciso();
            default:
                return 0;
        }
    }

    private double ataqueADistancia() {
        double danoBase = 1.5*getStr();
        double altCritico = 15;
        return calcular(danoBase, altCritico);
    }

    private double chuvaDeFlechas() {
        double danoBase = 0.9*getStr();
        double altCritico = 20;
        return calcular(danoBase, altCritico);
    }

    private double tiroPreciso() {
        double danoBase = 2*getStr();
        double altCritico = 10;
        return calcular(danoBase, altCritico);
    }
}
