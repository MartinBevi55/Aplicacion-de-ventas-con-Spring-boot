package com.obligatorio2.obligatorio2.Entity;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;

@Entity
public class ClienteVipEntity extends ClienteEntity{
    
    @Column
    private Date fechaIng;

    public Date getFechaIng() {
        return fechaIng;
    }

    public void setFechaIng(Date fechaIng) {
        this.fechaIng = fechaIng;
    }

    public ClienteVipEntity(int ci, String nombre, String apellido, String direccion, String telefono, Date fechaIng) {
        super(ci, nombre, apellido, direccion, telefono);
        this.fechaIng = fechaIng;
    }

    public ClienteVipEntity(){}

    

}
