public class Main {
    public static void main(String[] args) {

        // Ejercicio 1. Modelar clase Empleado
        Empleado empleado1 = new Empleado("23456345", "Carlos", "Gutierrez", 25000);
        Empleado empleado2 = new Empleado("34234123", "Ana", "Sanchez", 27500);

        System.out.println(empleado1);
        System.out.println(empleado2);

        empleado1.aumentarSalario(15);

        StringBuilder sb = new StringBuilder();
        sb.append("El salario anual de ").append(empleado1.getNombre())
                .append(" es de $").append(empleado1.calcularSalarioAnual());
        System.out.println(sb);
    }
}