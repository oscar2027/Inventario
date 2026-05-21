/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;
import Modelo.Conexion;
import Modelo.Proveedor;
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
public class daoProveedor {
    Connection con;
    Conexion cn = new Conexion();
    PreparedStatement ps;
    ResultSet rs;

    public boolean insertar(Proveedor p) {
        String SQL = "insert into proveedor(nombre,apellido, documento, Rsocial,direccion, telefono, correo) VALUE (?,?,?,?,?,?,?)";
        try {
            con = cn.conectar();
            ps = con.prepareStatement(SQL);
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getApellido());
            ps.setString(3, p.getDocumento());
            ps.setString(4, p.getRsocial());
            ps.setString(5, p.getDireccion());
            ps.setString(6, p.getTelefono());
            ps.setString(7, p.getCorreo());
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
        List<Proveedor> listar = new ArrayList<>();
        String SQL="select * from proveedor";
        try{
           con=cn.conectar();
           ps=con.prepareStatement(SQL);
           rs=ps.executeQuery();
           while(rs.next()){
               Proveedor p= new Proveedor();
               p.setId(rs.getInt(1));
               p.setNombre(rs.getString(2));
               p.setApellido(rs.getString(3));
               p.setDocumento(rs.getString(4));
               p.setRsocial(rs.getString(5));
               p.setDireccion(rs.getString(6));
               p.setTelefono(rs.getString(7));
               p.setCorreo(rs.getString(8));
               listar.add(p);
           }
        }catch(SQLException e){
            JOptionPane.showConfirmDialog(null, e);
        }
        return listar;
    }
    public boolean Buscar(Proveedor p){
        String SQL="select * from proveedor where id=?";
        try{
            con=cn.conectar();
            ps=con.prepareStatement(SQL);
            ps.setInt(1,p.getId());
            rs=ps.executeQuery();
            if(rs.next()){
            p.setId(rs.getInt(1));
            p.setNombre(rs.getString(2));
            p.setApellido(rs.getString(3));
            p.setDocumento(rs.getString(4));
            p.setRsocial(rs.getString(5));
            p.setDireccion(rs.getString(6));
            p.setTelefono(rs.getString(7));
            p.setCorreo(rs.getString(8));
            return true;
        }else{
             return false;
        }
        }catch(SQLException e){
           JOptionPane.showConfirmDialog(null, e);
           return false;
        }
    }
     public boolean Editar(Proveedor p){
        String SQL="update proveedor set nombre=?, apellido=?, documento=?, direccion=?, telefono=?, correo=? where id=?";
        try{
            con=cn.conectar();
            ps=con.prepareStatement(SQL);
            ps.setString(1,p.getNombre());
            ps.setString(2,p.getApellido());
            ps.setString(3,p.getDocumento());
            ps.setString(4,p.getDireccion());
            ps.setString(5,p.getTelefono());
            ps.setString(6,p.getCorreo());
            ps.setInt(7,p.getId());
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
     public boolean Eliminar(Proveedor p){
        String SQL="delete from proveedor where id=?";
        try{
            con=cn.conectar();
            ps=con.prepareStatement(SQL);
            ps.setInt(1,p.getId());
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
      public boolean BuscarDocumento(Proveedor p){
        String SQL="select * from proveedor where documento=?";
        try{
            con=cn.conectar();
            ps=con.prepareStatement(SQL);
            ps.setString(1,p.getDocumento());
            rs=ps.executeQuery();
            if(rs.next()){
            p.setId(rs.getInt(1));
            p.setNombre(rs.getString(2));
            p.setApellido(rs.getString(3));
            p.setDocumento(rs.getString(4));
            p.setRsocial(rs.getString(5));
            p.setDireccion(rs.getString(6));
            p.setTelefono(rs.getString(7));
            p.setCorreo(rs.getString(8));
            return true;
        }else{
             return false;
        }
        }catch(SQLException e){
           JOptionPane.showConfirmDialog(null, e);
           return false;
        }
    }
      public int MaxProveedor(){
        String SQL="select count(id) from proveedor";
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
