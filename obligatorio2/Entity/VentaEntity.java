package com.obligatorio2.obligatorio2.Entity;

import java.sql.Date;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="ventas")
public class VentaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    
    private Date fecha;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name="cliente_Ci", referencedColumnName = "ci")
    private ClienteEntity cliente;


@ManyToMany
    @JoinTable(
            name = "venta_producto",
            joinColumns = @JoinColumn(name = "venta_id"),
            inverseJoinColumns = @JoinColumn(name = "producto_codigo")
    )
    private Set<ProductosEntity> productos = new HashSet<>();

    private int precio;

    public int getPrecio(){
        return precio;
    }

    public void setPrecio(int precio){
        this.precio=precio;
    }

    public Integer getId() {
        return id;
        }
    
    public void setId(Integer id) {
        this.id = id;
        }
    
    public Date getFecha() {
        return fecha;
        }
    
    public void setFecha(Date fecha) {
        this.fecha = fecha;
        }
    
    public ClienteEntity getCliente() {
        return cliente;
    }
    
    public void setCliente(ClienteEntity cliente) {
        this.cliente = cliente;
    }
    
    
    public Set<ProductosEntity> getProductos() {
        return productos;
    }
    
    public void setProductos(Set<ProductosEntity> productos) {
        this.productos = productos;
    }

    public void productos(ProductosEntity productosEntity){
        this.productos.add(productosEntity);
    }
    
        public VentaEntity(Integer id, Date fecha, ClienteEntity cliente, Set<ProductosEntity> productos,int precio) {
        this.id = id;
        this.fecha = fecha;
        this.cliente = cliente;
        this.productos = productos;
        this.precio=precio;
    }
    
     public VentaEntity(){}
 
  

}
