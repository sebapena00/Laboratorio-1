import java.util.Date;

public class Marketing extends Empleado {

    private static final double SUELDO_FIJO = 50000.0;

    private String horario;

    public Marketing(int legajo, String apellido, String nombre, Date fechaNacimiento,
                      String telefono, String direccion, String mail,
                      String horario) {
        super(legajo, apellido, nombre, fechaNacimiento, telefono, direccion, mail);
        this.horario = horario;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public double getSueldoFijo() {
        return SUELDO_FIJO;
    }

    @Override
    public double calcularSueldoBruto() {
        return SUELDO_FIJO;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nTipo de empleado: Marketing" +
                "\nHorario: " + horario +
                "\nSueldo fijo: $" + SUELDO_FIJO;
    }
}
