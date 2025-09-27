/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package imagen;


public class main {

  
    public static void main(String[] args) {
       
        Tenista tenista = new Tenista(1, "Diana", 32 , "Colombia", "Veloz");
        
        tenista.DatosDelJugador();
        
        String saludo =  tenista.saludar();
        System.out.println(saludo);
        
       boolean mayor = tenista.esMayorDeEdad();
        System.out.println("¿El jugador es mayor de edad? " +mayor);
        
       tenista.descansar();
       tenista.ganarpartido();
       tenista.perderpartido();
      
        
        
        
    }
    
}
