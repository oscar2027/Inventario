/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.Cliente;
import Modelo.Conexion;
import Modelo.Usuarios;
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
public class daoUsuarios {
    Connection con;
    Conexion cn=new Conexion();
    PreparedStatement ps;
    ResultSet rs;
    public Usuarios login(String Usuarios, String pass) throws SQLException{
       Usuarios us= new Usuarios();
       String sql="SELECT * FROM usuarios where usuario='"+Usuarios+"' and pass=aes_encrypt('"+pass+"','5624')";
       con= cn.conectar();
       ps=con.prepareStatement(sql);
       rs=ps.executeQuery();
       while(rs.next()){
       us.setIdUsuarios(rs.getInt(1));
       us.setNombre(rs.getString(2));
       us.setApellido(rs.getString(3));
       us.setDocumento(rs.getString(4));
       us.setDireccion(rs.getString(5));
       us.setTelefono(rs.getString(6));
       us.setCorreo(rs.getString(7));
       us.setTipoUsuario(rs.getString(8));
       us.setUsuario(rs.getString(9));
       us.setPassword(rs.getString(10));
       }
       try{}catch(Exception e){
           JOptionPane.showMessageDialog(null, e);
       }
       return us;
    }
    public boolean insertar(Usuarios c) {
        String SQL = "insert into usuarios(nombre,apellido, documento, direccion, telefono, correo, tipousuario, usuario, pass) VALUE (?,?,?,?,?,?,?,?,AES_ENCRYPT(?,'5624'))";
        try {
            con = cn.conectar();
            ps = con.prepareStatement(SQL);
            ps.setString(1, c.getNombre());
            ps.setString(2, c.getApellido());
            ps.setString(3, c.getDocumento());
            ps.setString(4, c.getDireccion());
            ps.setString(5, c.getTelefono());
            ps.setString(6, c.getCorreo());
            ps.setString(7, c.getTipoUsuario());
            ps.setString(8, c.getUsuario());
            ps.setString(9, c.getPassword());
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
        List<Usuarios> listar = new ArrayList<>();
        String SQL="select * from usuarios";
        try{
           con=cn.conectar();
           ps=con.prepareStatement(SQL);
           rs=ps.executeQuery();
           while(rs.next()){
               Usuarios u= new Usuarios();
               u.setIdUsuarios(rs.getInt(1));
               u.setNombre(rs.getString(2));
               u.setApellido(rs.getString(3));
               u.setDocumento(rs.getString(4));
               u.setDireccion(rs.getString(5));
               u.setTelefono(rs.getString(6));
               u.setCorreo(rs.getString(7));
               u.setTipoUsuario(rs.getString(8));
               u.setUsuario(rs.getString(9));
               u.setPassword(rs.getString(10));
               listar.add(u);
           }
        }catch(SQLException e){
            JOptionPane.showConfirmDialog(null, e);
        }
        return listar;
    }
    public boolean Editar(Usuarios u){
        String SQL="update usuarios set nombre=?, apellido=?, documento=?, direccion=?, telefono=?, correo=?, tipousuario=?, usuario=?, pass=AES_ENCRYPT(?,'5624') where id=?";
        try{
            con=cn.conectar();
            ps=con.prepareStatement(SQL);
            ps.setString(1,u.getNombre());
            ps.setString(2,u.getApellido());
            ps.setString(3,u.getDocumento());
            ps.setString(4,u.getDireccion());
            ps.setString(5,u.getTelefono());
            ps.setString(6,u.getCorreo());
            ps.setString(7,u.getTipoUsuario());
            ps.setString(8,u.getUsuario());
            ps.setString(9,u.getPassword());
            ps.setInt(10,u.getIdUsuarios());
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
    public boolean Eliminar(Usuarios u){
        String SQL="delete from usuarios where id=?";
        try{
            con=cn.conectar();
            ps=con.prepareStatement(SQL);
            ps.setInt(1,u.getIdUsuarios());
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
    public boolean Buscar(Usuarios u){
        String SQL="select * from usuarios where documento=?";
        try{
            con=cn.conectar();
            ps=con.prepareStatement(SQL);
            ps.setString(1,u.getDocumento());
            rs=ps.executeQuery();
            if(rs.next()){
            u.setIdUsuarios(rs.getInt(1));
            u.setNombre(rs.getString(2));
            u.setApellido(rs.getString(3));
            u.setDocumento(rs.getString(4));
            u.setDireccion(rs.getString(5));
            u.setTelefono(rs.getString(6));
            u.setCorreo(rs.getString(7));
            u.setTipoUsuario(rs.getString(8));
            u.setUsuario(rs.getString(9));
            u.setPassword(rs.getString(10));
            return true;
        }else{
             return false;
        }
        }catch(SQLException e){
           JOptionPane.showConfirmDialog(null, e);
           return false;
        }
    }
    public int MaxUsuarios(){
        String SQL="select count(id) from usuarios";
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
