import java.util.ArrayList;

public class Biblioteca {
    private ArrayList<MaterialBiblioteca> catalogo;
    private String nombre;

    public Biblioteca(String nombre) {
        if (nombre == null || nombre.isEmpty()) throw new IllegalArgumentException("Nombre biblioteca vacío.");
        this.nombre = nombre;
        this.catalogo = new ArrayList<>();
    }

    public static void validarCodigo(String codigo) throws CodigoInvalidoException {
        if (codigo == null) throw new CodigoInvalidoException("Código nulo.");

        boolean formatoValido = codigo.startsWith("LIB-") ||
                codigo.startsWith("REV-") ||
                codigo.startsWith("DVD-");

        if (!formatoValido) {
            throw new CodigoInvalidoException("Formato inválido. Debe iniciar con LIB-, REV- o DVD-");
        }
    }

    public static String generarCodigoAleatorio(String tipo) {
        int num = (int)(Math.random() * 899) + 100;
        return tipo + "-" + num;
    }

    public void agregarMaterial(MaterialBiblioteca m) throws CodigoInvalidoException {
        if (m == null) throw new NullPointerException("Material nulo.");

        validarCodigo(m.getCodigo());

        this.catalogo.add(m);
    }

    public MaterialBiblioteca buscarMaterial(String codigo) {
        for (MaterialBiblioteca m : catalogo) {
            if (m.getCodigo().equals(codigo)) {
                return m;
            }
        }
        throw new MaterialNoEncontradoException("Material " + codigo + " no existe.");
    }

    public void prestarMaterial(String codigo) {
        MaterialBiblioteca m = buscarMaterial(codigo); // Si falla lanza excepción

        if (m.isEstaPrestado()) {
            throw new MaterialNoDisponibleException("El material " + codigo + " ya está prestado.");
        }

        m.prestar();
    }

    public double devolverMaterial(String codigo, int diasRetraso) {
        MaterialBiblioteca m = buscarMaterial(codigo);
        m.devolver();
        return m.calcularMultaPorRetraso(diasRetraso);
    }

    public void listarMaterialesDisponibles() {
        System.out.println("Materiales Disponibles:");
        for (MaterialBiblioteca m : catalogo) {
            if (!m.isEstaPrestado()) {
                System.out.println(m);
            }
        }
    }

    public void ordenarPorAnio() {
        int n = catalogo.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {

                if (catalogo.get(j).getAnioPublicacion() > catalogo.get(j + 1).getAnioPublicacion()) {
                    MaterialBiblioteca temp = catalogo.get(j);
                    catalogo.set(j, catalogo.get(j + 1));
                    catalogo.set(j + 1, temp);
                }
            }
        }
    }

    public void mostrarCatalogoCompleto() {
        for(MaterialBiblioteca m : catalogo) {
            System.out.println(m);
        }
    }
}