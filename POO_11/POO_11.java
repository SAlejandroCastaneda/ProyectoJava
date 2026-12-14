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
public class POO_11 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
     Operacion op = new Operacion();
     ArrayList<Integer> numeros = new ArrayList<>();
        for (int i = 1; i <=5; i++) {
            numeros.add(i);
        }
        System.out.println(op.sumar(numeros));
    }
    
}
