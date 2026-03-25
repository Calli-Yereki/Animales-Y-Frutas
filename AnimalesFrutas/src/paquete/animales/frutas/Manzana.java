package paquete.animales.frutas;

public class Manzana extends Fruta implements Comestible {
	
	public Manzana(String nombre, String color, double peso, int nivelDulzura, Origen origen, InformacionNutricional infoNutricional){
		super(nombre,color,peso,nivelDulzura,origen,infoNutricional);
	}
	
	public TipoSabor tipoSabor() {
        return TipoSabor.DULCE;
    }
	
	public String formaDeComer() {
        return "Cruda o en postres";
    }
	
	public int caloriasAportadas() {
        // Podemos usar el dato que viene en la clase de datos InformacionNutricional
        return this.infoNutricional.calorias;
    }
	
	public void mostrarInfo() {
        System.out.println("--- INFO FRUTA ---");
        super.mostrarInfo(); // Llama al mostrarInfo de Fruta
        System.out.println("Forma de comer: " + formaDeComer());
        System.out.println("Calorías: " + caloriasAportadas());
        System.out.println("---------------------------");
    }

}
