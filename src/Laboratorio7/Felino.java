package Laboratorio7;

abstract class Felino extends Mamifero {
    private Double tamañoGarras;
    private int velocidad;

    public Felino() {
    }

    public Felino(String habitat, Double altura, Double largo, Double peso, String nombreCientifico,Double tamañoGarras, int velocidad) {
        super(habitat, altura, largo, peso, nombreCientifico);
        this.tamañoGarras = tamañoGarras;
        this.velocidad = velocidad;
    }
    
    
        

    public int getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(int velocidad) {
        this.velocidad = velocidad;
    }

    public Double getTamañoGarras() {
        return tamañoGarras;
    }

    public void setTamañoGarras(Double tamañoGarras) {
        this.tamañoGarras = tamañoGarras;
    }
    
    
    
}
