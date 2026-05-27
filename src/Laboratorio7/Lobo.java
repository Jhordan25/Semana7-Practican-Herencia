
package Laboratorio7;

public class Lobo extends Canino {

    public int numeroCamada;
    public String especieLobo;

    public Lobo(){
        
    }

    public Lobo(int numeroCamada, String especieLobo, String habitat, Double altura, Double largo, Double peso, String nombreCientifico, Double tamañoColmillos, String color) {
        super(habitat, altura, largo, peso, nombreCientifico, tamañoColmillos, color);
        this.numeroCamada = numeroCamada;
        this.especieLobo = especieLobo;
    }

    public int getNumeroCamada() {
        return numeroCamada;
    }

    public void setNumeroCamada(int numeroCamada) {
        this.numeroCamada = numeroCamada;
    }

    public String getEspecieLobo() {
        return especieLobo;
    }

    public void setEspecieLobo(String especieLobo) {
        this.especieLobo = especieLobo;
    }
    

    @Override
    String comer() {
        String n = "Los " +getNombreCientifico() +" conocido como lobo se alimenta de ciervos"
                + " tienen un color "+ getColor()+" y unos "
                + getTamañoColmillos() +"cm del tamaño de sus colmillos" ;
        return n;
    }

    @Override
    String dormir() {
        String n =  "EL "+ getNombreCientifico() + " conocido como lobo duerme aproximadamente 9 horas diarias en el "
                + getHabitat();
        return n;
    }

    @Override
    String correr() {
        String n = "Los lobos son depredadores peligrosos con su colmillos de "+ getTamañoColmillos() + "cm";
        return n;
    }

    @Override
    String comunicarse() {
        String n = "EL "+ getNombreCientifico()+ ", con una altura de "+getAltura() +"m y un largo de "
                + getLargo()+"cm caza renos utilizando con facilidad por su gran colmillos de "+ getTamañoColmillos()+"cm";
        return n;
    }
    
}
