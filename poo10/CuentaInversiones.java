
package poo10;

public class CuentaInversiones extends cuenta{
    private double ganancia;

    public CuentaInversiones() {
    }

    public CuentaInversiones(double ganancia) {
        this.ganancia = ganancia;
    }

    public CuentaInversiones(double ganancia, String cliente, String numeroCuenta, double saldo) {
        super(cliente, numeroCuenta, saldo);
        this.ganancia = ganancia;
    }

    public double getGanancia() {
        return ganancia;
    }

    public void setGanancia(double ganancia) {
        this.ganancia = ganancia;
    }
    @Override
     public void depositar(double cantidad){
    cantidad+=cantidad*(ganancia/100);
    super.depositar(cantidad);
}
     public void Retirar(double cantidad){
    super.retirar(cantidad);
    
     }

    @Override
    public String toString() {
        return "inversiones" +super.toString()+ "ganancia=" + ganancia;
    }
     
}
