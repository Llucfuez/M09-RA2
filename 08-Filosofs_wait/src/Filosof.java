import java.util.Random;

public class Filosof extends Thread {
    private int numero;
    private int gana;
    private Forquilla forquillaEsquerra;
    private Forquilla forquillaDreta;
    private Random random = new Random();

    public Filosof(int numero) {
        super("Fil" + numero);
        this.numero = numero;
        this.gana = 0;
    }

    public Forquilla getForquillaEsquerra() { return forquillaEsquerra; }
    public void setForquillaEsquerra(Forquilla f) { this.forquillaEsquerra = f; }

    public Forquilla getForquillaDreta() { return forquillaDreta; }
    public void setForquillaDreta(Forquilla f) { this.forquillaDreta = f; }

    private int tempsAleatori(int min, int max) {
        return min + random.nextInt(max - min + 1);
    }

    public boolean agafarForquillaEsquerra() throws InterruptedException {
        System.out.println(getName() + " intenta agafar forquilla esquerra");
        synchronized (forquillaEsquerra) {
            if (forquillaEsquerra.getPropietari() != Forquilla.LLIURE) {
                System.out.println(getName() + " espera forquilla esq en mans de:"
                        + forquillaEsquerra.getPropietari());
                forquillaEsquerra.wait(tempsAleatori(500, 1000));
                return false;
            }
            forquillaEsquerra.setPropietari(numero);
            return true;
        }
    }

    public boolean agafarForquillaDreta() throws InterruptedException {
        synchronized (forquillaDreta) {
            if (forquillaDreta.getPropietari() == Forquilla.LLIURE) {
                forquillaDreta.setPropietari(numero);
                return true;
            }
        }
        deixarForquilla(forquillaEsquerra);

        synchronized (forquillaDreta) {
            if (forquillaDreta.getPropietari() != Forquilla.LLIURE) {
                System.out.println(getName() + " espera forquilla dreta en mans de:"
                        + forquillaDreta.getPropietari());
                forquillaDreta.wait(tempsAleatori(500, 1000));
            }
        }
        return false;
    }

    public boolean agafarForquilles() throws InterruptedException {
        return agafarForquillaEsquerra() && agafarForquillaDreta();
    }

    private void deixarForquilla(Forquilla forquilla) {
        synchronized (forquilla) {
            forquilla.setPropietari(Forquilla.LLIURE);
            forquilla.notifyAll();
        }
    }

    public void dixarForquilles() {
        deixarForquilla(forquillaEsquerra);
        deixarForquilla(forquillaDreta);
    }

    public void menjar() throws InterruptedException {
        System.out.println(getName() + " menja");
        Thread.sleep(tempsAleatori(1000, 2000));
        gana = 0;
        System.out.println(getName() + " ha acabat de menjar");
    }

    public void pensar() throws InterruptedException {
        System.out.println(getName() + " pensant");
        Thread.sleep(tempsAleatori(1000, 2000));
    }

    @Override
    public void run() {
        try {
            while (true) {
                while (!agafarForquilles()) {
                    gana++;
                }
                System.out.println(getName() + " té forquilles esq("
                        + forquillaEsquerra.getNumero() + ") dreta("
                        + forquillaDreta.getNumero() + ") i gana:" + gana);
                menjar();
                dixarForquilles();
                pensar();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
