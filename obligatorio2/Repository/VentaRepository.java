package com.obligatorio2.obligatorio2.Repository;


import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.obligatorio2.obligatorio2.Entity.VentaEntity;

public interface VentaRepository extends JpaRepository<VentaEntity,Integer>{

    @Query("SELECT v FROM VentaEntity v WHERE v.fecha = :fechaParametro")
    List<VentaEntity> findByFecha(@Param("fechaParametro") Date fecha);

    @Query("SELECT v FROM VentaEntity v WHERE v.cliente.ci= :clienteParametro")
    List<VentaEntity> buscarCliente(@Param("clienteParametro") int ci);
    

} 
