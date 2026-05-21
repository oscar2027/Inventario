/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;
import Modelo.Conexion;
import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import Modelo.Categorias;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
/**
 *
 * @author Oscar
 */
public class daoCategorias {
    Connection con;
    Conexion cn = new Conexion();
    PreparedStatement ps;
    ResultSet rs;
    
    public boolean insertar(Categorias c){
        String SQL="insert into categoria (categoria) VALUE (?)";
        try{
            con=cn.conectar();
            ps=con.prepareStatement(SQL);
            ps.setString(1,c.getNomCategoria());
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
    public List Listar(){
        List<Modelo.Categorias> listar = new ArrayList<>();
        String SQL="select * from categoria";
        try{
           con=cn.conectar();
           ps=con.prepareStatement(SQL);
           rs=ps.executeQuery();
           while(rs.next()){
               Modelo.Categorias c= new Modelo.Categorias();
               c.setId(rs.getInt(1));
               c.setNomCategoria(rs.getString(2));
               listar.add(c);
           }
        }catch(SQLException e){
            JOptionPane.showConfirmDialog(null, e);
        }
        return listar;
    }
    public boolean Editar(Categorias c){
        String SQL="update categoria set categoria=? where id=?";
        try{
            con=cn.conectar();
            ps=con.prepareStatement(SQL);
            ps.setString(1,c.getNomCategoria());
            ps.setInt(2,c.getId());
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
    public boolean Eliminar(Categorias c){
        String SQL="delete from categoria where id=?";
        try{
            con=cn.conectar();
            ps=con.prepareStatement(SQL);
            ps.setInt(1,c.getId());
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
    public boolean Buscar(Categorias c){
        String SQL="select * from categoria where id=?";
        try{
            con=cn.conectar();
            ps=con.prepareStatement(SQL);
            ps.setInt(1,c.getId());
            rs=ps.executeQuery();
            if(rs.next()){
            c.setId(rs.getInt(1));
            c.setNomCategoria(rs.getString(2));
            return true;
        }else{
             return false;
        }
        }catch(SQLException e){
           JOptionPane.showConfirmDialog(null, e);
           return false;
        }
    }
    public int MaxCategoria(){
        String SQL="select count(id) from categoria";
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
