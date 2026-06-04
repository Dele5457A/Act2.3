public class Empleado {

    protected String nombre;
    protected String departamento;
    protected int numeroEmpleado;

    private static int contadorEmpleados = 0;

    public Empleado(String nombre, String departamento) {

        this.nombre = nombre;
        this.departamento = departamento;

        contadorEmpleados++;

        numeroEmpleado = contadorEmpleados;
    }

    public double calcularSalario() {
        return 0.0;
    }

    public void mostrarInformacion() {

        System.out.println("Numero de empleado: " + numeroEmpleado);
        System.out.println("Nombre: " + nombre);
        System.out.println("Departamento: " + departamento);
    }

    @Override
    public String toString() {

        return "[" + numeroEmpleado + "] "
                + nombre
                + " | "
                + departamento
                + " | $"
                + calcularSalario();
    }
}