/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package poo10;

/**
 *
 * @author Alumno40
 */
public class Poo10 {


    public static void main(String[] args) {
        cuenta c1= new cuenta("Ramiro", "2222",100);
        c1.depositar(100);
        c1.retirar(500);
        System.out.println("El saldo de la cuenta es:" + c1.getSaldo());
        CuentaInversiones c2= new CuentaInversiones(3,"patricia", "12345",500);
        c2.depositar(100);
        System.out.println("el saldo de la cuenta es: "+ c2.getSaldo());
        nomina c3= new nomina(3, "Patricia", "11111", 1000);
        c3.depositar(100);
        c3.retirar(100);
        System.out.println("El saldo de la cuenta es: "+ c3.getSaldo());
    }
    
}
