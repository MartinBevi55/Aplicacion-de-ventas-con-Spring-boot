package com.obligatorio2.obligatorio2.Entity;


import jakarta.persistence.Entity;

@Entity
public class ClienteRegularEntity extends ClienteEntity{

    public ClienteRegularEntity(int ci, String nombre, String apellido, String direccion, String telefono) {
       super( ci,  nombre,  apellido, direccion,  telefono);}

       public ClienteRegularEntity(){}
        
    

    
}
