public class Pedidos {
  private final int id;
  private int id_cliente;
  private int producto_id;
  private int cantidad;
  private String fecha;

  public Pedidos(int id, int id_cliente, int producto_id, int cantidad, String fecha) {
    this.id = id;
    this.id_cliente = id_cliente;
    this.producto_id = producto_id;
    this.cantidad = cantidad;
    this.fecha = fecha;
  }

  public int getId() { return id; }
  public int getId_cliente() { return id_cliente; }
  public int getProducto_id() { return producto_id; }
  public int getCantidad() { return cantidad; }
  public String getFecha() { return fecha; }

  public void setId_cliente(int id_cliente) { this.id_cliente = id_cliente; }
  public void setProducto_id(int producto_id) { this.producto_id = producto_id; }
  public void setCantidad(int cantidad) { this.cantidad = cantidad; }
  public void setFecha(String fecha) { this.fecha = fecha; }

  @Override
  public String toString() {
    return id + "," + id_cliente + "," + producto_id + "," + cantidad + "," + fecha;
  }
}