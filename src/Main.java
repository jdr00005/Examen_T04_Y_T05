import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws IllegalArgumentException{

        Scanner scan = new Scanner(System.in) ;
        int boton = 0;
        Persona[] listadoEmpleado = new Persona[100];
        RegistroEmpleados registroEmpleados = new RegistroEmpleados(listadoEmpleado,0);

        while (boton!=7) {
            System.out.println("-----MENÚ DEL SISTEMA DE EMPLEADOS DE LA EMPRESA-----\n");

            System.out.println("*** Elige una opción ***\n");

            System.out.println("1. Alta de empleado");
            System.out.println("2. Baja de empleado por DNI");
            System.out.println("3. Buscar empleado por DNI");
            System.out.println("4. Mostrar todos los empleadores");
            System.out.println("5. Mostrar solo empleados directivos");
            System.out.println("6. Mostrar estadísticas(salario medio y empleado mejor pagado)");
            System.out.println("7. Salir del programa");

            try {
                boton = scan.nextInt();
                scan.nextLine();
            } catch (InputMismatchException e) {
                throw new IllegalArgumentException("Debes insertar un número.");
            }

            switch (boton) {

                case 1 -> registroEmpleados.altaEmpleado();
                case 2 -> registroEmpleados.eliminarEmpleado();

                default -> System.out.println("Debes insertar un número entre el 1 y el 7");

            }



        }

    }

}
