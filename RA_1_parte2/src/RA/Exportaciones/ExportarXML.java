package RA.Exportaciones;

import RA.Cuenta;
import RA.Movimiento;

import java.io.*;
import java.time.format.DateTimeFormatter;

/*
 * Clase para exportar una cuenta bancaria a formato XML.
 * Incluye información del propietario, movimientos y saldo final.
 */
public class ExportarXML {
    private static final String DIRECTORIO = "exportaciones/RA";

    /*
     * Exporta la cuenta y sus movimientos a un archivo XML.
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
        String ruta = DIRECTORIO + File.separator + nombreArchivo + "_" + java.time.LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd")) + ".xml";

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ruta))) {

            // Encabezado XML
            bw.write("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
            bw.write("<cuenta>\n");

            // Información del propietario
            bw.write("  <propietario>\n");
            bw.write("    <nombre>" + escaparXML(cuenta.getPropietario().getNombre()) + "</nombre>\n");
            bw.write("    <apellidos>" + escaparXML(cuenta.getPropietario().getApellidos()) + "</apellidos>\n");
            bw.write("    <email>" + escaparXML(cuenta.getPropietario().getEmail()) + "</email>\n");
            bw.write("  </propietario>\n");

            // Movimientos de la cuenta
            bw.write("  <movimientos>\n");
            DateTimeFormatter df = DateTimeFormatter.ISO_LOCAL_DATE;
            for (Movimiento m : cuenta.getMovimientos()) {
                bw.write("    <movimiento tipo=\"" + escaparXML(m.getTipo()) + "\">\n");
                String fecha = "";
                if (m.getFecha() != null) fecha = df.format(m.getFecha());
                bw.write("      <fecha>" + fecha + "</fecha>\n");
                bw.write("      <concepto>" + m.getConcepto() + "</concepto>\n");
                bw.write("      <cantidad>" + String.format("%.2f", m.getCantidad()).replace(",", ".") + "</cantidad>\n");
                bw.write("    </movimiento>\n");
            }
            bw.write("  </movimientos>\n");
            bw.write("</cuenta>\n");

            System.out.println("XML exportado correctamente: " + ruta.replace("\\","/") + " al salir podrás verlo");
            return true;

        } catch (IOException e) {
            System.out.println("Error exportando XML: " + e.getMessage());
            return false;
        }
    }

    /*
     * Escapa caracteres especiales para XML.
     * Reemplaza &, <, >, " y ' por sus entidades correspondientes.
     */
    private static String escaparXML(String texto) {
        if (texto == null) return "";
        return texto.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&apos;");
    }
}
