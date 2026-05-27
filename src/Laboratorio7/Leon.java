package Laboratorio7;


public class Leon extends Felino {

    private int numeroManada;
    private Double potenciaRugido;

    public Leon() {
    }

    public Leon(String habitat, Double altura, Double largo, Double peso, String nombreCientifico, Double tamañoGarras, int velocidad,int numeroManada, Double potenciaRugido) {
        super(habitat, altura, largo, peso, nombreCientifico, tamañoGarras, velocidad);
        this.numeroManada = numeroManada;
        this.potenciaRugido = potenciaRugido;
    }
    
    

    @Override
    String comer() {
       String m ="El León caza junto a su grupo de " + numeroManada + " individuos en las llanuras africanas";
       return m;
    }

    @Override
    String dormir() {
        String m = "El León duerme 8 horas diarias en " + getHabitat();
        return m;
        }

    @Override   
    String correr() {
       String m = "El León con un tamaño de garras de " +getTamañoGarras() +", corre a una velocidad de " + getVelocidad()+ ", teniendo un peso de "+getPeso()+", altura de "+ getAltura()+" y un largo de "+getLargo();
       return m;
    }

    @Override
    String comunicarse() {
       String m = "El "+getNombreCientifico()+ " mas conocido como León, se comunica con el rugido a una potencia de  " + potenciaRugido;
       return m; 
    }

    public int getNumeroManada() {
        return numeroManada;
    }

    public void setNumeroManada(int numeroManada) {
        this.numeroManada = numeroManada;
    }

    public Double getPotenciaRugido() {
        return potenciaRugido;
    }

    public void setPotenciaRugido(Double potenciaRugido) {
        this.potenciaRugido = potenciaRugido;
    }
    
}
