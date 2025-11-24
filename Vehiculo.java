public abstract class Vehiculo{

    String Marca;
    String Modelo;
    int Año;

    public void encenderVehiculo() {
        System.out.println("El vehiculo esta encendido");
    }

    public void apagarVehiculo(){
        System.out.println("El vehiculo esta apagado");
    }

    public abstract void mover();
    
}
