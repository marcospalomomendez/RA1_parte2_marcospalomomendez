package RA.Exportaciones;

import RA.Cuenta;
import RA.Movimiento;

import java.io.*;
import java.time.format.DateTimeFormatter;
import java.util.List;

/*
 * Clase para exportar los movimientos de una cuenta bancaria a CSV.
 * Incluye encabezado con información del propietario, columnas de datos
 * y totales al final del archivo.
 */
public class ExportarCSV {
    private static final String DIRECTORIO = "exportaciones/RA";
    private static final String SEPARADOR = ";";

    /*
     * Exporta los movimientos de la cuenta a un archivo CSV.
     * Devuelve true si la exportación fue exitosa, false en caso contrario.
     */
    public static boolean exportar(Cuenta cuenta, String nombreArchivo) {
        if (cuenta == null || cuenta.getMovimientos() == null) return false;

        // Crear directorio si no existe
        File dir = new File(DIRECTORIO);
        if (!dir.exists()) dir.mkdirs();

        // Crear nombre de archivo con fecha
        String ruta = DIRECTORIO + File.separator + nombreArchivo + "_" +
                java.time.LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd")) + ".csv";

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ruta))) {

            // Encabezado con información del propietario
            bw.write("# " + escaparCSV(cuenta.getPropietario().getNombre() + " " +
                    cuenta.getPropietario().getApellidos()) + " - MOVIMIENTOS DE CUENTA");
            bw.newLine();

            // Encabezado de columnas
            bw.write("Fecha" + SEPARADOR + "Tipo" + SEPARADOR + "Concepto" + SEPARADOR+ "Cantidad");
            bw.newLine();

            List<Movimiento> movimientos = cuenta.getMovimientos();
            for (Movimiento m : movimientos) {
                // Escribir cada movimiento
                String fecha = "";
                if (m.getFecha() != null) fecha = m.getFecha().toString();
                bw.write(
                        escaparCSV(fecha) + SEPARADOR +
                                escaparCSV(m.getTipo().toUpperCase()) + SEPARADOR + escaparCSV(m.getConcepto()) + SEPARADOR +
                                String.format("%.2f", m.getCantidad()).replace(",", ".")
                );
                bw.newLine();

            }

            System.out.println("CSV exportado correctamente: " + ruta.replace("\\","/") + " al salir podrás verlo");
            return true;

        } catch (IOException e) {
            System.out.println("Error exportando CSV: " + e.getMessage());
            return false;
        }
    }

    /*
     * Escapa cadenas para CSV. Si la cadena contiene punto y coma, comillas
     * o saltos de línea, se encierra entre comillas y se duplican las comillas internas.
     */
    private static String escaparCSV(String texto) {
        if (texto == null) return "";
        if (texto.contains(SEPARADOR) || texto.contains("\"") || texto.contains("\n") || texto.contains("\r")) {
            return "\"" + texto.replace("\"", "\"\"") + "\"";
        }
        return texto;
    }
}
