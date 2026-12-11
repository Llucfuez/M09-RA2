import java.util.Random;

public class Filosof extends Thread {
    private Forquilla forquillaEsquerra;
    private Forquilla forquillaDreta;
    private int gana;
    private Random random = new Random();

    public Filosof(String nom) {
        super(nom);
        this.gana = 0;
    }

    public Forquilla getForquillaEsquerra() { 
        return forquillaEsquerra; 
    }


    public void setForquillaEsquerra(Forquilla f) { 
        this.forquillaEsquerra = f; 
    }


    public Forquilla getForquillaDreta() { 
        return forquillaDreta; 
    }

    public void setForquillaDreta(Forquilla f) {
         this.forquillaDreta = f; 
    }


    public int getGana() { 
        return gana; 
    }

    private void esperar(int min, int max) {
        try {
            Thread.sleep(min + random.nextInt(max - min + 1));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void menjar() {
        boolean haMenjat = false;
        while (!haMenjat) {


            if (!forquillaEsquerra.isEnUs()) {
                forquillaEsquerra.setEnUs(true);
                System.out.println("Filòsof: " + getName() + " agafa la forquilla esquerra " + forquillaEsquerra.getNumero());


                if (!forquillaDreta.isEnUs()) {
                    forquillaDreta.setEnUs(true);
                    System.out.println("Filòsof: " + getName() + " agafa la forquilla dreta " + forquillaDreta.getNumero());


                    System.out.println("Filòsof: " + getName() + " menja");
                    esperar(1000, 2000);
                    gana = 0;
                    System.out.println("Filòsof: " + getName() + " ha acabat de menjar");


                    forquillaDreta.setEnUs(false);
                    forquillaEsquerra.setEnUs(false);
                    haMenjat = true;
                } else {
                    forquillaEsquerra.setEnUs(false);
                    System.out.println("Filòsof: " + getName() + " deixa l'esquerra(" + forquillaEsquerra.getNumero() + ") i espera (dreta ocupada)");
                    gana++;
                    System.out.println("Filòsof: " + getName() + " gana=" + gana);
                    esperar(500, 1000);
                }
            
            
            } else {
                gana++;
                System.out.println("Filòsof: " + getName() + " gana=" + gana);
                esperar(500, 1000);
            }
        }
    }

    
    public void pensar() {
        System.out.println("Filòsof: " + getName() + " pensant");
        esperar(1000, 2000);
    }

    @Override
    public void run() {
        while (true) {
            pensar();
            menjar();
        }
    }
}