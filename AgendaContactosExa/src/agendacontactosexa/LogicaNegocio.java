/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package agendacontactosexa;
import java.util.ArrayList;
/**
 *
 * @author luisd
 */
public class LogicaNegocio {
    
    // Lista que almacenará todos los contactos
    private ArrayList<Persona> listaContactos = new ArrayList<>();

    // Método para agregar un contacto
    public void agregarContacto(Persona p) {
        listaContactos.add(p); // Añade el objeto Persona a la lista
    }

    // Método para obtener la lista completa
    public ArrayList<Persona> getContactos() {
        return listaContactos;
    }

    // Método para buscar un contacto por cédula
    public Persona buscarPorCedula(int cedula) {
        for (Persona p : listaContactos) {
            if (p.getCedula() == cedula) {
                return p; // Si lo encuentra, lo devuelve
            }
        }
        return null; // Si no lo encuentra, devuelve null
    }

    // Método para modificar un contacto existente
    public boolean modificarContacto(int cedula, Persona nuevo) {
        for (int i = 0; i < listaContactos.size(); i++) {
            if (listaContactos.get(i).getCedula() == cedula) {
                listaContactos.set(i, nuevo); // Reemplaza el contacto
                return true;
            }
        }
        return false; // Si no lo encuentra
    }
}
