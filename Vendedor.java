import java.util.Date;

public class Vendedor extends Empleado {

    private static final double SUELDO_BASE = 30000.0;
    private static final double COMISION = 0.002;

    private String medioVenta;
    private double totalVentasMes;

    public Vendedor(int legajo, String apellido, String nombre, Date fechaNacimiento,
                     String telefono, String direccion, String mail,
                     String medioVenta, double totalVentasMes) {
        super(legajo, apellido, nombre, fechaNacimiento, telefono, direccion, mail);
        this.medioVenta = medioVenta;
        this.totalVentasMes = totalVentasMes;
    }

    public String getMedioVenta() {
        return medioVenta;
    }

    public void setMedioVenta(String medioVenta) {
        this.medioVenta = medioVenta;
    }

    public double getTotalVentasMes() {
        return totalVentasMes;
    }

    public void setTotalVentasMes(double totalVentasMes) {
        this.totalVentasMes = totalVentasMes;
    }

    public double getSueldoBase() {
        return SUELDO_BASE;
    }

    public double getComision() {
        return COMISION;
    }

    @Override
    public double calcularSueldoBruto() {
        return SUELDO_BASE + (totalVentasMes * COMISION);
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nTipo de empleado: Vendedor" +
                "\nMedio de venta: " + medioVenta +
                "\nTotal ventas del mes: $" + totalVentasMes +
                "\nSueldo base: $" + SUELDO_BASE;
    }
}
