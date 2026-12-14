package velas;

public class Producto {
    
    private String nombre; 
    private double gananciaEstimada;
    private Material material; // COMPOSICIÓN: El producto está hecho de material

    public Producto(String nombre, double gananciaEstimada, Material material) {
        this.nombre = nombre;
        this.gananciaEstimada = gananciaEstimada;
        this.material = material; // Recibe los insumos listos para usar
    }

    public String getNombre() {
        return this.nombre;
    }

    public double getGananciaEstimada() {
        return gananciaEstimada;
    }

    public void setGananciaEstimada(double gananciaEstimada) {
        this.gananciaEstimada = gananciaEstimada;
    }

        public double costoVela(double ceraQueUsaLaVela, double esenciaQueUsaLaVela, double envolturaCosto, boolean llevaVaso) {
        double costoMateriales = material.costoBaseVela(ceraQueUsaLaVela, esenciaQueUsaLaVela, llevaVaso);
        return costoMateriales + envolturaCosto;
    }


   public double CalcularGanacia(double ceraQueUsaLaVela, double esenciaQueUsaLaVela, double envolturaCosto, boolean llevaVaso){
        double costoFabricacion = costoVela(ceraQueUsaLaVela, esenciaQueUsaLaVela, envolturaCosto, llevaVaso);
        return costoFabricacion * (gananciaEstimada - 1.0); 
    }

    public void calcularMaterialesNecesarios(int cantidadVelasAProducir, double ceraQueUsaLaVela, double esenciaQueUsaLaVela) {
        double ceraTotal = ceraQueUsaLaVela * cantidadVelasAProducir;
        double esenciaTotal = esenciaQueUsaLaVela * cantidadVelasAProducir;
        
        System.out.println("--- Planificación de Compra ---");
        System.out.println("Para producir " + cantidadVelasAProducir + " velas necesitas:");
        System.out.println("Cera: " + ceraTotal + " gramos");
        System.out.println("Esencia: " + esenciaTotal + " ml");
        System.out.println("Pabilos: " + cantidadVelasAProducir + " piezas");
    }
}