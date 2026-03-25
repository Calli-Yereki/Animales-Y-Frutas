package paquete.animales.frutas;

public abstract class Animal {
	protected String nombre; //Protected es para que solo las clases hijas puedan
	protected int edad;		 //leer las clases que estén en el mismo pa
	protected double peso;   //subclases

	protected Habitat habitat;
	protected Cuidador cuidador;
	
	public Animal(String nombre, int edad, double peso, Habitat habitat, Cuidador cuidador) {
        this.nombre = nombre;
        this.edad = edad;
        this.peso = peso;
        this.habitat = habitat;
        this.cuidador = cuidador;
    }
	
	public abstract String hacerSonido();
	
	public void mostrarInfo() {
		System.out.println("Animal: " + nombre);
        System.out.println("Edad: " + edad + " años");
        System.out.println("Peso: " + peso + " kg");
        System.out.println("Hábitat: " + habitat.tipo + " (" + habitat.region + ")");
        System.out.println("Cuidador: " + cuidador.nombre + " - Especialidad: " + cuidador.especialidad);	
	}
	
}
