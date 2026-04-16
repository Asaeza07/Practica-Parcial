public class Vendedores {
  private final int id;
  private String nombre;
  private String ciudad;

  public Vendedores(int id, String nombre, String ciudad) {
    this.id = id;
    this.nombre = nombre;
    this.ciudad = ciudad;
  }

  public int getId() { return id; }
  public String getNombre() { return nombre; }
  public String getCiudad() { return ciudad; }

  public void setNombre(String nombre) { this.nombre = nombre; }
  public void setCiudad(String ciudad) { this.ciudad = ciudad; }

  @Override
  public String toString() {
    return id + "," + nombre + "," + ciudad;
  }
}