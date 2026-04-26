public class Empleado extends Persona{

    private double salarioBase;
    private TipoEmpleado tipoEmpleado;
    private double incentivos;

    public Empleado(String nombre, String dni, int edad, double salarioBase, TipoEmpleado tipoEmpleado, double incentivos) {
        super(nombre, dni, edad);
        this.salarioBase = salarioBase;
        this.tipoEmpleado = tipoEmpleado;
        this.incentivos = incentivos;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }

    public TipoEmpleado getTipoEmpleado() {
        return tipoEmpleado;
    }

    public void setTipoEmpleado(TipoEmpleado tipoEmpleado) {
        this.tipoEmpleado = tipoEmpleado;
    }

    public double getIncentivos() {
        return incentivos;
    }

    public void setIncentivos(double incentivos) {
        this.incentivos = incentivos;
    }

    @Override
    String mostrarDatos(String nombre, String Dni, int edad) {
        return "\nEl nombre del empleado es: " + nombre +
                "\n El DNI del empleado es: " + Dni +
                "\n La edad del empleado es: " + edad +
                "\n El tipo de empleado es: " + tipoEmpleado +
                "\n El salario base del empleado es: " + salarioBase +
                "\n Los incentivos del empleado son: " + incentivos;

    }
}
