package com.obligatorio2.obligatorio2.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.obligatorio2.obligatorio2.Entity.ClienteEntity;
import com.obligatorio2.obligatorio2.Entity.ClienteRegularEntity;
import com.obligatorio2.obligatorio2.Entity.ClienteVipEntity;

@Repository
public interface ClienteRepository extends JpaRepository<ClienteEntity,Integer>{

    @Query("SELECT l FROM ClienteEntity l WHERE TYPE(l)=ClienteRegularEntity")
    List<ClienteRegularEntity> findClientesRegulares();

    @Query("SELECT l FROM ClienteEntity l WHERE TYPE(l)=ClienteVipEntity")
    List<ClienteVipEntity> findClientesVips();
    
} 
