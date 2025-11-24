public abstract class MaterialBiblioteca {
    private String codigo;
    private String titulo;
    private String autor;
    private int anioPublicacion;
    private boolean estaPrestado;

    public MaterialBiblioteca(String codigo, String titulo, String autor, int anioPublicacion) {
        setCodigo(codigo);
        setTitulo(titulo);
        setAutor(autor);
        setAnioPublicacion(anioPublicacion);
        this.estaPrestado = false;
    }

    public void setCodigo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("El código no puede estar vacío.");
        }
        this.codigo = codigo;
    }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("El título no puede estar vacío.");
        }
        this.titulo = titulo;
    }

    public void setAutor(String autor) {
        if (autor == null || autor.trim().isEmpty()) {
            throw new IllegalArgumentException("El autor no puede estar vacío.");
        }
        this.autor = autor;
    }

    public void setAnioPublicacion(int anioPublicacion) {
        if (anioPublicacion < 1000 || anioPublicacion > 2025) {
            throw new IllegalArgumentException("El año debe estar entre 1000 y 2025.");
        }
        this.anioPublicacion = anioPublicacion;
    }


    public void prestar() {
        this.estaPrestado = true;
    }

    public void devolver() {
        this.estaPrestado = false;
    }

    public boolean isEstaPrestado() {
        return estaPrestado;
    }

    public String getCodigo() { return codigo; }
    public String getTitulo() { return titulo; }
    public int getAnioPublicacion() { return anioPublicacion; }

    public abstract double calcularMultaPorRetraso(int diasRetraso);
    public abstract int calcularTiempoMaximoPrestamo();

    @Override
    public String toString() {
        String estado = estaPrestado ? "[PRESTADO]" : "[DISPONIBLE]";
        return codigo + " | " + titulo + " (" + anioPublicacion + ") " + estado;
    }
}