package com.obligatorio2.obligatorio2.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public class ClienteEntity {

@Id
private int ci;

@Column
private String nombre;

@Column
private String apellido;

@Column
private String direccion;

@Column
private String telefono;

public int getCi() {
    return ci;
}

public void setCi(int ci) {
    this.ci = ci;
}

public String getNombre() {
    return nombre;
}

public void setNombre(String nombre) {
    this.nombre = nombre;
}

public String getApellido() {
    return apellido;
}

public void setApellido(String apellido) {
    this.apellido = apellido;
}

public String getDireccion() {
    return direccion;
}

public void setDireccion(String direccion) {
    this.direccion = direccion;
}

public String getTelefono() {
    return telefono;
}

public void setTelefono(String telefono) {
    this.telefono = telefono;
}

public ClienteEntity(int ci, String nombre, String apellido, String direccion, String telefono) {
    this.ci = ci;
    this.nombre = nombre;
    this.apellido = apellido;
    this.direccion = direccion;
    this.telefono = telefono;
}


public ClienteEntity(){}

    
}
