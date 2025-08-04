package com.obligatorio2.obligatorio2.Service;



import java.sql.Date;
import java.util.List;
import java.util.Optional;

import javax.security.auth.Subject;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.data.web.SpringDataWebProperties.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;


import com.obligatorio2.obligatorio2.Entity.ClienteEntity;
import com.obligatorio2.obligatorio2.Entity.ClienteVipEntity;
import com.obligatorio2.obligatorio2.Entity.ProductosEntity;
import com.obligatorio2.obligatorio2.Entity.VentaEntity;
import com.obligatorio2.obligatorio2.Repository.VentaRepository;

@Service
public class VentaServiceImpl implements VentaService{
   private final VentaRepository ventaRepository;

   @Autowired
   public VentaServiceImpl(VentaRepository ventaRepository){
    this.ventaRepository =ventaRepository;
   }

   @Override
   public Iterable<VentaEntity> findAll(){
    return ventaRepository.findAll();
   }

   @Override
   public VentaEntity save(VentaEntity ventaEntity){
    return ventaRepository.save(ventaEntity);
   }

   @Override
   public void deleteById(Integer id){
    ventaRepository.deleteById(id);
   }

@Override
public Optional<VentaEntity> findById(Integer Id) {
    return ventaRepository.findById(Id);
}


@Override
public List<VentaEntity> ventaFecha(java.util.Date fecha) {
   return ventaRepository.findByFecha(fecha);
}

@Override
public List<VentaEntity> buscarCliente(int ci){
   return ventaRepository.buscarCliente(ci);
}


}


