package RA;

import RA.Exportaciones.ExportarCSV;
import RA.Exportaciones.ExportarXML;
import RA.Exportaciones.ExportarJSON;
import java.io.*;
import java.time.LocalDate;
import java.util.InputMismatchException;
import java.util.Scanner;

/*
 * Clase principal para la aplicación de banco.
 * Permite ingresar y retirar dinero, consultar saldo, y exportar movimientos a CSV, XML o JSON.
 */
public class Main {
    private static final String RUTA_DAT = "datos/cuenta.dat";

    public static void main(String[] args) {
        // Cargar la cuenta desde archivo o crear nueva
        Cuenta cuenta = cargarCuenta();

        Scanner sc = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {
            // Mostrar menú
            System.out.println("\n--- MENÚ BANCO ---");
            System.out.println("1. Ingresar dinero");
            System.out.println("2. Retirar dinero");
            System.out.println("3. Consultar saldo y movimientos");
            System.out.println("4. Exportar a CSV");
            System.out.println("5. Exportar a XML");
            System.out.println("6. Exportar a JSON");
            System.out.println("7. Salir");
            System.out.print("Seleccione una opción: ");

            int opcion = 0;
            try {
                opcion = sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Error: Debe ingresar un número entero.");
                sc.nextLine(); // limpiar buffer
                continue;
            }
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                    // Ingresar dinero
                    try {
                        System.out.print("Cantidad a ingresar: ");
                        double ingreso = sc.nextDouble();
                        sc.nextLine();
                        if (ingreso <= 0) {
                            System.out.println("Error: La cantidad debe ser positiva.");
                        } else {
                            System.out.print("Concepto del ingreso: ");
                            String concepto = sc.nextLine();
                            if (concepto.equals("") || concepto == null) {
                                System.out.println("Error: El concepto está vacio.");
                            }else{
                                Movimiento mIngreso = new Movimiento(LocalDate.now(), "Ingreso", concepto,ingreso);
                                cuenta.agregarMovimiento(mIngreso);
                                System.out.println("Ingreso realizado.");
                            }
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("Error: Debe ingresar un número válido.");
                        sc.nextLine();
                    }
                    break;

                case 2:
                    // Retirar dinero
                    try {
                        System.out.print("Cantidad a retirar: ");
                        double retirada = sc.nextDouble();
                        sc.nextLine();
                        if (retirada <= 0) {
                            System.out.println("Error: La cantidad debe ser positiva.");
                        } else {
                            double saldo = cuenta.getSaldo();
                            if (retirada < saldo) {
                                System.out.print("Concepto de la retirar: ");
                                String motivo = sc.nextLine();
                                if (motivo.equals("") || motivo == null) {
                                    System.out.println("Error: El concepto está vacio.");
                                }else{
                                    Movimiento mRetirada = new Movimiento(LocalDate.now(), "Retirada", motivo,retirada);
                                    cuenta.agregarMovimiento(mRetirada);
                                    System.out.println("Retirada realizada.");
                                }
                            } else {
                                System.out.println("Saldo insuficiente.");
                            }
                            }
                    } catch (InputMismatchException e) {
                        System.out.println("Error: Debe ingresar un número válido.");
                        sc.nextLine();
                    }
                    break;

                case 3:
                    // Consultar saldo y movimientos
                    System.out.println("Saldo actual: " + cuenta.getSaldo());
                    System.out.println("Movimientos:");
                    if (cuenta.getMovimientos() == null || cuenta.getMovimientos().isEmpty()) {
                        System.out.println("No hay movimientos registrados.");
                    } else {
                        for (Movimiento mov : cuenta.getMovimientos()) {
                            if (mov != null) {
                                String fecha = "Desconocida";
                                if (mov.getFecha() != null) {
                                    fecha = mov.getFecha().toString();
                                }
                                String tipo = "Desconocido";
                                if (mov.getTipo() != null) {
                                    tipo = mov.getTipo();
                                }
                                String concepto = "Desconocido";
                                if (mov.getConcepto() != null) {
                                    concepto = mov.getConcepto();
                                }

                                System.out.println(fecha + " - " + tipo + " - " +concepto + " - " + mov.getCantidad());
                            }
                        }
                    }
                    break;

                case 4:
                    // Exportar a CSV
                    boolean exitoCSV = ExportarCSV.exportar(cuenta, "cuenta");
                    if (!exitoCSV) {
                        System.out.println("No se pudo exportar a CSV.");
                    }
                    break;

                case 5:
                    // Exportar a XML
                    boolean exitoXML = ExportarXML.exportar(cuenta, "cuenta");
                    if (!exitoXML) {
                        System.out.println("No se pudo exportar a XML.");
                    }
                    break;

                case 6:
                    // Exportar a JSON
                    boolean exitoJSON = ExportarJSON.exportar(cuenta, "cuenta");
                    if (!exitoJSON){
                        System.out.println("No se pudo exportar a JSON.");
                    }
                    break;

                case 7:
                    // Guardar cuenta y salir
                    guardarCuenta(cuenta);
                    salir = true;
                    System.out.println("Datos guardados. Saliendo.");
                    break;

                default:
                    System.out.println("Opción incorrecta. Por favor, ingrese un número del 1 al 7.");
            }
        }

        sc.close();
    }

    // Carga la cuenta desde archivo o solicita datos para crear una nueva
    private static Cuenta cargarCuenta() {
        File carpeta = new File("datos");
        if (!carpeta.exists() && !carpeta.mkdirs()) {
            System.out.println("Error: No se pudo crear la carpeta de datos.");
        }

        File archivo = new File(RUTA_DAT);
        if (archivo.exists()) {
            try (ObjectInputStream objetoinsertar = new ObjectInputStream(new FileInputStream(archivo))) {
                Object objeto = objetoinsertar.readObject();
                if (objeto instanceof Cuenta) {
                    System.out.println("Cuenta cargada desde archivo.");
                    return (Cuenta) objeto;
                } else {
                    System.out.println("Error: El archivo no contiene una cuenta válida.");
                }
            } catch (IOException | ClassNotFoundException e) {
                System.out.println("Error cargando la cuenta: " + e.getMessage());
            }
        }

        // Crear nueva cuenta
        System.out.println("Creando nueva cuenta.");
        Scanner sc = new Scanner(System.in);
        String nombre = "";
        String apellidos = "";
        String email = "";
        try {
            boolean correcto = false;
            while (!correcto) {
                System.out.print("Nombre: ");
                nombre = sc.nextLine();
                if (nombre.contains("1")|nombre.contains("2")||nombre.contains("3")||nombre.contains("4")||nombre.contains("5")||nombre.contains("6")||nombre.contains("7")|nombre.contains("8")||nombre.contains("9")||nombre.contains("0")|| nombre.isEmpty()){
                    System.out.println("ERROR: Nombre incorrecto");
                }else{
                    correcto = true;
                }
            }
            correcto = false;

            while (!correcto) {
                System.out.print("Apellidos: ");
                apellidos = sc.nextLine();
                if (apellidos.contains("1")|apellidos.contains("2")||apellidos.contains("3")||apellidos.contains("4")||apellidos.contains("5")||apellidos.contains("6")||apellidos.contains("7")|apellidos.contains("8")||apellidos.contains("9")||apellidos.contains("0")|| apellidos.isEmpty()){
                    System.out.println("ERROR: Apellido incorrecto");
                }else{
                    correcto = true;
                }
            }
            correcto = false;
            while (!correcto) {
                System.out.print("Email: ");
                email = sc.nextLine();
                if (email.isEmpty()|| !email.contains("@")) {
                    System.out.println("ERROR: Email incorrecto");
                }else{
                    correcto = true;
                }
            }

        } catch (Exception e) {
            System.out.println("Error leyendo datos del cliente: " + e.getMessage());
        }

        Cliente cliente = new Cliente(nombre, apellidos, email);
        return new Cuenta(cliente);
    }

    // Guarda la cuenta en archivo
    private static void guardarCuenta(Cuenta cuenta) {
        try {
            File carpeta = new File("datos");
            if (!carpeta.exists()) {
                carpeta.mkdirs();
            }
            try (ObjectOutputStream objetoguardar = new ObjectOutputStream(new FileOutputStream(RUTA_DAT))) {
                objetoguardar.writeObject(cuenta);
            }
        } catch (IOException e) {
            System.out.println("Error guardando la cuenta: " + e.getMessage());
        }
    }
}
