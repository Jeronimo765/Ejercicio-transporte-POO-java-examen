public class Camion extends Vehiculo implements Carga {
    String traccion;

    public Camion(String Marca, String Modelo, int Año, String traccion) {
        this.Marca = Marca;
        this.Modelo = Modelo;
        this.Año = Año;
        this.traccion = traccion;
    }

    @Override
    public void mover() {
        System.out.println("La camioneta se mueve con fuerza ");
    }

    @Override
    public void cargaMercancia() {
        System.out.println("El camion carga mercancia");
    }

    @Override
    public void descargarMercancia() {
        System.out.println("El camion descarga mercancia ");
    }
}
