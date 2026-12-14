/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Alumno39
 */
public class Mensaje {
    private String texto;
    
    public Mensaje() {
    }
    
    public Mensaje(String texto) {
        this.texto = texto;
    }
    
    public Mensaje(String palabra,String palabra2){
    texto=palabra.concat("").concat(palabra2);
      
    }
    public Mensaje(String palabra1,String palabra2,Integer num){
        texto=palabra1+palabra2+num;
    }
    
    
 /*
    
    
    */   

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }
    
}
