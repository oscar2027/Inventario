/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.Conexion;
import Modelo.Entrada;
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
public class daoEntradas {

    Connection con;
    Conexion cn = new Conexion();
    PreparedStatement ps;
    ResultSet rs;

    public boolean insertar(Entrada e) {
        try {
            String SQL = "insert into entrada(nomProduct,stock, idcategoria, fecha, idproveedor, precioE, precioV,total) VALUE (?,?,?,?,?,?,?,?)";
            con = cn.conectar();
            ps = con.prepareStatement(SQL);
            ps.setString(1, e.getNomProduct());
            ps.setInt(2, e.getStock());
            ps.setInt(3, e.getIdcategoria());
            ps.setDate(4, e.getFecha());
            ps.setInt(5, e.getIdproveedor());
            ps.setDouble(6, e.getPrecioE());
            ps.setDouble(7, e.getPrecioV());
            ps.setDouble(8, e.getTotal());
            int n = ps.executeUpdate();
            if (n != 0) {
                return true;
            } else {
                return false;
            }
        } catch (SQLException ex) {
            JOptionPane.showConfirmDialog(null, ex);
            return false;
        }
    }

    public List Listar() {
        List<Entrada> listar = new ArrayList<>();
        String SQL = "select * from entrada";
        try {
            con = cn.conectar();
            ps = con.prepareStatement(SQL);
            rs = ps.executeQuery();
            while (rs.next()) {
                Entrada e = new Entrada();
                e.setId(rs.getInt(1));
                e.setNomProduct(rs.getString(2));
                e.setStock(rs.getInt(3));
                e.setIdcategoria(rs.getInt(4));
                e.setFecha(rs.getDate(5));
                e.setIdproveedor(rs.getInt(6));
                e.setPrecioE(rs.getDouble(7));
                e.setPrecioV(rs.getDouble(8));
                e.setTotal(rs.getDouble(9));
                listar.add(e);
            }
        } catch (SQLException ex) {
            JOptionPane.showConfirmDialog(null, ex);
        }
        return listar;
    }

    public boolean Editar(Entrada e) {
        String SQL = "update entrada set nomProduct=?, stock=?, idcategoria=?, fecha=?, idproveedor=?, precioE=?, precioV=?, total=? where id=?";
        try {
            con = cn.conectar();
            ps = con.prepareStatement(SQL);
            ps.setString(1, e.getNomProduct());
            ps.setInt(2, e.getStock());
            ps.setInt(3, e.getIdcategoria());
            ps.setDate(4, e.getFecha());
            ps.setInt(5, e.getIdproveedor());
            ps.setDouble(6, e.getPrecioE());
            ps.setDouble(7, e.getPrecioV());
            ps.setDouble(8, e.getTotal());
            ps.setInt(9, e.getId());
            int n = ps.executeUpdate();
            if (n != 0) {
                return true;
            } else {
                return false;
            }
        } catch (SQLException ex) {
            JOptionPane.showConfirmDialog(null, ex);
            return false;
        }
    }

    public boolean Eliminar(Entrada e) {
        String SQL = "delete from entrada where id=?";
        try {
            con = cn.conectar();
            ps = con.prepareStatement(SQL);
            ps.setInt(1, e.getId());
            int n = ps.executeUpdate();
            if (n != 0) {
                return true;
            } else {
                return false;
            }
        } catch (SQLException ex) {
            JOptionPane.showConfirmDialog(null, ex);
            return false;
        }
    }
    public boolean Buscar(Entrada en){
        String SQL="select * from entrada where id=?";
        try{
            con=cn.conectar();
            ps=con.prepareStatement(SQL);
            ps.setInt(1,en.getId());
            rs=ps.executeQuery();
            if(rs.next()){
            en.setId(rs.getInt(1));    
            en.setNomProduct(rs.getString(2));
            en.setStock(rs.getInt(3));
            en.setIdcategoria(rs.getInt(4));
            en.setFecha(rs.getDate(5));
            en.setIdproveedor(rs.getInt(6));
            en.setPrecioE(rs.getDouble(7));
            en.setPrecioV(rs.getDouble(8));
            en.setTotal(rs.getDouble(9));            
            return true;
        }else{
             return false;
        }
        }catch(SQLException e){
           JOptionPane.showConfirmDialog(null, e);
           return false;
        }
    }
public int MaxEntrada(){
        String SQL="select count(id) from entrada";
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
