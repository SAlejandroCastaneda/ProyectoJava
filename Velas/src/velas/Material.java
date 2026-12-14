package velas;

public class Material {
    private String tipoCera;   
    private double costoCera, costoPabilo, costoVaso, costoEsencia;
    private double cantidadCera, cantidadPabilo, cantidadVasos, cantidadEsencia;

    public Material() {
    }

    public Material(String tipoCera, double costoCera, double costoPabilo, double costoVaso, double costoEsencia, double cantidadCera, double cantidadPabilo, double cantidadVasos, double cantidadEsencia) {
        this.tipoCera = tipoCera;
        this.costoCera = costoCera;
        this.costoPabilo = costoPabilo;
        this.costoVaso = costoVaso;
        this.costoEsencia = costoEsencia;
        this.cantidadCera = cantidadCera;
        this.cantidadPabilo = cantidadPabilo;
        this.cantidadVasos = cantidadVasos;
        this.cantidadEsencia = cantidadEsencia;
    }

    public double costoBaseVela(double ceraQueUsaLaVela, double esenciaQueUsaLaVela, boolean llevaVaso) {
        double totalCera = (costoCera / cantidadCera) * ceraQueUsaLaVela;
        double totalEsencia = (costoEsencia / cantidadEsencia) * esenciaQueUsaLaVela;
        double totalPabilo = costoPabilo / cantidadPabilo;
      
        double totalVaso = llevaVaso ? (costoVaso / cantidadVasos) : 0.0;
        
        return totalCera + totalEsencia + totalPabilo + totalVaso;
    }
    public String getTipoCera() { return tipoCera; }
    public void setTipoCera(String tipoCera) { this.tipoCera = tipoCera; }

    public double getCostoCera() { return costoCera; }
    public void setCostoCera(double costoCera) { this.costoCera = costoCera; }

    public double getCostoPabilo() { return costoPabilo; }
    public void setCostoPabilo(double costoPabilo) { this.costoPabilo = costoPabilo; }

    public double getCostoVaso() { return costoVaso; }
    public void setCostoVaso(double costoVaso) { this.costoVaso = costoVaso; }

    public double getCostoEsencia() { return costoEsencia; }
    public void setCostoEsencia(double costoEsencia) { this.costoEsencia = costoEsencia; }

    public double getCantidadCera() { return cantidadCera; }
    public void setCantidadCera(double cantidadCera) { this.cantidadCera = cantidadCera; }

    public double getCantidadPabilo() { return cantidadPabilo; }
    public void setCantidadPabilo(double cantidadPabilo) { this.cantidadPabilo = cantidadPabilo; }

    public double getCantidadVasos() { return cantidadVasos; }
    public void setCantidadVasos(double cantidadVasos) { this.cantidadVasos = cantidadVasos; }

    public double getCantidadEsencia() { return cantidadEsencia; }
    public void setCantidadEsencia(double cantidadEsencia) { this.cantidadEsencia = cantidadEsencia; }
}