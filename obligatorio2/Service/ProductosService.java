package com.obligatorio2.obligatorio2.Service;

import java.util.List;
import java.util.Optional;



import com.obligatorio2.Utils.AppException;
import com.obligatorio2.obligatorio2.Entity.ProductosEntity;
import com.obligatorio2.obligatorio2.Entity.VentaEntity;

public interface ProductosService {

    public ProductosEntity save(ProductosEntity productosEntity);
    public String delete(int codigo)throws AppException;
    public ProductosEntity update(ProductosEntity productosEntity)throws AppException;;
    public Optional<ProductosEntity> getById(int codigo)throws AppException;
    public List<ProductosEntity> get();
    public Optional<ProductosEntity> findById(Integer Id);
    public List<ProductosEntity> productosStock(int stock);
}
