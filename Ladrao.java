public class Ladrao extends Personagem {

    Ladrao(String nome, double vida, double cc, double dc, double str, double def, double dex) {
        super(nome, vida, cc, dc, str, def, dex);
        System.out.println("Ladrão instanciado");
    }

    @Override
    public void mostrarAcoes() {
        System.out.println("1 - Ataque Básico\n2 - Cortes rápidos\n3 - Lançamento de adagas\n4 - Ataque furtivo");
    }

    @Override
    public double realizarAcao(int escolha) {
        switch (escolha) {
            case 1:
                return ataqueBasico();
            case 2:
                return cortesRapidos();
            case 3:
                return lancamentoDeAdagas();
            case 4:
                return ataqueFurtivo();
            default:
                return 0;
        }
    }

    private double cortesRapidos() {
        double danoBase = 0.8*getStr();
        double altCritico = 20;
        return calcular(danoBase, altCritico);
    }

    private double lancamentoDeAdagas() {
        double danoBase = 1.5*getStr();
        double altCritico = 15;
        return calcular(danoBase, altCritico);
    }

    private double ataqueFurtivo() {
        double danoBase = 1.8*getStr();
        double altCritico = 35;
        return calcular(danoBase, altCritico);
    }
}
