package com.obligatorio2.obligatorio2.Service;

import java.util.List;
import java.util.Optional;

import com.obligatorio2.Utils.AppException;
import com.obligatorio2.obligatorio2.Entity.ClienteEntity;
import com.obligatorio2.obligatorio2.Entity.ClienteRegularEntity;
import com.obligatorio2.obligatorio2.Entity.ClienteVipEntity;
import com.obligatorio2.obligatorio2.Entity.ProductosEntity;

public interface ClienteService {
    
     public ClienteEntity save(ClienteEntity clienteEntity);
    public String delete (int ci) throws AppException;
    public ClienteEntity update(ClienteEntity clienteEntity) throws AppException;
    public Optional<ClienteEntity> get(int ci);
    public ClienteEntity getCliente(int ci);
    public List<ClienteEntity> get();
    public List<ClienteRegularEntity> getClienteRegular();
    public List<ClienteVipEntity> getClienteVip();
    public Optional<ClienteEntity> findById(int Id);
    
    
    
}
