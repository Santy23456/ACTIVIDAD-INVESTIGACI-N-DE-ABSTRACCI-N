
public abstract class Animal {
    int patas;

    public Animal(int patas) {
        this.patas = patas;
    }

    public void caminar() {
        System.out.println("Camina con " + patas + " patas");
    }

    public abstract void comer();
}