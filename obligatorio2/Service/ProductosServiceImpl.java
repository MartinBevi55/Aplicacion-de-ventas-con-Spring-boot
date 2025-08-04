package com.obligatorio2.obligatorio2.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.obligatorio2.Utils.AppException;
import com.obligatorio2.obligatorio2.Entity.ProductosEntity;
import com.obligatorio2.obligatorio2.Entity.VentaEntity;
import com.obligatorio2.obligatorio2.Repository.ProductosRepository;

@Service

public class ProductosServiceImpl implements ProductosService{

    @Autowired
    private ProductosRepository productosRepository;

    public ProductosEntity save(ProductosEntity productosEntity)
    {
        
         return productosRepository.save(productosEntity);
        
        
    }

    public String delete(int codigo)throws AppException{

    if(productosRepository.existsById(codigo)){
        productosRepository.deleteById(codigo);
        return "Producto Eliminado";
    }
    else{
        throw  new AppException("No se Enncuentra el Producto con el Codigo");
         }

    }

    public ProductosEntity update(ProductosEntity productosEntity)throws AppException{
        if(productosRepository.existsById(productosEntity.getCodigo())){
            return productosRepository.save(productosEntity);
        }
        else
        {
            throw new AppException("No se encuentra el porducto con el Codigo");
        }
    }

    @Override
    public Optional<ProductosEntity> getById(int codigo) throws AppException {
        if(productosRepository.findById(codigo).isEmpty())
        {throw new AppException("El Producto No Existe");}
         return productosRepository.findById(codigo);

    }

    @Override
    public List<ProductosEntity> get() {
        return productosRepository.findAll();
    }

    public Optional<ProductosEntity> findById(Integer Id) {
    return productosRepository.findById(Id);
}

public List<ProductosEntity> productosStock(int stock){
    return productosRepository.findProductosBd(stock);
}

    
    
}
