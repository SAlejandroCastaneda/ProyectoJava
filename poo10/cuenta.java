
package poo10;
public class cuenta {
    private String cliente, numeroCuenta;
    double saldo;
    public cuenta() {
    }
    public cuenta(String cliente, String numeroCuenta, double saldo) {
        this.cliente = cliente;
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
    }
    public String getCliente() {
        return cliente;
    }
    public void setCliente(String cliente) {
        this.cliente = cliente;
    }
    public String getNumeroCuenta() {
        return numeroCuenta;
    }
    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }
    public double getSaldo() {
        return saldo;
    }
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
    @Override
    public String toString() {
        return "cuenta{" + "cliente=" + cliente + ", numeroCuenta=" + numeroCuenta + ", saldo=" + saldo + '}';
    }
    public void retirar( double cantidad){
    if(cantidad<= saldo) {
saldo-=cantidad;
        }}
    public void depositar(double cantidad){
    if(cantidad>0){
        saldo+=cantidad;
    }
    }
}
