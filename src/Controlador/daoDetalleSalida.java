/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author Oscar
 */
public class daoDetalleSalida {
            Connection con;
            Conexion cn = new Conexion();
            PreparedStatement ps;
    public boolean insertar(int idSalida, int idEntrada, int cant, double importe) {
        try {
            String SQL = "insert into detallesalida(idSalida,idEntrada, cant, importe) VALUE ('" + idSalida + "','" + idEntrada + "','" + cant + "','" + importe + "')";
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

}
