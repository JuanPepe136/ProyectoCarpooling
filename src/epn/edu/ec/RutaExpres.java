package epn.edu.ec;

public class RutaExpres extends Ruta {
    private double recargoExpres;

    public RutaExpres(Vehiculo vehiculo, String horaSalida, double tarifa, double recargoExpres) {
        super(vehiculo, horaSalida, tarifa);
        this.recargoExpres = (recargoExpres > 0) ? recargoExpres : 0.50;
    }

    public boolean setRecargoExpres(double recargoExpres) {
        if (recargoExpres > 0) {
            this.recargoExpres = recargoExpres;
            return true;
        }
        return false;
    }

    public double getRecargoExpres() {
        return recargoExpres;
    }

    @Override
    public double calcularSubtotal(int cantidad) {
        if (cantidad <= 0) return 0.0;
        return (getTarifa() + recargoExpres) * cantidad;
    }

    @Override
    public String toString() {
        return "[EXPRÉS +$" + recargoExpres + "] " + super.toString();
    }
}