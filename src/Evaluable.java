
// Tiene sentido que sea de una interface porque tiene que heredar atributos de varias clases (Persona y Empleado)

public interface Evaluable {

    public default double calcularSalarioFinal(double salarioBase, double incentivos, int edad) {

        double salarioFinal = salarioBase + incentivos;

        if (edad >= 50) {

            salarioFinal *= 1.1;

        }


        return salarioFinal;

    }



}
