public class Automovil extends Vehiculo implements Pasajeros {
    String tipoCombustible;

    public Automovil(String Marca, String Modelo, int Año, String tipoCombustible) {
        this.Marca = Marca;
        this.Modelo = Modelo;
        this.Año = Año;
        this.tipoCombustible = tipoCombustible;
    }

    @Override
    public void mover() {
        System.out.println("El automovil se desplaza en la carreretera");
    }

    @Override
    public void recogerPasajeros() {
        System.out.println("El automovil recoge pasajeros");
    }

    @Override
    public void dejarPasajeros() {
        System.out.println("El automovil deja pasajeros");
    }
}
