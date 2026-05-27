
package Laboratorio7;

public class EjemploMamiferos {
    public static void main(String[] args) {
        
        Mamifero[] mamiferos = new Mamifero[5];
        Mamifero leon = new Leon("Sur Africa",1.80, 3.1, 180.4,"Panthera Leo", 0.82, 80, 56, 114.23);
        Mamifero guepardo = new Guepardo("Sur Africa", 70.0,25.0,90.0,"Acinonyx jubatus",2.5,60);
        Mamifero tigre = new Tigre("Tigre Bengala","India", 110.0,2.5,200.0,"Pantera tigris",9.0,60);
        Mamifero lobo = new Lobo (5,"Mamifero placentero","America del Norte ", 85.0,130.0,60.0,"canis lupus",6.5,"gris y marron");
        Mamifero perro = new Perro(240,"Areas rurales",15.0,20.0,90.0,"canis lupus",2.0,"negro y blanco");
        
        mamiferos[0] = leon;
        mamiferos [1] = guepardo;
        mamiferos [2] = tigre;
        mamiferos [3]= lobo;
        mamiferos [4] = perro;

        for (Mamifero mamifero: mamiferos) {
            String correr = mamifero.correr();
            String domir = mamifero.dormir();
            String comer = mamifero.comer();
            String comunicarse = mamifero.comunicarse();
            
            System.out.println(correr);
            System.out.println(domir);
            System.out.println(comer);
            System.out.println(comunicarse);
            System.out.println();
        }
    }
}
