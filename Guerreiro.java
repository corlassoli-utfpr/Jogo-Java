public class Guerreiro extends Personagem {

    Guerreiro(String nome, double vida, double cc, double dc, double str, double def, double dex) {
        super(nome, vida, cc, dc, str, def, dex);
        System.out.println("Guerreiro instanciado");
    }

    @Override
    public void mostrarAcoes() {
        System.out.println("1 - Ataque Básico\n2 - Golpe Pesado\n3 - Investida\n4 - Quebra de guarda");
    }

    @Override
    public double realizarAcao(int escolha) {
        switch (escolha) {
            case 1:
                return ataqueBasico();
            case 2:
                return golpePesado();
            case 3:
                return investida();
            case 4:
                return quebraDeGuarda();
            default:
                return 0;
        }
    }

    private double golpePesado() {
        double danoBase = 1*getStr();
        double altCritico = -10;
        return calcular(danoBase, altCritico);
    }

    private double investida() {
        double danoBase = 1.4*getStr();
        double altCritico = -25;
        return calcular(danoBase, altCritico);
    }

    private double quebraDeGuarda() {
        double danoBase = 1.8*getStr();
        double altCritico = -100;
        return calcular(danoBase, altCritico);
    }
}
