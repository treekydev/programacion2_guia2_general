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

        // Ejercicio 2. Modelar cuenta bancaria con credito y deposito
        CuentaBancaria cuenta1 = new CuentaBancaria(1, "Superville", 15000);

        // Operacion de credito de 2500
        try {
            cuenta1.credito(2500);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        double debito1 = 1500;
        double debito2 = 30000;
        double nuevoDisponible = cuenta1.debito(debito1);

        try {
            System.out.println("Se realizo un retiro en la cuenta de $" + debito1 + " - Nuevo saldo disponible $" + nuevoDisponible);
            cuenta1.debito(debito2);
            System.out.println("Se realizo un retiro en la cuenta de $" + debito2 + " - Nuevo saldo disponible $" + nuevoDisponible);
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }

        System.out.println(cuenta1);

        Libro libro1 = new Libro("El Quijote", "Miguel de Cervantes", 500, 10);
        Libro libro2 = new Libro("Cien años de soledad", "Gabriel Garcia Marquez", 700, 5);

        System.out.println(libro1);
        System.out.println(libro2);

        libro1.venderCopias(3);
        System.out.println(libro1);
        libro2.venderCopias(8);
        libro2.reponerStock(5);
        System.out.println(libro2);
    }
}