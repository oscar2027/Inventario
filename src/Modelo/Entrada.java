/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.sql.Date;

/**
 *
 * @author Oscar
 */
public class Entrada {

    int id;
    String nomProduct;
    int stock;
    int idcategoria;
    Date fecha;
    int idproveedor;
    Double precioE;
    Double precioV;
    Double total;

    public Entrada() {
    }

    public Entrada(int id, String nomProduct, int stock, int idcategoria, Date fecha, int idproveedor, Double precioE, Double precioV, Double total) {
        this.id = id;
        this.nomProduct = nomProduct;
        this.stock = stock;
        this.idcategoria = idcategoria;
        this.fecha = fecha;
        this.idproveedor = idproveedor;
        this.precioE = precioE;
        this.precioV = precioV;
        this.total = total;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNomProduct() {
        return nomProduct;
    }

    public void setNomProduct(String nomProduct) {
        this.nomProduct = nomProduct;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public int getIdcategoria() {
        return idcategoria;
    }

    public void setIdcategoria(int idcategoria) {
        this.idcategoria = idcategoria;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public int getIdproveedor() {
        return idproveedor;
    }

    public void setIdproveedor(int idproveedor) {
        this.idproveedor = idproveedor;
    }

    public Double getPrecioE() {
        return precioE;
    }

    public void setPrecioE(Double precioE) {
        this.precioE = precioE;
    }

    public Double getPrecioV() {
        return precioV;
    }

    public void setPrecioV(Double precioV) {
        this.precioV = precioV;
    }


    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }
    
}
