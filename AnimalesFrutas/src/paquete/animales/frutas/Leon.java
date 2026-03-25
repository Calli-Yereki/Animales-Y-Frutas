package paquete.animales.frutas;

public class Leon extends Animal{

	public Leon(String nombre, int edad, double peso, Habitat habitat, Cuidador cuidador) {
		super(nombre, edad, peso, habitat, cuidador);
		// TODO Auto-generated constructor stub
	}

	@Override
	public String hacerSonido() {
		// TODO Auto-generated method stub
		return "Rugido";
	}
	
	public void mostrarInfo() {
        System.out.println("--- INFO ANIMAL ---");
        super.mostrarInfo(); // Llama al método de la clase padre (Animal)
        System.out.println("Sonido: " + hacerSonido());
        System.out.println("Comestible: No");
    }

}
