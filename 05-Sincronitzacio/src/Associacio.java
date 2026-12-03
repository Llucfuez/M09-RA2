public class Associacio {
    private final int numSocis = 1000;
    private final Soci[] socis;

    public Associacio() {
        socis = new Soci[numSocis];

        for (int i = 0; i < numSocis; i++) {
            socis[i] = new Soci("Soci-" + (i + 1));
        }
    }

    public void iniciaCompteTempsSocis() {
        for (Soci soci : socis) {
            soci.start();
        }
    }

    public void esperaPeriodeSocis() {
        for (Soci soci : socis) {
            try {
                soci.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    public void mostraBalanceComptes() {
        System.out.printf("Saldo: %.2f%n", Compte.getInstancia().getSaldo());
    }
}
