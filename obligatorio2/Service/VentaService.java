package com.obligatorio2.obligatorio2.Service;




import java.util.Date;
import java.util.List;
import java.util.Optional;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


import com.obligatorio2.obligatorio2.Entity.VentaEntity;

public interface VentaService {
    
    public Iterable<VentaEntity> findAll();
   
    public Optional<VentaEntity> findById(Integer Id);
    public VentaEntity save(VentaEntity ventaEntity);
    public void deleteById(Integer id);
    public List<VentaEntity> ventaFecha(Date fecha);
    public List<VentaEntity> buscarCliente(int ci);

    


}
