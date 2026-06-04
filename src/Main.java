public class Main {

    public static double calcularNomina(Empleado[] empleados) {

        double totalNomina = 0;

        for (Empleado empleado : empleados) {

            totalNomina =
                    totalNomina + empleado.calcularSalario();
        }

        return totalNomina;
    }

    public static void generarReporte(Empleado[] empleados) {

        System.out.println("REPORTE DE EMPLEADOS");

        for (Empleado empleado : empleados) {

            System.out.println(empleado);

            if (empleado instanceof Docente docente) {

                docente.asignarMateria("Programacion Orientada a Objetos");
            }

            if (empleado instanceof EmpleadoPorHoras empleadoPorHoras) {

                System.out.println(
                        "Horas trabajadas: "
                                + empleadoPorHoras.obtenerHorasTrabajadas());
            }

            
        }

        System.out.println(
                "\nTotal de la nomina mensual: $"
                        + calcularNomina(empleados));
    }

    public static void main(String[] args) {

        EmpleadoFijo empleadoAna =
                new EmpleadoFijo(
                        "Ana",
                        "Tecnologias de la Informacion",
                        15000,
                        2500);

        EmpleadoPorHoras empleadoLuis =
                new EmpleadoPorHoras(
                        "Luis",
                        "Mantenimiento",
                        160,
                        85);

        Docente docenteGarcia =
                new Docente(
                        "Dr. Garcia",
                        4,
                        3500);

        System.out.println("CASOS DE PRUEBA");

        System.out.println(
                empleadoAna.calcularSalario());

        System.out.println(
                empleadoLuis.calcularSalario());

        System.out.println(
                docenteGarcia.calcularSalario());

        Empleado[] empleados = {

                empleadoAna,

                empleadoLuis,

                docenteGarcia,

                new EmpleadoFijo(
                        "Maria",
                        "Administracion",
                        18000,
                        3000),

                new EmpleadoPorHoras(
                        "Pedro",
                        "Soporte Tecnico",
                        120,
                        90),

                new Docente(
                        "Dra. Lopez",
                        2,
                        4000)
        };

        generarReporte(empleados);
    }
}