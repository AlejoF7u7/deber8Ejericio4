public class Libro extends MaterialBiblioteca {
    private int numPaginas;
    private String editorial;
    private boolean esDigital;

    public Libro(String codigo, String titulo, String autor, int anioPublicacion, int numPaginas, String editorial, boolean esDigital) {
        super(codigo, titulo, autor, anioPublicacion);
        setNumPaginas(numPaginas);
        setEditorial(editorial);
        this.esDigital = esDigital;
    }

    public void setNumPaginas(int numPaginas) {
        if (numPaginas <= 0) throw new IllegalArgumentException("Páginas deben ser mayor a 0.");
        this.numPaginas = numPaginas;
    }

    public void setEditorial(String editorial) {
        if (editorial == null || editorial.trim().isEmpty()) throw new IllegalArgumentException("Editorial requerida.");
        this.editorial = editorial;
    }

    @Override
    public double calcularMultaPorRetraso(int diasRetraso) {
        if (diasRetraso < 0) throw new IllegalArgumentException("Días de retraso inválidos.");
        return esDigital ? diasRetraso * 0.50 : diasRetraso * 1.00;
    }

    @Override
    public int calcularTiempoMaximoPrestamo() {
        return esDigital ? 7 : 15;
    }
}