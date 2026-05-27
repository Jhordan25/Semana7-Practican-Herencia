
package Laboratorio7;


abstract class Mamifero {
    private String habitat;
    private Double altura;
    private Double largo;
    private Double peso;
    private String nombreCientifico;

    public Mamifero() {
    }

    public Mamifero(String habitat, Double altura, Double largo, Double peso, String nombreCientifico) {
        this.habitat = habitat;
        this.altura = altura;
        this.largo = largo;
        this.peso = peso;
        this.nombreCientifico = nombreCientifico;
    }

    public String getHabitat() {
        return habitat;
    }

    public void setHabitat(String habitat) {
        this.habitat = habitat;
    }

    public Double getAltura() {
        return altura;
    }

    public void setAltura(Double altura) {
        this.altura = altura;
    }

    public Double getLargo() {
        return largo;
    }

    public void setLargo(Double largo) {
        this.largo = largo;
    }

    public Double getPeso() {
        return peso;
    }

    public void setPeso(Double peso) {
        this.peso = peso;
    }

    public String getNombreCientifico() {
        return nombreCientifico;
    }

    public void setNombreCientifico(String nombreCientifico) {
        this.nombreCientifico = nombreCientifico;
    }
    
    //Métodos abstractos
    abstract String comer();
    abstract String dormir();
    abstract String correr();
    abstract String comunicarse();
    
    
    
}
