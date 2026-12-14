package velas;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double costoPabilo = 60.0; double cantidadPabilo = 50.0;
        double costoVaso = 150.0; double cantidadVasos = 12.0;
        double costoEsencia = 60.0; double cantidadEsencia = 50.0;
        double miGananciaDeseada = 1.7;
        
        String nombreVela = "";
        double gCeraPorVela = 0; 
        double mlEsenciaPorVela = 0;
        String tipoCera = "Mezcla Soya + Malasia"; 
        double costoCera = 0; 
        double cantidadCera = 1000.0; 

        double precioKiloSoya = 115.0;   
        double precioKiloMalasia = 80.0; 
        
        double precioGramoSoya = precioKiloSoya / 1000.0;
        double precioGramoMalasia = precioKiloMalasia / 1000.0;

        System.out.println("=== CATÁLOGO DE PRODUCCIÓN (RECETAS CON COSTO INDIVIDUAL) ===");
        System.out.println("1. Vela de Vaso");
        System.out.println("2. Vela de Cruz");
        System.out.println("3. Vela de Ángel");
        System.out.println("4. Vela de Peonia");
        System.out.println("5. Vela de buho");
        System.out.print("Selecciona el modelo a fabricar: ");
        int opcionModelo = teclado.nextInt();
        double gSoya = 0;
        double gMalasia = 0;
        
        switch(opcionModelo) {
            case 1:
                nombreVela = "Vela de Vaso";
                tipoCera = "Cera de Soya coco"; 
                gSoya = 202.0;  
                gMalasia = 6.0; 
                mlEsenciaPorVela = 20.0;
                break;          
            case 2:
                nombreVela = "Vela de Cruz";
                gSoya = 14.0;    
                gMalasia = 58.0; 
                mlEsenciaPorVela = 7.0;
                break;
            case 3:
                nombreVela = "Vela de Ángel";
                gSoya = 10.0;    
                gMalasia = 39.0; 
                mlEsenciaPorVela = 5.0;
                break;
            case 4:
                nombreVela = "Vela de Peonia";
                gSoya = 6;    
                gMalasia = 24.0; 
                mlEsenciaPorVela = 3.0;
                break;
            case 5:
                nombreVela = "Vela de buho";
                gSoya = 23.0;    
                gMalasia = 92.0; 
                mlEsenciaPorVela = 11.0;
                break;
            default:
                System.out.println("¡Error! Modelo no existente. El programa se cerrará.");
                return;
        }

        gCeraPorVela = gSoya + gMalasia; 
        double costoCeraDeEstaVela = (gSoya * precioGramoSoya) + (gMalasia * precioGramoMalasia);
        costoCera = (costoCeraDeEstaVela / gCeraPorVela) * 1000.0;
        Material misInsumos = new Material(tipoCera, costoCera, costoPabilo, costoVaso, costoEsencia, 
                                           cantidadCera, cantidadPabilo, cantidadVasos, cantidadEsencia);

        Producto miProducto = new Producto(nombreVela, miGananciaDeseada, misInsumos);

        System.out.print("¿Cuántas piezas de [" + miProducto.getNombre() + "] vas a fabricar?: ");
        int pedidoVelas = teclado.nextInt();
        double totalSoyaLote = gSoya * pedidoVelas;
        double totalMalasiaLote = gMalasia * pedidoVelas;
            
        double envolturaCostoUnitario = 0;
        System.out.println("¿Lleva envoltura?");
        System.out.println("1. Si");
        System.out.println("2. No");
        int envoltura = teclado.nextInt();
        switch(envoltura){
            case 1:
                System.out.print("¿Cual es el costo por pieza?: ");
                envolturaCostoUnitario = teclado.nextDouble();
                break; 
            case 2:
                envolturaCostoUnitario = 0;
                break;
        }

        System.out.println("\n=================================");
        System.out.println("RESUMEN DE PRODUCCIÓN: " + miProducto.getNombre().toUpperCase());
        System.out.println("=================================");
        System.out.printf("RECETA POR UNIDAD : Soya: %.2fg | Malasia: %.2fg\n", gSoya, gMalasia);
        System.out.println("---------------------------------");
        System.out.printf("TOTAL SOYA PARA EL LOTE   : %.2f g (%.3f kg)\n", totalSoyaLote, totalSoyaLote / 1000.0);
        System.out.printf("TOTAL MALASIA PARA EL LOTE: %.2f g (%.3f kg)\n", totalMalasiaLote, totalMalasiaLote / 1000.0);
        System.out.println("=================================");
        miProducto.calcularMaterialesNecesarios(pedidoVelas, gCeraPorVela, mlEsenciaPorVela);
        boolean llevaVaso = (opcionModelo == 1);
        double costoDeUna = miProducto.costoVela(gCeraPorVela, mlEsenciaPorVela, envolturaCostoUnitario, llevaVaso);
        double gananciaLimpia = miProducto.CalcularGanacia(gCeraPorVela, mlEsenciaPorVela, envolturaCostoUnitario, llevaVaso);
        double precioVentaSugerido = costoDeUna + gananciaLimpia;
        double costoTodasLasVelas = precioVentaSugerido * pedidoVelas;
        System.out.println("\n--- Análisis Financiero por Unidad ---");
        System.out.printf("Costo de producción por pieza: $%.2f\n", costoDeUna);
        System.out.printf("Ganancia neta por pieza: $%.2f\n", gananciaLimpia);
        System.out.printf("Precio sugerido de venta: $%.2f\n", precioVentaSugerido);
        System.out.printf("Venta total estimada del lote: $%.2f\n", costoTodasLasVelas);
        System.out.println("=================================");
    }
}