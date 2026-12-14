/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo10;

/**
 *
 * @author Alumno40
 */
public class nomina extends cuenta {
    private double comision;

    public nomina() {
    }

    public nomina(double comision) {
        this.comision = comision;
    }

    public nomina(double comision, String cliente, String numeroCuenta, double saldo) {
        super(cliente, numeroCuenta, saldo);
        this.comision = comision;
    }

    public double getComision() {
        return comision;
    }

    public void setComision(double comision) {
        this.comision = comision;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    @Override
    public String toString() {
        return "nomina"+super.toString() + "comision:" + comision;
    }
    
}


