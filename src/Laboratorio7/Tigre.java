package Laboratorio7;

public class Tigre extends Felino {

    public String especie;

    public Tigre() {
        
    }

    public Tigre(String especie, String habitat, Double altura, Double largo, Double peso, String nombreCientifico, Double tamañoGarras, int velocidad) {
        super(habitat, altura, largo, peso, nombreCientifico, tamañoGarras, velocidad);
        this.especie = especie;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }
    
    
    
    
    @Override
    String comer() {
        String n = "La " +getNombreCientifico() +" conocido como tigre se alimenta de mamiferos ungulados"
                + " y puede correr hasta "+ getVelocidad()+" gracias a los "
                + getTamañoGarras() +"cm del tamaño de sus garras" ;
        return n;
    }

    @Override
    String dormir() {
        String n =  "EL "+ getNombreCientifico() + " conocido como tigre duerme aproximadamente 15 horas diarias en el "
                + getHabitat();
        return n;    
    }

    @Override
    String correr() {
        String n = "El tigre alcanza una velocidad de "+ getVelocidad() + "km por hora";
        return n;    
    }

    @Override
    String comunicarse() {
        String n = "EL "+ getNombreCientifico()+ ", con una altura de "+getAltura() +"m y un largo de "
                + getLargo()+"cm caza jabiles utilizando su gran velocidad de "+ getVelocidad()+"km";
        return n;    }
    
}
