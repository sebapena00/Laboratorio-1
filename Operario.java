import java.util.Date;

public class Operario extends Empleado {

    private static final double VALOR_HORA = 120.0;

    private String area;
    private String puesto;
    private int horasTrabajadas;

    public Operario(int legajo, String apellido, String nombre, Date fechaNacimiento,
                     String telefono, String direccion, String mail,
                     String area, String puesto, int horasTrabajadas) {
        super(legajo, apellido, nombre, fechaNacimiento, telefono, direccion, mail);
        this.area = area;
        this.puesto = puesto;
        this.horasTrabajadas = horasTrabajadas;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getPuesto() {
        return puesto;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public int getHorasTrabajadas() {
        return horasTrabajadas;
    }

    public void setHorasTrabajadas(int horasTrabajadas) {
        this.horasTrabajadas = horasTrabajadas;
    }

    public double getValorHora() {
        return VALOR_HORA;
    }

    @Override
    public double calcularSueldoBruto() {
        return horasTrabajadas * VALOR_HORA;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nTipo de empleado: Operario" +
                "\nArea: " + area +
                "\nPuesto: " + puesto +
                "\nHoras trabajadas: " + horasTrabajadas +
                "\nValor hora: $" + VALOR_HORA;
    }
}
