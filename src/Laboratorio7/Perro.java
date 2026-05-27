package Laboratorio7;

public class Perro extends Canino {

    public int fuerzaMordida;

    public Perro() {
       
    }

    public Perro(int fuerzaMordida, String habitat, Double altura, Double largo, Double peso, String nombreCientifico, Double tamañoColmillos, String color) {
        super(habitat, altura, largo, peso, nombreCientifico, tamañoColmillos, color);
        this.fuerzaMordida = fuerzaMordida;
    }

    public int getFuerzaMordida() {
        return fuerzaMordida;
    }

    public void setFuerzaMordida(int fuerzaMordida) {
        this.fuerzaMordida = fuerzaMordida;
    }
    
    
    
    
    @Override
    String comer() {
        String n = "Los " +getNombreCientifico() +" conocido como perros se alimenta de animales con"
                + " proteinas ideales como pollos,pavos y pescados,"
                + " tienen colores variados como "+ getColor()+" y unos "
                + getAltura() +"cm de altura" ;
        return n ;
    }

    @Override
    String dormir() {
        String n = "EL "+ getNombreCientifico() + " conocido como perro duerme aproximadamente 12 horas diarias en las "
                + getHabitat();
        return n ;   
    }

    @Override
    String correr() {
        String n = "Los perros pueden cazar animales omnivoros facilmente con su colmillos de "+ getTamañoColmillos() + "cm";
        return n ;   
    }

    @Override
    String comunicarse() {
        String n = "EL "+ getNombreCientifico()+ ", tienen una altura de "+getAltura() +"m y un largo de "
                + getLargo();
        return n ;    
    }
    
}
