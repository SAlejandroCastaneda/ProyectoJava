/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Alumno39
 */
public class Principal {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      
        Mensaje mensaje1= new  Mensaje();
        Mensaje mensaje2= new  Mensaje("Hola");
        Mensaje mensaje3= new  Mensaje("Hola ","Diego");
        Mensaje mensaje4= new  Mensaje("Hola ","Diego " ,20);
        System.out.println("Mensaje1"+mensaje1.getTexto());
        System.out.println("Mensaje2"+mensaje2.getTexto());
        System.out.println("Mensaje3"+mensaje3.getTexto());
        System.out.println("Mensaje4"+mensaje4.getTexto());
         
    }
    
}
