/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package poo_11;

import java.util.ArrayList;

/**
 *
 * @author Alumno39
 */
public class Operacion {
   
    
    public int sumar(int n1,int n2){

        return        n1+n2;
    }
    public String sumar(String cad1,String cad2){
        
        return cad1+cad2;
    }
    public Integer sumar( ArrayList <Integer>numeros){
     int suma=0;
             for(Integer numero:numeros){
                 suma+=numero;
             }
             return suma;
    }      
}
