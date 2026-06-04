public class Docente extends Empleado {

    private int materiasImpartidas;
    private double pagoPorMateria;

    public Docente(String nombre,
                   int materiasImpartidas,
                   double pagoPorMateria) {

        super(nombre, "Docencia");

        this.materiasImpartidas = materiasImpartidas;
        this.pagoPorMateria = pagoPorMateria;
    }

    public double calcularBonoCatedra() {

        if (materiasImpartidas >= 3) {
            return 1500.0;
        }

        return 0.0;
    }

    @Override
    public double calcularSalario() {

        return (materiasImpartidas * pagoPorMateria)
                + calcularBonoCatedra();
    }

    public void asignarMateria(String nombreMateria) {

        System.out.println(
                nombre + " fue asignado a la materia "
                        + nombreMateria);
    }

    @Override
    public String toString() {

        return "[Docente] "
                + nombre
                + " | Materias: "
                + materiasImpartidas
                + " | Salario: $"
                + calcularSalario();
    }
}