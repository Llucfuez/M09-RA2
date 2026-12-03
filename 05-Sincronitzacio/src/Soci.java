import java.util.Random;

public class Soci extends Thread {
    private final Compte compte;
    private final float aportacio = 10.0f;
    private final int esperaMax = 100;
    private final int maxAnys = 10;
    private final Random random = new Random();

    public Soci(String nom) {
        super(nom);
        this.compte = Compte.getInstancia();
    }

    public Compte getCompte() {
        return compte;
    }

    @Override
    public void run() {
        for (int mes = 0; mes < maxAnys * 12; mes++) {
            if (mes % 2 == 0) {
                compte.ingressar(aportacio);
            } else {
                compte.retirar(aportacio);
            }

            try {
                Thread.sleep(random.nextInt(esperaMax + 1));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}
