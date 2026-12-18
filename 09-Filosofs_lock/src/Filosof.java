import java.util.Random;

public class Filosof extends Thread {
    private long iniciGana;
    private long fiGana;
    private int gana;
    private Forquilla forquillaDreta;
    private Forquilla forquillaEsquerra;
    private Random random = new Random();

    public Filosof(String nom) {
        super(nom);
        resetGana();
    }

    public Forquilla getForquillaDreta() { return forquillaDreta; }
    public void setForquillaDreta(Forquilla f) { this.forquillaDreta = f; }

    public Forquilla getForquillaEsquerra() { return forquillaEsquerra; }
    public void setForquillaEsquerra(Forquilla f) { this.forquillaEsquerra = f; }

    private void esperar() throws InterruptedException {
        Thread.sleep(1000 + random.nextInt(1001));
    }

    public void agafarForquillaEsquerra() {
        forquillaEsquerra.agafar();
    }

    public void agafarForquillaDreta() {
        forquillaDreta.agafar();
    }

    public void agafarForquilles() {
        agafarForquillaEsquerra();
        agafarForquillaDreta();
        System.out.println(getName() + " té forquilles esq(" + forquillaEsquerra.getNum()
                + ") dreta(" + forquillaDreta.getNum() + ")");
    }

    public void dixarForquilles() {
        forquillaDreta.deixar();
        forquillaEsquerra.deixar();
        System.out.println(getName() + " deixa les forquilles");
    }

    public int calcularGana() {
        fiGana = System.currentTimeMillis();
        gana = (int) ((fiGana - iniciGana) / 1000);
        return gana;
    }

    public void resetGana() {
        iniciGana = System.currentTimeMillis();
        gana = 0;
    }

    public void menjar() throws InterruptedException {
        agafarForquilles();
        System.out.println(getName() + " menja amb gana " + calcularGana());
        esperar();
        System.out.println(getName() + " ha acabat de menjar");
        resetGana();
        dixarForquilles();
    }

    public void pensar() throws InterruptedException {
        System.out.println(getName() + " pensant");
        resetGana();
        esperar();
    }

    @Override
    public void run() {
        try {
            while (true) {
                menjar();
                pensar();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}