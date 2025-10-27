package RA.Exportaciones;

import RA.Cuenta;
import RA.Movimiento;

import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

/*
 * Clase para exportar una cuenta bancaria a formato JSON.
 * Incluye información del propietario, movimientos y saldo final.
 */
public class ExportarJSON {
    private static final String DIRECTORIO = "exportaciones/RA";

    /*
     * Exporta la cuenta y sus movimientos a un archivo JSON.
     * Devuelve true si la exportación fue exitosa, false en caso contrario.
     */
    public static boolean exportar(Cuenta cuenta, String nombreArchivo) {
        if (cuenta == null) {
            System.out.println("Error: La cuenta es nula.");
            return false;
        }

        // Crear directorio si no existe
        File dir = new File(DIRECTORIO);
        if (!dir.exists() && !dir.mkdirs()) {
            System.out.println("Error: No se pudo crear el directorio " + DIRECTORIO);
            return false;
        }

        // Ruta final del archivo con fecha
        String ruta = DIRECTORIO + File.separator + nombreArchivo + "_" + java.time.LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd")) + ".json";

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ruta))) {

            // Sección del propietario
            bw.write("{\n");
            bw.write("  \"propietario\": {\n");
            bw.write("    \"nombre\": \"" + escaparJSON(cuenta.getPropietario().getNombre()) + "\",\n");
            bw.write("    \"apellidos\": \"" + escaparJSON(cuenta.getPropietario().getApellidos()) + "\",\n");
            bw.write("    \"email\": \"" + escaparJSON(cuenta.getPropietario().getEmail()) + "\"\n");
            bw.write("  },\n");

            // Sección de movimientos
            bw.write("  \"movimientos\": [\n");
            List<Movimiento> movimientos = cuenta.getMovimientos();
            for (int i = 0; i < movimientos.size(); i++) {
                Movimiento m = movimientos.get(i);
                bw.write("    {\n");
                bw.write("      \"fecha\": \"" + (m.getFecha() != null ? m.getFecha() : "") + "\",\n");
                bw.write("      \"tipo\": \"" + escaparJSON(m.getTipo()) + "\",\n");
                bw.write("      \"concepto\": \"" + escaparJSON(m.getConcepto()) + "\",\n");
                bw.write("      \"cantidad\": " + String.format("%.2f", m.getCantidad()).replace(",", ".") + "\n");
                bw.write("    }");
                // Si no es el último movimiento, agregar una coma para separar los objetos JSON
                if (i < movimientos.size() - 1) {
                    bw.write(",");
                }
                bw.newLine();
            }
            bw.write("  ],\n");

            bw.write("}\n");

            System.out.println("JSON exportado correctamente: " + ruta.replace("\\","/") + " al salir podrás verlo");
            return true;
        } catch (IOException e) {
            System.out.println("Error exportando JSON: " + e.getMessage());
            return false;
        }
    }

    /*
     * Escapa caracteres especiales en cadenas para JSON.
     * Reemplaza \, ", salto de línea y retorno de carro.
     */
    private static String escaparJSON(String texto) {
        if (texto == null) return "";
        return texto.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r");
    }
}
