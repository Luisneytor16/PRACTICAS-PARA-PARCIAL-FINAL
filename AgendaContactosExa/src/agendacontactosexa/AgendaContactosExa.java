/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package agendacontactosexa;

import agendacontactosexa.frmAgendaContactos;
/**
 *
 * @author luisd
 */
public class AgendaContactosExa {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        // 1️⃣ Esto le dice a Java:
    // "Ejecuta este bloque de código en el Hilo de Eventos de Swing (EDT)"
    // El EDT es el hilo especial que se encarga de dibujar y manejar
    // todos los elementos gráficos (botones, cajas de texto, etc.).
    javax.swing.SwingUtilities.invokeLater(() -> {

        // 2️⃣ Crear una instancia (objeto) de nuestro formulario
        // Aquí se ejecuta el constructor de frmAgendaContactos
        frmAgendaContactos p = new frmAgendaContactos();

        //3️⃣ Mostrar la ventana en pantalla
        // Si no ponemos esto, la ventana no aparece
        p.setVisible(true);

        // 4️⃣ Indicar que cuando cerremos la ventana
        // el programa debe terminar completamente
        p.setDefaultCloseOperation(javax.swing.JFrame.EXIT_ON_CLOSE);
    });

    }
    
}
