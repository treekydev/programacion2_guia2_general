public class CuentaBancaria {
    private int identificador;
    private String nombre;
    private double balance;

    public CuentaBancaria() {};

    public CuentaBancaria(int identificador, String nombre, double balanceInicial) {
        this.identificador = identificador;
        this.nombre = nombre;
        this.balance = balanceInicial;
    }

    public double credito(double deposito) {
        if(deposito < 0) {
            throw new IllegalArgumentException("El deposito debe ser mayor a 0");
        } else {
            this.balance = this.balance + deposito;
        }
        return this.balance;
    }

    public double debito(double monto) {
        if(monto > this.balance) {
            throw new IllegalStateException("El saldo es insuficiente para la operacion realizada");
        } else {
            this.balance = this.balance - monto;
        }
        return this.balance;
    }

    public int getIdentificador() {
        return identificador;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getBalance() {
        return balance;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append("N Cuenta: ").append(this.getIdentificador())
                .append(" - Nombre: ").append(this.getNombre())
                .append(" - Saldo: ").append(this.getBalance());

        return sb.toString();
    }
}
