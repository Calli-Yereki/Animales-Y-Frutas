package paquete.animales.frutas;

import java.util.ArrayList;
import java.util.List;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//HABITATS ------------------------------------------------------------------
			// Habitat Sabanaaaaa (Calli) -------------------------------------------
	        Habitat sabana = new Habitat("Sabana", 35.0, "África");
	        Habitat desierto = new Habitat("Desierto", 40.0, "África");
	    //---------------------------------------------------------------------------   
	        
	    //CUIDADORES
			// Cuidador Calliiiiiiii (Calli) ----------------------------------------
			Cuidador calli = new Cuidador("Calli Peña", 0, "Felinos");
			Cuidador christofer = new Cuidador("Christofer Lopez", 0, "Felinos");
	    //---------------------------------------------------------------------------
			
		//ORIGENES
	        // Origen Mexicooooo (Calli) --------------------------------------------
	        Origen mexico = new Origen("México", "Chihuahua", "Granja del Sol");
	        //Origen Español Ostia tio (Calli)---------------------------------------
	        Origen españa = new Origen("España", "Valencia", "Huerto Real");
	    //---------------------------------------------------------------------------
	        
	    //INFORMACIONES NUTRICIONALES
	        //Informacion nutricional de una manzana lol (Yereki)--------------------
	        InformacionNutricional infoManzana = new InformacionNutricional(52, 10.0, 2.4, 0.3);
	    //---------------------------------------------------------------------------
        
	    //MANZANAS
	        //Manzana 1 y 2 por calli
	        Manzana manzana1 = new Manzana("Manzana Roja", "Roja", 0.2, 8, mexico, infoManzana);
	        Manzana manzana2 = new Manzana("Manzana Verde", "Verde", 0.15, 5, españa, infoManzana);
	    //---------------------------------------------------------------------------    
	        
	    //LEONES
	        //Leon 1 y 2 por calli
	        Leon leon1 = new Leon("Simba", 5, 190.0, sabana, calli);
	        Leon leon2 = new Leon("Mufasa", 12, 250.0, sabana, calli);
	        Leon leon3 = new Leon("Tiger", 7, 229.0, desierto, christofer);
	    //---------------------------------------------------------------------------
	    
	        
	    //Lista de objetos creados (para mostrarlos mas facil)
	        List<Object> elementos = new ArrayList<>();
	        elementos.add(leon1);
	        elementos.add(leon2);
	        elementos.add(leon3);
	        elementos.add(manzana1);
	        elementos.add(manzana2);
	        
	    //Aquí se muestra la informacion de cada objeto de la lista
	        for (Object item : elementos) {
	            //instanceof pregunta si el objeto es una instancia de la interfaz o no
	            if (item instanceof Leon) {
	                ((Leon) item).mostrarInfo();
	            } 
	            else if (item instanceof Manzana) {
	                ((Manzana) item).mostrarInfo();
	            }
	            //Agregar otras clases en caso de ser creadas, ejemplo:
	            /*else if (item instanceof ObjetoNuevo) {
	                ((ObjetoNuevo) item).mostrarInfo();
	                }
	           */
	            
	            if (item instanceof Comestible) {
	                System.out.println("-> ¡Este elemento es COMESTIBLE!");
	            } else {
	                System.out.println("-> Este elemento NO se puede comer.");
	            }
	            System.out.println("------------------------------------\n");
	        }
	}

}
