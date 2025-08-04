package com.obligatorio2.obligatorio2.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.obligatorio2.obligatorio2.Entity.ProductosEntity;

public interface ProductosRepository extends JpaRepository<ProductosEntity,Integer> {

    @Query("Select p From ProductosEntity p WHERE p.stock< :limiteStock")
    List<ProductosEntity> findProductosBd(@Param("limiteStock")int limiteStock);
    

    
}
