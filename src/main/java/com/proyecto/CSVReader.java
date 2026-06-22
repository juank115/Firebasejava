package com.proyecto;

import com.opencsv.CSVParserBuilder;
import com.opencsv.CSVReaderBuilder;
import com.opencsv.exceptions.CsvValidationException;

import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class CSVReader {

    private static final int MAX_FIELD_LENGTH = 200;
    private static final int EXPECTED_COLUMNS = 5; // nombre,apellido,email,telefono,ciudad

    /**
     * Lee el CSV y devuelve lista de Registro validados.
     * Fila 0 = encabezado (se salta). Filas inválidas se reportan y se omiten.
     */
    public List<Registro> leer(String rutaArchivo) throws IOException {
        List<Registro> registros = new ArrayList<>();

        com.opencsv.CSVParser parser = new CSVParserBuilder()
                .withSeparator(',')
                .withIgnoreQuotations(false)
                .build();

        try (com.opencsv.CSVReader reader = new CSVReaderBuilder(
                new FileReader(rutaArchivo, StandardCharsets.UTF_8))
                .withCSVParser(parser)
                .build()) {

            String[] fila;
            int numFila = 0;

            while (true) {
                try {
                    fila = reader.readNext();
                } catch (CsvValidationException e) {
                    numFila++;
                    System.out.printf("  [SKIP] Fila %d: CSV malformado — %s%n", numFila, e.getMessage());
                    continue;
                }
                if (fila == null) break;
                numFila++;

                // Saltar encabezado
                if (numFila == 1) continue;

                // Validar columnas
                if (fila.length != EXPECTED_COLUMNS) {
                    System.out.printf("  [SKIP] Fila %d: se esperaban %d columnas, hay %d%n",
                            numFila, EXPECTED_COLUMNS, fila.length);
                    continue;
                }

                // Limpiar y validar cada campo
                String nombre   = sanitizar(fila[0]);
                String apellido = sanitizar(fila[1]);
                String email    = sanitizar(fila[2]);
                String telefono = sanitizar(fila[3]);
                String ciudad   = sanitizar(fila[4]);

                if (nombre.isEmpty() || apellido.isEmpty() || email.isEmpty()) {
                    System.out.printf("  [SKIP] Fila %d: nombre, apellido o email vacío%n", numFila);
                    continue;
                }

                if (!email.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
                    System.out.printf("  [SKIP] Fila %d: email inválido '%s'%n", numFila, email);
                    continue;
                }

                registros.add(new Registro(nombre, apellido, email, telefono, ciudad));
            }
        }

        return registros;
    }

    /** Elimina caracteres de control, recorta espacios, trunca si supera MAX_FIELD_LENGTH. */
    private String sanitizar(String valor) {
        if (valor == null) return "";
        // Eliminar caracteres de control (ASCII 0-31 excepto tab/newline ya manejados por el parser)
        String limpio = valor.replaceAll("[\\p{Cntrl}]", "").trim();
        if (limpio.length() > MAX_FIELD_LENGTH) {
            limpio = limpio.substring(0, MAX_FIELD_LENGTH);
        }
        return limpio;
    }
}
