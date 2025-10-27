package RA;

import java.io.Serializable;

/**
 * Clase que representa a un cliente del banco.
 * Implementa Serializable para permitir guardar los objetos en archivos binarios.
 */
public class Cliente implements Serializable {

    // Nombre del cliente
    private String nombre;

    // Apellidos del cliente
    private String apellidos;

    // Correo electrónico del cliente
    private String email;

    /**
     * Constructor que inicializa todos los datos del cliente.
     */
    public Cliente(String nombre, String apellidos, String email) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.email = email;
    }

    // Métodos getter y setter para acceder y modificar los atributos

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
