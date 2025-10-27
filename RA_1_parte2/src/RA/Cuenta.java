package RA;

import java.io.Serializable;
import java.util.ArrayList;

/**
 * Clase que representa una cuenta bancaria.
 * Contiene un propietario (cliente) y una lista de movimientos realizados.
 * Implementa Serializable para poder guardarse en archivos binarios.
 */
public class Cuenta implements Serializable {

    // Cliente propietario de la cuenta
    private Cliente propietario;

    // Lista de movimientos (ingresos y retiradas)
    private ArrayList<Movimiento> movimientos;

    /**
     * Constructor que crea una cuenta vacía asociada a un cliente.
     */
    public Cuenta(Cliente propietario) {
        this.propietario = propietario;
        this.movimientos = new ArrayList<>();
    }

    // Métodos getter y setter

    public Cliente getPropietario() {
        return propietario;
    }

    public void setPropietario(Cliente propietario) {
        this.propietario = propietario;
    }

    public ArrayList<Movimiento> getMovimientos() {
        return movimientos;
    }

    public void setMovimientos(ArrayList<Movimiento> movimientos) {
        this.movimientos = movimientos;
    }

    /**
     * Agrega un movimiento a la lista de movimientos.
     * Si el movimiento es nulo, no se añade nada.
     */
    public void agregarMovimiento(Movimiento movimiento) {
        if (movimiento != null) {
            movimientos.add(movimiento);
        }
    }

    /**
     * Calcula el saldo actual de la cuenta.
     * Suma las cantidades de los ingresos y resta las retiradas.
     */
    public double getSaldo() {
        double saldo = 0;

        for (Movimiento movimiento : movimientos) {
            if (movimiento != null && movimiento.getTipo() != null) {
                if (movimiento.getTipo().equals("Ingreso")) {
                    saldo += movimiento.getCantidad();
                } else if (movimiento.getTipo().equals("Retirada")) {
                    saldo -= movimiento.getCantidad();
                }
            }
        }

        return saldo;
    }
}
