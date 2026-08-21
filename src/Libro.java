public class Libro {
    private static int lastIdGenerated = 0;
    private int id;
    private String titulo;
    private String autor;
    private double precio;
    private int cantCopias;

    public Libro (){
        this.generateId();
    };

    public Libro(String titulo, String autor, double precio, int cantCopias) {
        this.generateId();
        this.titulo = titulo;
        this.autor = autor;
        this.precio = precio;
        this.cantCopias = cantCopias;
    }

    public void venderCopias(int numCopias) {
        if(numCopias > cantCopias) {
            System.out.println("La operacion no esta permitida. La cantidad de copias a vender supera la cantidad de copias disponibles");
        } else {
            this.cantCopias = this.cantCopias - numCopias;
        }
    }

    public void reponerStock(int numCopias) {
        this.cantCopias += numCopias;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append("Libro[id=").append(this.id)
                .append(", titulo=").append(this.titulo)
                .append(", autor=").append(this.autor)
                .append(", precio=").append(this.precio)
                .append(", disponibles=").append(this.cantCopias)
                .append("]");

        return sb.toString();
    }

    private void generateId() {
        if(lastIdGenerated == 0) {
            lastIdGenerated = 1;
            this.id = lastIdGenerated;
        } else {
            this.id = ++lastIdGenerated;
        }
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public double getPrecio() {
        return precio;
    }

    public int getCantCopias() {
        return cantCopias;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void setCantCopias(int cantCopias) {
        this.cantCopias = cantCopias;
    }
}
