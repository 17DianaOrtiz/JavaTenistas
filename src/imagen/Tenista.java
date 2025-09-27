/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package imagen;


public class Tenista {
    
    public int codigo;
    public String nombre;
    public int edad;
    public String equipo;
    public String habilidad;

    public Tenista(int codigo, String nombre, int edad, String equipo, String habilidad) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.edad = edad;
        this.equipo = equipo;
        this.habilidad = habilidad;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public String getEquipo() {
        return equipo;
    }

    public String getHabilidad() {
        return habilidad;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public void setEquipo(String equipo) {
        this.equipo = equipo;
    }

    public void setHabilidad(String habilidad) {
        this.habilidad = habilidad;
    }
    
    
    
    public String saludar(){
       return "Hola, soy " +nombre+ " y tengo " +edad+ " años ";
               
    }
    
    public boolean esMayorDeEdad(){
        return edad >=18;
    }
    
    public void descansar(){
        System.out.println(nombre + " Esta descansando para el proximo partido");
    }
    public void perderpartido(){
        System.out.println(nombre + " Perdio este partido");
    }
    public void ganarpartido(){
        System.out.println(nombre + " Gano este partido");
    }

  public void DatosDelJugador(){
      System.out.println("Codigo del jugador "+codigo+ "\n"
              + "Nombre del jugador "+nombre+ "\n"
               + "Edad del jugador "+edad+ "\n"+
               "Nombre del equipo al que pertenece "+equipo+ "\n"+
              "Habilidad del jugador "+habilidad);
  }
         

    
            
    
}
