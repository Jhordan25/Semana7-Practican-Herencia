package Laboratorio7;

abstract class Canino extends Mamifero {
    private String color;
    private Double tamañoColmillos;

    public Canino() {
    }

     public Canino(String habitat, Double altura, Double largo, Double peso, String nombreCientifico,Double tamañoColmillos, String color) {
        super(habitat, altura, largo, peso, nombreCientifico);
        this.tamañoColmillos = tamañoColmillos;
        this.color = color;
    }

    public Double getTamañoColmillos() {
        return tamañoColmillos;
    }

    public void setTamañoColmillos(Double tamañoColmillos) {
        this.tamañoColmillos = tamañoColmillos;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
    
    
    
    
    
    
}
