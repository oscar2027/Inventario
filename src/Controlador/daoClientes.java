/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.Cliente;
import Modelo.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author Oscar
 */
public class daoClientes {

    Connection con;
    Conexion cn = new Conexion();
    PreparedStatement ps;
    ResultSet rs;

    public boolean insertar(Cliente c) {
        String SQL = "insert into clientes(nombre,apellido, documento, direccion, telefono, correo) VALUE (?,?,?,?,?,?)";
        try {
            con = cn.conectar();
            ps = con.prepareStatement(SQL);
            ps.setString(1, c.getNombre());
            ps.setString(2, c.getApellido());
            ps.setString(3, c.getDocumento());
            ps.setString(4, c.getDireccion());
            ps.setString(5, c.getTelefono());
            ps.setString(6, c.getCorreo());
            int n = ps.executeUpdate();
            if (n != 0) {
                return true;
            } else {
                return false;
            }
        } catch (SQLException e) {
            JOptionPane.showConfirmDialog(null, e);
            return false;
        }
    }
    public List Listar(){
        List<Cliente> listar = new ArrayList<>();
        String SQL="select * from clientes";
        try{
           con=cn.conectar();
           ps=con.prepareStatement(SQL);
           rs=ps.executeQuery();
           while(rs.next()){
               Cliente c= new Cliente();
               c.setID(rs.getInt(1));
               c.setNombre(rs.getString(2));
               c.setApellido(rs.getString(3));
               c.setDocumento(rs.getString(4));
               c.setDireccion(rs.getString(5));
               c.setTelefono(rs.getString(6));
               c.setCorreo(rs.getString(7));
               listar.add(c);
           }
        }catch(SQLException e){
            JOptionPane.showConfirmDialog(null, e);
        }
        return listar;
    }
     public boolean Editar(Cliente c){
        String SQL="update clientes set nombre=?, apellido=?, documento=?, direccion=?, telefono=?, correo=? where id=?";
        try{
            con=cn.conectar();
            ps=con.prepareStatement(SQL);
            ps.setString(1,c.getNombre());
            ps.setString(2,c.getApellido());
            ps.setString(3,c.getDocumento());
            ps.setString(4,c.getDireccion());
            ps.setString(5,c.getTelefono());
            ps.setString(6,c.getCorreo());
            ps.setInt(7,c.getID());
            int n=ps.executeUpdate();
            if(n!=0){
            return true;
        }else{
             return false;
        }
        }catch(SQLException e){
           JOptionPane.showConfirmDialog(null, e);
           return false;
        }
    }
     public boolean Eliminar(Cliente c){
        String SQL="delete from clientes where id=?";
        try{
            con=cn.conectar();
            ps=con.prepareStatement(SQL);
            ps.setInt(1,c.getID());
            int n=ps.executeUpdate();
            if(n!=0){
            return true;
        }else{
             return false;
        }
        }catch(SQLException e){
           JOptionPane.showConfirmDialog(null, e);
           return false;
        }
    }
     public boolean Buscar(Cliente c){
        String SQL="select * from clientes where documento=?";
        try{
            con=cn.conectar();
            ps=con.prepareStatement(SQL);
            ps.setString(1,c.getDocumento());
            rs=ps.executeQuery();
            if(rs.next()){
            c.setID(rs.getInt(1));
            c.setNombre(rs.getString(2));
            c.setApellido(rs.getString(3));
            c.setDocumento(rs.getString(4));
            c.setDireccion(rs.getString(5));
            c.setTelefono(rs.getString(6));
            c.setCorreo(rs.getString(7));
            return true;
        }else{
             return false;
        }
        }catch(SQLException e){
           JOptionPane.showConfirmDialog(null, e);
           return false;
        }
    }
    public int MaxClientes(){
        String SQL="select count(id) from clientes";
        int cant=0;
        try{
            con=cn.conectar();
            ps=con.prepareStatement(SQL);
            rs=ps.executeQuery();
            if(rs.next()){
            cant=rs.getInt(1);
        }else{
             cant=0; 
        }
        }catch(SQLException e){
           JOptionPane.showConfirmDialog(null, e);
        
        }
        return cant;
    }
}
