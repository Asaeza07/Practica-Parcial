import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        funciones gestor = new funciones();
            try (Scanner sc = new Scanner(System.in)) {
                    int opcion;
                    int e = 0;
                    do {
                        mostrarMenu();
                        System.out.print("Seleccione una opcion: ");
                        opcion = sc.nextInt();
                        sc.nextLine();
                        switch (opcion) {
                            case 1: {
                                Map<String, Double> productos_mas_vendidos = gestor.totalPedidosPorProducto();
                                for (Map.Entry<String, Double> entry : productos_mas_vendidos.entrySet()) {
                                    String nombreProducto = entry.getKey();
                                    double totalVentas = entry.getValue();
                                    System.out.println("Nombre del Producto: " + nombreProducto + " | Total de Ventas: " + totalVentas);
                                }
                                break;
                            }
                            case 2: {
                                String nombrevendedor = "";
                                Map<String, Double> mejor_vendedor = gestor.vendedor_mayor_fac();
                                Map<String, Double> idxId = new HashMap<>(); 
                                idxId.put("id_vendedor", 0.0);
                                for (Map.Entry<String, Double> entry : mejor_vendedor.entrySet()) { 
                                    nombrevendedor = entry.getKey();          
                                    double totalVentas = entry.getValue();
                                    if (idxId.get("id_vendedor") < totalVentas) {
                                        idxId.put("id_vendedor", totalVentas);
                                        nombrevendedor = entry.getKey();
                                    }
                                }
                                System.out.println("El vendedor con mayor facturación es: " + nombrevendedor + " con un total de ventas de: " + idxId.get("id_vendedor")); 
                                break;
                            }
                            case 3:{
                                Map<String, Double> ventas_por_ciudad = gestor.ventas_totales_por_ciudad_cliente();
                                for (Map.Entry<String, Double> entry : ventas_por_ciudad.entrySet()) {
                                    String nombreCiudad = entry.getKey();
                                    double totalVentas = entry.getValue();
                                    System.out.println("Nombre del ciudad: " + nombreCiudad + " | Total de Ventas: " + totalVentas);
                                }
                                break;
                            }
                            case 4: {
                                break;
                            }
                            case 5:{
                                break;
                            }
                            case 6:
                                System.out.println("Saliendo del programa");
                                break;
                            default: 
                                System.out.println("Opción inválida.");
                        }
                        System.out.println();
                    } while (opcion != 6);
                }
            }
            static void mostrarMenu() {
                System.out.println("\n╔════════════════════════════════════╗");
                System.out.println("║    SISTEMA DE GESTIÓN DE CLIENTES  ║");
                System.out.println("╠════════════════════════════════════╣");
                System.out.println("║  1. productos mas vendidos       ║");
                System.out.println("║  2. vendedor con mayor facturacion ║");
                System.out.println("║  3. vedas x ciudad de clientes     ║");
                System.out.println("║  4. buscar productos x cat ord x pr║");
                System.out.println("║  5. reportes de ventas x vendedor  ║");
                System.out.println("║  6. Salir                          ║");
                System.out.println("╚════════════════════════════════════╝");  

    }
}