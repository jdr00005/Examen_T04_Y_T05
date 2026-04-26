import java.util.Locale;
import java.util.Scanner;

public class RegistroEmpleados {

    Persona[] p = new Persona[100];
    int contador = 0;

    public RegistroEmpleados(Persona[] p, int contador) {
        this.p = p;
        this.contador = contador;
    }

    public Persona[] getP() {
        return p;
    }

    public int getContador() {
        return contador;
    }


    public void altaEmpleado() throws IllegalArgumentException{

        Scanner scan = new Scanner(System.in);
        String nombre = "";
        int edad = 0;
        String dni = "";
        TipoEmpleado tipoEmpleado = null;
        double salarioBase = 0.0;
        double incentivos = 0.0;
        int boton = 0;


        if (contador >= 100) {

            System.out.println("Lo sentimos. El tamaño máximo es de 100 empleados.");
            return;

        }

        try {

            System.out.println("Indica el nombre del empleado: ");
            nombre = scan.nextLine();


        } catch (IllegalArgumentException e) {

            System.out.println("El nombre no debe quedar vacío.");

        }

        try {

            System.out.println("Indica la edad del empelado: ");
            edad = scan.nextInt();
            scan.nextInt();

        } catch (IllegalArgumentException e) {

            System.out.println("El número debe ser mayor a 0.");

        }

        try {

            System.out.println("Indica el DNI del empleado: ");
            dni = scan.nextLine();

        } catch (IllegalArgumentException e) {

            System.out.println("El DNI no debe quedar vacío.");

        }

        for (int i = 0; i < contador; i++) {



        }

        try {

            System.out.println("Ingresa el tipo de empleado: (1) Administrativo, (2) Tecnico y (3) Directivo");
            boton = scan.nextInt();
            scan.nextLine();

        } catch (IllegalArgumentException e) {

            System.out.println("Debes ingresar un número entre el 1 y el 3.");

        }

        switch (boton) {

            case 1 -> tipoEmpleado = TipoEmpleado.ADMINISTRATIVO;
            case 2 -> tipoEmpleado = TipoEmpleado.TECNICO;
            case 3 -> tipoEmpleado = TipoEmpleado.DIRECTIVO;
            default -> tipoEmpleado = null;

        }

        try {

            System.out.println("Indica el salario base del empleado: ");
            salarioBase = scan.nextDouble();
            scan.nextLine();

        } catch (IllegalArgumentException e) {

            System.out.println("El salario debe ser mayor que cero.");

        }

        try {

            System.out.println("Indica los incentivos del empleado: ");
            incentivos = scan.nextDouble();
            scan.nextLine();

        } catch (IllegalArgumentException e) {

            System.out.println("Los incentivos deben ser mayor que cero.");

        }

        Empleado empleado = new Empleado(nombre, dni, edad, salarioBase, tipoEmpleado,incentivos);
        p[contador] = empleado;
        contador++;

        System.out.println("El empleado ha sido registrada con éxito.");





    }

    public void eliminarEmpleado () {

        Scanner scan = new Scanner(System.in);

        System.out.println("Escribe el nombre del empleado del que deseas eliminar el registro:");
        String dniEliminar = scan.nextLine().toLowerCase(Locale.ROOT);

        for (int i = 0; i < contador; i++) {

            if (p[contador].getDni().toLowerCase(Locale.ROOT).equals(dniEliminar)){

                for (int j = 0; j < contador - 1; j++) {

                    p[j] = p[j + 1];

                }
                contador--;
                p[contador] = null;
                return;

            }

        }

    }




}
