import java.util.ArrayList;

public class Principal {
    public static void main(String[] args) {

        Automovil automovil = new Automovil("Mazda", "3", 2018, "Gasolina");

        automovil.encenderVehiculo();
        automovil.mover();
        automovil.apagarVehiculo();

        automovil.recogerPasajeros();
        automovil.dejarPasajeros();

        System.out.println();

        Camion camion = new Camion("Volvo", "FH", 2020, "4x4");

        camion.encenderVehiculo();
        camion.mover();
        camion.apagarVehiculo();

        camion.cargaMercancia();
        camion.descargarMercancia();

        System.out.println();

        ArrayList<Vehiculo> listaVehiculos = new ArrayList<>();

        listaVehiculos.add(automovil);
        listaVehiculos.add(camion);

        for (Vehiculo v : listaVehiculos){
            v.mover();

            if (v instanceof Pasajeros) {
                ((Pasajeros)v).recogerPasajeros();
                ((Pasajeros)v).dejarPasajeros();
            }

            if ((v instanceof Carga)) {
                ((Carga)v).cargaMercancia();
                ((Carga)v).descargarMercancia();
            }

            System.out.println();
        }
    }
}
