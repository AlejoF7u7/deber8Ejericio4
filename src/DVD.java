public class DVD extends MaterialBiblioteca {
    private int duracionMinutos;
    private String genero;
    private boolean tieneSubtitulos;

    public DVD(String codigo, String titulo, String autor, int anioPublicacion, int duracionMinutos, String genero) {
        super(codigo, titulo, autor, anioPublicacion);
        setDuracionMinutos(duracionMinutos);
        setGenero(genero);
        this.tieneSubtitulos = true; // Valor por defecto
    }

    public void setDuracionMinutos(int duracionMinutos) {
        if (duracionMinutos <= 0) throw new IllegalArgumentException("Duración inválida.");
        this.duracionMinutos = duracionMinutos;
    }

    public void setGenero(String genero) {
        if (genero == null || genero.isEmpty()) throw new IllegalArgumentException("Género requerido.");
        this.genero = genero;
    }

    @Override
    public double calcularMultaPorRetraso(int diasRetraso) {
        if (diasRetraso < 0) throw new IllegalArgumentException("Días inválidos.");
        return diasRetraso * 1.50;
    }

    @Override
    public int calcularTiempoMaximoPrestamo() {
        return 3; // Siempre 3 días
    }

    public double calcularMultaPorRetraso(int diasRetraso, boolean esEstreno) {
        double multaBase = calcularMultaPorRetraso(diasRetraso);
        return esEstreno ? multaBase * 2 : multaBase;
    }
}