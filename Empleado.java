import java.util.Date;

public abstract class Empleado {

    protected static final double JUBILACION = 0.11;
    protected static final double PAMI = 0.03;
    protected static final double OBRA_SOCIAL = 0.03;
    protected static final double CUOTA_SINDICAL = 0.02;
    protected static final double TOTAL_DESCUENTOS =
            JUBILACION + PAMI + OBRA_SOCIAL + CUOTA_SINDICAL;

    private int legajo;
    private String apellido;
    private String nombre;
    private Date fechaNacimiento;
    private String telefono;
    private String direccion;
    private String mail;

    public Empleado(int legajo, String apellido, String nombre, Date fechaNacimiento,
                     String telefono, String direccion, String mail) {
        this.legajo = legajo;
        this.apellido = apellido;
        this.nombre = nombre;
        this.fechaNacimiento = fechaNacimiento;
        this.telefono = telefono;
        this.direccion = direccion;
        this.mail = mail;
    }

    public int getLegajo() {
        return legajo;
    }

    public void setLegajo(int legajo) {
        this.legajo = legajo;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Date getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(Date fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public abstract double calcularSueldoBruto();

    public double calcularDescuentos() {
        return calcularSueldoBruto() * TOTAL_DESCUENTOS;
    }

    public double calcularSueldoNeto() {
        return calcularSueldoBruto() - calcularDescuentos();
    }

    @Override
    public String toString() {
        return "Legajo: " + legajo +
                "\nApellido y Nombre: " + apellido + ", " + nombre +
                "\nFecha de nacimiento: " + fechaNacimiento +
                "\nTelefono: " + telefono +
                "\nDireccion: " + direccion +
                "\nMail: " + mail;
    }
}
