/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package agendacontactosexa;

/**
 *
 * @author luisd
 */
public class Persona {
    
    private String nombre, apellidos, direccion, fechaNacimiento;
    public int cedula, telefono;
    
    //Metodo
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    
    public String getNombre(){
        return this.nombre;
    }
    
    public void setApellidos(String apellidos){
        this.apellidos = apellidos;
    }
    
    public String getApellidos(){
        return this.apellidos;
    }
    
    public void setDireccion(String direccion){
        this.direccion = direccion;
    }
    
    public String getDireccion(){
        return this.direccion;
    }
    
    public void setCedula(int cedula){
        this.cedula = cedula;
    }
    
    public int getCedula(){
        return this.cedula;
    }
    
     
    public void setTelefono(int telefono){
        this.telefono = telefono;
    }
    
    public int getTelefono(){
        return this.telefono;
    }
    
     
    public void setFechaNacimiento(String fechaNacimiento){
        this.fechaNacimiento = fechaNacimiento;
    }
    
    public String getFechaNacimiento(){
        return this.fechaNacimiento;
    }
   
}
