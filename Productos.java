public class Productos {
  private final int id;
  private String nombre;
  private String categoria;
  private int precio;
  private int vendedor_id;

  public Productos(int id, String nombre, String categoria, int precio, int vendedor_id) {
    this.id = id;
    this.nombre = nombre;
    this.categoria = categoria;
    this.precio = precio;
    this.vendedor_id = vendedor_id;
  }

  public int getId() { return id; }
  public String getNombre() { return nombre; }
  public String getCategoria() { return categoria; }
  public int getPrecio() { return precio; }
  public int getVendedor_id() { return vendedor_id; }

  public void setPrecio(int precio) { this.precio = precio; }
  public void setNombre(String nombre) { this.nombre = nombre; }
  public void setCategoria(String categoria) { this.categoria = categoria; }
  public void setVendedor_id(int vendedor_id) { this.vendedor_id = vendedor_id; }

  @Override
  public String toString() {
    return id + "," + nombre + "," + categoria + "," + precio + "," + vendedor_id;
  }
}