package com.obligatorio2.obligatorio2.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.obligatorio2.Utils.AppException;
import com.obligatorio2.obligatorio2.Entity.ClienteEntity;
import com.obligatorio2.obligatorio2.Entity.ClienteRegularEntity;
import com.obligatorio2.obligatorio2.Entity.ClienteVipEntity;
import com.obligatorio2.obligatorio2.Entity.ProductosEntity;
import com.obligatorio2.obligatorio2.Repository.ClienteRepository;

@Service
public class ClienteServiceImpl implements ClienteService{
    @Autowired
    private ClienteRepository clienteRepository;
    
    public ClienteEntity save(ClienteEntity clienteEntity) {
        return clienteRepository.save(clienteEntity);
    }

    public String delete(int ci) throws AppException {
        if(clienteRepository.existsById(ci)){
            clienteRepository.deleteById(ci);
            return "Cliente eliminado con éxito";
        }
        else{
            throw new AppException("No se encuentra el Cliente con la CI");
        }
    }

    public ClienteEntity update(ClienteEntity clienteEntity) throws AppException {
        if(clienteRepository.existsById(clienteEntity.getCi())){
            return clienteRepository.save(clienteEntity);
        }
        else{
            throw new AppException("No se encuentra el Cliente con la CI");
        }
    }

    @Override
    public Optional<ClienteEntity> get(int ci) {
        return clienteRepository.findById(ci);
    }

    @Override
    public List<ClienteEntity> get() {
        return clienteRepository.findAll();
    }

    @Override
    public List<ClienteRegularEntity> getClienteRegular() {
        return clienteRepository.findClientesRegulares();
    }

    @Override
    public List<ClienteVipEntity> getClienteVip() {
       return clienteRepository.findClientesVips();
    }

     public Optional<ClienteEntity> findById(int Id) {
    return clienteRepository.findById(Id);
     }

     public ClienteEntity getCliente(int ci)
     {
        return clienteRepository.getReferenceById(ci);
     }

     

   


}
