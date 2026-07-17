import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class Main {

    public static void main(String[] args) throws Exception {

        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());

        ArrayList<Empleado> empleados = new ArrayList<>();

        empleados.add(new Operario(1, "Gomez", "Juan", formato.parse("15/03/1990"),
                "1122334455", "Av. Siempre Viva 123", "jgomez@meg.com",
                "Produccion", "Operador de maquina", 160));

        empleados.add(new Operario(2, "Diaz", "Laura", formato.parse("22/07/1988"),
                "1155667788", "Calle Falsa 456", "ldiaz@meg.com",
                "Deposito", "Encargado de stock", 176));

        empleados.add(new Marketing(11, "Fernandez", "Ana", formato.parse("10/01/1995"),
                "1133445566", "Belgrano 789", "afernandez@meg.com",
                "7:00 a 15:00"));

        empleados.add(new Marketing(12, "Lopez", "Martin", formato.parse("05/11/1993"),
                "1199887766", "San Martin 321", "mlopez@meg.com",
                "13:00 a 21:00"));

        empleados.add(new Vendedor(21, "Rodriguez", "Carla", formato.parse("30/06/1992"),
                "1166778899", "Mitre 654", "crodriguez@meg.com",
                "Presencial", 850000));

        empleados.add(new Vendedor(22, "Perez", "Diego", formato.parse("18/09/1991"),
                "1177889900", "Rivadavia 987", "dperez@meg.com",
                "Web", 620000));

        empleados.add(new Vendedor(23, "Suarez", "Marina", formato.parse("02/02/1994"),
                "1188990011", "Sarmiento 159", "msuarez@meg.com",
                "Telefonico", 430000));

        for (Empleado empleado : empleados) {
            mostrarLiquidacion(empleado);
        }
    }

    private static void mostrarLiquidacion(Empleado empleado) {
        System.out.println("==================================================");
        System.out.println(empleado.toString());
        System.out.printf("%nSueldo Bruto:     $%.2f%n", empleado.calcularSueldoBruto());
        System.out.printf("Descuentos (19%%): $%.2f%n", empleado.calcularDescuentos());
        System.out.printf("SUELDO NETO:      $%.2f%n", empleado.calcularSueldoNeto());
        System.out.println("==================================================");
    }
}
