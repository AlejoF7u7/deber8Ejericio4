public class Revista extends MaterialBiblioteca {
    private int numeroEdicion;
    private String mesPublicacion;
    private boolean esEspecializada;

    public Revista(String codigo, String titulo, String autor, int anioPublicacion, int numeroEdicion, String mesPublicacion, boolean esEspecializada) {
        super(codigo, titulo, autor, anioPublicacion);
        setNumeroEdicion(numeroEdicion);
        setMesPublicacion(mesPublicacion);
        this.esEspecializada = esEspecializada;
    }

    public void setNumeroEdicion(int numeroEdicion) {
        if (numeroEdicion <= 0) throw new IllegalArgumentException("Número de edición inválido.");
        this.numeroEdicion = numeroEdicion;
    }

    public void setMesPublicacion(String mesPublicacion) {
        if (mesPublicacion == null || mesPublicacion.isEmpty()) throw new IllegalArgumentException("Mes requerido.");
        this.mesPublicacion = mesPublicacion;
    }

    @Override
    public double calcularMultaPorRetraso(int diasRetraso) {
        if (diasRetraso < 0) throw new IllegalArgumentException("Días inválidos.");
        return esEspecializada ? diasRetraso * 2.00 : diasRetraso * 0.75;
    }

    @Override
    public int calcularTiempoMaximoPrestamo() {
        return esEspecializada ? 5 : 7;
    }
}