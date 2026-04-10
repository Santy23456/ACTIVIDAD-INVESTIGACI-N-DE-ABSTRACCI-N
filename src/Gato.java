public class Gato extends Animal implements Mascota {
    String nombre;

    public Gato(int patas, String nombre) {
        super(patas);
        this.nombre = nombre;
    }

    @Override
    public void comer() {
        System.out.println("El gato " + nombre + " come atún.");
    }

    @Override
    public void jugar() {
        System.out.println(nombre + " juega con un ovillo.");
    }
}