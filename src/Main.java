// Archivo: Main.java
public class Main {
    public static void main(String[] args) {
        System.out.println("--- PRUEBAS DE EXCEPCIONES ---");

        // Probar año inválido
        try {
            Libro libroMalo = new Libro("LIB-001", "Viejo", "Nadie", 900, 100, "X", false);
        } catch (IllegalArgumentException e) {
            System.out.println("Error capturado: " + e.getMessage());
        }

        Biblioteca biblio = new Biblioteca("Biblioteca Nacional");

        // Probar código inválido
        try {
            // Código que no empieza con LIB, REV o DVD
            Libro libroError = new Libro("XXX-123", "Error", "Yo", 2020, 100, "A", true);
            biblio.agregarMaterial(libroError);
        } catch (CodigoInvalidoException e) {
            System.out.println("Error capturado: " + e.getMessage());
        }

        System.out.println("\nGESTIÓN BIBLIOTECA ");

        try {

            // Libros
            biblio.agregarMaterial(new Libro("LIB-101", "Java para Todos", "Deitel", 2020, 500, "Pearson", true));
            biblio.agregarMaterial(new Libro("LIB-102", "Don Quijote", "Cervantes", 1605, 1000, "Alfaguara", false));

            // Revistas
            biblio.agregarMaterial(new Revista("REV-201", "National Geographic", "NatGeo", 2023, 150, "Enero", false));
            biblio.agregarMaterial(new Revista("REV-202", "IEEE Software", "IEEE", 2024, 50, "Marzo", true)); // Especializada

            // DVDs
            biblio.agregarMaterial(new DVD("DVD-301", "Inception", "Nolan", 2010, 148, "Ciencia Ficción"));
            biblio.agregarMaterial(new DVD("DVD-302", "El Padrino", "Coppola", 1972, 175, "Drama"));


            biblio.agregarMaterial(new Libro("LIB-103", "Clean Code", "Robert Martin", 2008, 400, "Prentice", true));
            biblio.agregarMaterial(new DVD("DVD-303", "Matrix", "Wachowski", 1999, 136, "Acción"));

            System.out.println("Catálogo inicial desordenado:");
            biblio.mostrarCatalogoCompleto();

            // Realizar préstamos exitosos
            System.out.println("\nRealizando préstamos");
            biblio.prestarMaterial("LIB-101");
            biblio.prestarMaterial("REV-202");
            biblio.prestarMaterial("DVD-301");

            // Probar préstamo de material ya prestado (MaterialNoDisponibleException)
            try {
                System.out.println("Intentando prestar LIB-101 de nuevo");
                biblio.prestarMaterial("LIB-101");
            } catch (MaterialNoDisponibleException e) {
                System.out.println("Error esperado: " + e.getMessage());
            }

            // Probar buscar inexistente (MaterialNoEncontradoException)
            try {
                biblio.buscarMaterial("LIB-999");
            } catch (MaterialNoEncontradoException e) {
                System.out.println("Error esperado: " + e.getMessage());
            }

            // evolver materiales y calcular multas
            System.out.println("\nDevolviendo materiales con retraso");
            double multa1 = biblio.devolverMaterial("LIB-101", 3); // Digital: 3 * 0.50 = 1.50
            System.out.println("Multa LIB-101 (3 días retraso): $" + multa1);

            double multa2 = biblio.devolverMaterial("REV-202", 2); // Especializada: 2 * 2.00 = 4.00
            System.out.println("Multa REV-202 (2 días retraso): $" + multa2);

            // Ordenar por año con buble sort
            System.out.println("\n Catálogo Ordenado por Año ");
            biblio.ordenarPorAnio();
            biblio.mostrarCatalogoCompleto();

        } catch (Exception e) {
            System.out.println("Error general: " + e.getMessage());
        }
    }
}