package es.eduacionadistancia.ed1dawdist.tarea4;

public class Animal {

    private String nombre;

    public Animal(String nombre) {
        this.nombre = nombre;
    }

    public void comer() {
        System.out.println("Necesita comer diariamente para sobrevivir");
    }

    public void dormir() {
        System.out.println("Dormir es indispensable para descansar");
    }

    public void reproducir() {
        System.out.println("Originar nuevos seres vivos");
    }

    public void relacionar(Animal a) {
        System.out.println("Con el animal: " + a.getNombre());
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "Animal{nombre=" + nombre + "}";
    }
}