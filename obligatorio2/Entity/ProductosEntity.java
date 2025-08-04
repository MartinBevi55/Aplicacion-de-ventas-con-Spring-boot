package com.obligatorio2.obligatorio2.Entity;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
//Cada productotiene un código único, nombre, descripción, precio y cantidad en stock
@Entity
public class ProductosEntity {

    @Id
    private int codigo;

    @Column
     private String nombre;

    @Column
    private String descripcion;

    @Column
    private int precio;

    @Column
    private int stock;

    @ManyToMany(mappedBy = "productos")
    private Set<VentaEntity> ventas = new HashSet<>();
    

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public ProductosEntity(int codigo, String nombre, String descripcion, int precio, int stock) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.stock = stock;
    }

    public ProductosEntity(){}

    

    
}
