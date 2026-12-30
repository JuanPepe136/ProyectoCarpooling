package epn.edu.ec;

public class RutaEstudiante extends Ruta {
    public RutaEstudiante(Vehiculo vehiculo, String horaSalida, double tarifa) {
        super(vehiculo, horaSalida, tarifa);
    }

    @Override
    public double calcularSubtotal(int cantidad) {
        if (cantidad <= 0) return 0.0;
        double subtotal = getTarifa() * cantidad;
        return subtotal * (1.0 - DESCUENTO_ESTUDIANTE);
    }

    @Override
    public String toString() {
        return "[ESTUDIANTE -10%] " + super.toString();
    }
}