/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author Oscar
 */
public class Cliente {
    int ID;
    String nombre;
    String Apellido;
    String Documento;
    String Direccion;
    String telefono;
    String Correo;

    public Cliente() {
    }

    public Cliente(int ID, String nombre, String Apellido, String Documento, String Direccion, String telefono, String Correo) {
        this.ID = ID;
        this.nombre = nombre;
        this.Apellido = Apellido;
        this.Documento = Documento;
        this.Direccion = Direccion;
        this.telefono = telefono;
        this.Correo = Correo;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return Apellido;
    }

    public void setApellido(String Apellido) {
        this.Apellido = Apellido;
    }

    public String getDocumento() {
        return Documento;
    }

    public void setDocumento(String Documento) {
        this.Documento = Documento;
    }

    public String getDireccion() {
        return Direccion;
    }

    public void setDireccion(String Direccion) {
        this.Direccion = Direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return Correo;
    }

    public void setCorreo(String Correo) {
        this.Correo = Correo;
    }
        
}
