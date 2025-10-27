package RA;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * Clase que representa un movimiento bancario.
 * Un movimiento puede ser de tipo "Ingreso" o "Retirada",
 * e incluye la fecha y la cantidad correspondiente.
 */
public class Movimiento implements Serializable {

    // Fecha en la que se realiza el movimiento
    private LocalDate fecha;

    // Tipo de movimiento: "Ingreso" o "Retirada"
    private String tipo;

    // Concepto
    private String concepto;

    // Cantidad de dinero involucrada en el movimiento
    private double cantidad;



    /**
     * Constructor que inicializa todos los atributos del movimiento.
     */
    public Movimiento(LocalDate fecha, String tipo,String concepto, double cantidad) {
        this.fecha = fecha;
        this.tipo = tipo;
        this.concepto = concepto;
        this.cantidad = cantidad;
    }

    // Métodos getter y setter

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getConcepto() {
        return concepto;
    }

    public void setConcepto(String concepto) {
        this.concepto = concepto;
    }

    public double getCantidad() {
        return cantidad;
    }

    public void setCantidad(double cantidad) {
        this.cantidad = cantidad;
    }
}
