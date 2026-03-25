package paquete.animales.frutas;

public abstract class Fruta {
	protected String nombre;
    protected String color;
    protected double peso;
    protected int nivelDulzura;

    protected Origen origen;
    protected InformacionNutricional infoNutricional;

    public Fruta(String nombre, String color, double peso, int nivelDulzura, Origen origen, InformacionNutricional infoNutricional) {
        this.nombre = nombre;
        this.color = color;
        this.peso = peso;
        this.nivelDulzura = nivelDulzura;
        this.origen = origen;
        this.infoNutricional = infoNutricional;
    }

    // Método abstracto obligatorio
    public abstract TipoSabor tipoSabor();

    public void mostrarInfo() {
        System.out.println("Fruta: " + nombre);
        System.out.println("Color: " + color);
        System.out.println("Sabor predominante: " + tipoSabor());
        System.out.println("Origen: " + origen.pais);
    }
}
