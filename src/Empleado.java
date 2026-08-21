public class Empleado {
    private String dni;
    private String nombre;
    private String apellido;
    private double salario;

    public Empleado() {
    }

    public Empleado(String dni, String nombre, String apellido, double salarioMensual) {
        this.dni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
        this.salario = salarioMensual;
    }

    double calcularSalarioAnual() {
        if (salario > 0) {
            return this.salario * 12;
        } else {
            return 0;
        }
    }

    void aumentarSalario(double porcentaje) {
        if (porcentaje > 0) {
            this.salario += (this.salario * porcentaje) / 100;
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Empleado[dni=").append(this.dni)
                .append(", nombre=").append(this.nombre)
                .append(", apellido=").append(this.apellido)
                .append(", salario=").append(this.salario)
                .append("]");
        return sb.toString();
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

}
