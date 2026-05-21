/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.Conexion;
import Modelo.Salida;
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
public class daoSalidas {
    Connection con;
    Conexion cn = new Conexion();
    PreparedStatement ps;
    ResultSet rs;
     public boolean insertar(Salida s) {
        try {
            String SQL = "insert into salidas(numSalida, idEntrada,cantidad, idCliente, fecha, subtotal, iva,total) VALUE (?,?,?,?,?,?,?,?)";
            con = cn.conectar();
            ps = con.prepareStatement(SQL);
            ps.setString(1, s.getNumSalida());
            ps.setInt(2, s.getIdEntrada());
            ps.setInt(3, s.getCantidad());
            ps.setInt(4, s.getIdCliente());
            ps.setDate(5, s.getFecha());
            ps.setDouble(6, s.getSubtotal());
            ps.setDouble(7, s.getIva());
            ps.setDouble(8, s.getTotal());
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
      public String numSalida() {
        String numero="";
        String SQL="select max(id) from salidas";
        try {
            con = cn.conectar();
            ps = con.prepareStatement(SQL);
            rs = ps.executeQuery();
            while (rs.next()) {
                numero=rs.getString(1);
            }
        } catch (SQLException ex) {
            JOptionPane.showConfirmDialog(null, ex);
        }
        return numero;
    }
    public boolean restarStock(int idEntrada, int cant) {
        try {
            String SQL = "UPDATE entrada set stock=stock-'"+cant+"' WHERE id= '"+idEntrada+"'";
            con=cn.conectar();
            ps=con.prepareStatement(SQL);
            int n=ps.executeUpdate();
            if(n!=0){
                return true;
            }else{
                return false;
            } 
        } catch (SQLException ex) {
            JOptionPane.showConfirmDialog(null, ex);
            return false;
        }
    }
    public int MaxSalidas(){
        String SQL="select count(id) from salidas";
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
