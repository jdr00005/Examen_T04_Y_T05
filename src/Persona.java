abstract class Persona {

    private String nombre;
    private String Dni;
    private int edad;

    public Persona(String nombre, String dni, int edad) {
        this.nombre = nombre;
        this.Dni = dni;
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDni() {
        return Dni;
    }

    public int getEdad() {
        return edad;
    }


    abstract String mostrarDatos(String nombre, String Dni, int edad);


}
