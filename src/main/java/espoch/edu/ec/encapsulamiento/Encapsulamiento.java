

package espoch.edu.ec.encapsulamiento;

import espoch.edu.ec.encapsulamiento.Clases.Persona;


public class Encapsulamiento {

    public static void main(String[] args) {
        Persona personaUno  = new Persona("2200323513", "Deysi", "Alvares ");
        System.out.println(personaUno.toString());
        personaUno.setNombre("Marlyn");
        personaUno.setApellido("Martines");
        personaUno.setCedula("220056476");
        
        System.out.println(personaUno.toString());
        
        System.out.println(personaUno.getApellido());
        System.out.println(personaUno.getCedula());
        System.out.println(personaUno.getNombre());
                
    }
}
