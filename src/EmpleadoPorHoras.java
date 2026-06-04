public class EmpleadoPorHoras extends Empleado {

    private int horasTrabajadas;
    private double tarifaPorHora;

    public EmpleadoPorHoras(String nombre,
                            String departamento,
                            int horasTrabajadas,
                            double tarifaPorHora) {

        super(nombre, departamento);

        this.horasTrabajadas = horasTrabajadas;
        this.tarifaPorHora = tarifaPorHora;
    }

    @Override
    public double calcularSalario() {

        return horasTrabajadas * tarifaPorHora;
    }

    public int obtenerHorasTrabajadas() {

        return horasTrabajadas;
    }

    @Override
    public String toString() {

        return "[Empleado Por Horas] "
                + nombre
                + " | "
                + departamento
                + " | Salario: "
                + calcularSalario();
    }
}