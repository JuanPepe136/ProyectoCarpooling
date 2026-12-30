package epn.edu.ec;

public class RutaNormal extends Ruta {
    public RutaNormal(Vehiculo vehiculo, String horaSalida, double tarifa) {
        super(vehiculo, horaSalida, tarifa);
    }

    @Override
    public double calcularSubtotal(int cantidad) {
        if (cantidad <= 0) return 0.0;
        return getTarifa() * cantidad;
    }

    @Override
    public String toString() {
        return "[NORMAL] " + super.toString();
    }
}