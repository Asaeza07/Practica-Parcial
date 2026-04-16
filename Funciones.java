import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class Funciones {

    private final Path archivoPedidos = Path.of("Pedidos.csv");
    private final Path archivoProductos = Path.of("Productos.csv");
    private final Path archivoVendedores = Path.of("Vendedores.csv");
    private final Path archivoClientes = Path.of("Clientes.csv");

    private List<Pedidos> pedidos = new ArrayList<>();
    private List<Productos> productos = new ArrayList<>();
    private List<Vendedores> vendedores = new ArrayList<>();
    private List<Clientes> clientes = new ArrayList<>();

    public void cargarTodo() throws IOException {
        pedidos = leerPedidos();
        productos = leerProductos();
        vendedores = leerVendedores();
        clientes = leerClientes();
    }

    private List<Pedidos> leerPedidos() throws IOException {
        List<Pedidos> lista = new ArrayList<>();
        List<String> lineas = Files.readAllLines(archivoPedidos);

        for (int i = 1; i < lineas.size(); i++) {
            String[] p = lineas.get(i).split(",");
            lista.add(new Pedidos(
                    Integer.parseInt(p[0]),
                    Integer.parseInt(p[1]),
                    Integer.parseInt(p[2]),
                    Integer.parseInt(p[3]),
                    p[4]
            ));
        }
        return lista;
    }

    private List<Productos> leerProductos() throws IOException {
        List<Productos> lista = new ArrayList<>();
        List<String> lineas = Files.readAllLines(archivoProductos);

        for (int i = 1; i < lineas.size(); i++) {
            String[] p = lineas.get(i).split(",");
            lista.add(new Productos(
                    Integer.parseInt(p[0]),
                    p[1],
                    p[2],
                    Integer.parseInt(p[3]),
                    Integer.parseInt(p[4])
            ));
        }
        return lista;
    }

    private List<Vendedores> leerVendedores() throws IOException {
        List<Vendedores> lista = new ArrayList<>();
        List<String> lineas = Files.readAllLines(archivoVendedores);

        for (int i = 1; i < lineas.size(); i++) {
            String[] p = lineas.get(i).split(",");
            lista.add(new Vendedores(
                    Integer.parseInt(p[0]),
                    p[1],
                    p[2]
            ));
        }
        return lista;
    }

    private List<Clientes> leerClientes() throws IOException {
        List<Clientes> lista = new ArrayList<>();
        List<String> lineas = Files.readAllLines(archivoClientes);

        for (int i = 1; i < lineas.size(); i++) {
            String[] p = lineas.get(i).split(",");
            lista.add(new Clientes(
                    Integer.parseInt(p[0]),
                    p[1],
                    p[2]
            ));
        }
        return lista;
    }

    // 🔥 1. Productos más vendidos
    public Map<String, Double> totalPedidosPorProducto() throws IOException {
        cargarTodo();
        Map<String, Double> mapa = new HashMap<>();

        for (Pedidos p : pedidos) {
            for (Productos prod : productos) {
                if (prod.getId() == p.getProducto_id()) {
                    String nombre = prod.getNombre();
                    mapa.put(nombre, mapa.getOrDefault(nombre, 0.0) + p.getCantidad());
                }
            }
        }
        return mapa;
    }

    // 🔥 2. Ventas por ciudad
    public Map<String, Double> ventasPorCiudad() throws IOException {
        cargarTodo();
        Map<String, Double> mapa = new HashMap<>();

        for (Pedidos p : pedidos) {
            for (Productos prod : productos) {
                if (prod.getId() == p.getProducto_id()) {
                    for (Clientes c : clientes) {
                        if (c.getId() == p.getId_cliente()) {
                            double total = p.getCantidad() * prod.getPrecio();
                            String ciudad = c.getCiudad();
                            mapa.put(ciudad, mapa.getOrDefault(ciudad, 0.0) + total);
                        }
                    }
                }
            }
        }
        return mapa;
    }

    // 🔥 3. Ventas por vendedor
    public Map<String, Double> ventasPorVendedor() throws IOException {
        cargarTodo();
        Map<String, Double> mapa = new HashMap<>();

        for (Pedidos p : pedidos) {
            for (Productos prod : productos) {
                if (prod.getId() == p.getProducto_id()) {
                    for (Vendedores v : vendedores) {
                        if (v.getId() == prod.getVendedor_id()) {
                            double total = p.getCantidad() * prod.getPrecio();
                            String nombre = v.getNombre();
                            mapa.put(nombre, mapa.getOrDefault(nombre, 0.0) + total);
                        }
                    }
                }
            }
        }
        return mapa;
    }
}