package Laboratorio7;

public class Guepardo extends Felino {

    public Guepardo() {
    }

    public Guepardo(String habitat, Double altura, Double largo, Double peso, String nombreCientifico, 
            Double tamañoGarras, int velocidad) {
        super(habitat, altura, largo, peso, nombreCientifico, tamañoGarras, velocidad);
    }

    
    
    @Override
    String comer() {
        String n = "EL " +getNombreCientifico() +" conocido como guepardo se alimenta de gacelas y puede correr hasta "+ getVelocidad()+" gracias a los "
                + getTamañoGarras() +"cm del tamaño de sus garras" ;
        return n;
               
    }

    @Override
    String dormir() {
        String n = "EL "+ getNombreCientifico() + " conocido como guepardo duerme aproximadamente 12 horas diarias en el "+ getHabitat();
        return n;
    }

    @Override
    String correr() {
        String n = "El Guepardo alcanza una velocidad de "+ getVelocidad() + "km por hora";
        return n ;
    }
    

    @Override
    String comunicarse() {
        String n = "EL "+ getNombreCientifico()+ ", con una altura de "+getAltura() +"m y un largo de "
                + getLargo()+"cm caza gacelas utilizando su gran velocidad de "+ getVelocidad()+"km";
        return n ;    }
    
}
