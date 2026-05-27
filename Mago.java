public class Mago extends Personagem {

    Mago(String nome, double vida, double cc, double dc, double str, double def, double dex) {
        super(nome, vida, cc, dc, str, def, dex);
        System.out.println("Mago instanciado");
    }

    @Override
    public void mostrarAcoes() {
        System.out.println("1 - Ataque Básico\n2 - Bola de fogo\n3 - Relâmpago\n4 - Tempestade de gelo");
    }

    @Override
    public double realizarAcao(int escolha) {
        switch (escolha) {
            case 1:
                return ataqueBasico();
            case 2:
                return bolaDeFogo();
            case 3:
                return relampago();
            case 4:
                return tempestadeDeGelo();
            default:
                return 0;
        }
    }

    private double bolaDeFogo() {
        double danoBase = 2*getStr();
        double altCritico = -10;
        return calcular(danoBase, altCritico);
    }

    private double relampago() {
        double danoBase = 4*getStr();
        double altCritico = -40;
        return calcular(danoBase, altCritico);
    }

    private double tempestadeDeGelo() {
        double danoBase = 2.5*getStr();
        double altCritico = 10;
        return calcular(danoBase, altCritico);
    }
}
