package com.obligatorio2.obligatorio2.Controller;


import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.obligatorio2.obligatorio2.Entity.ClienteEntity;
import com.obligatorio2.obligatorio2.Entity.ClienteVipEntity;
import com.obligatorio2.obligatorio2.Entity.ProductosEntity;
import com.obligatorio2.obligatorio2.Entity.VentaEntity;
import com.obligatorio2.obligatorio2.Repository.VentaRepository;
import com.obligatorio2.obligatorio2.Service.ClienteService;
import com.obligatorio2.obligatorio2.Service.ProductosService;
import com.obligatorio2.obligatorio2.Service.VentaService;
import com.obligatorio2.obligatorio2.Service.VentaServiceImpl;

@RestController
@RequestMapping("/Venta")
public class VentaController {
    @Autowired
    VentaService ventaService;

    @Autowired
    ClienteService clienteService;

    @Autowired
    ProductosService productosService;

    public VentaRepository ventaRepository;

    @GetMapping
    List<VentaEntity> getVentas(){
        return(List<VentaEntity>) ventaService.findAll();
    }

    @PostMapping
    VentaEntity createVenta(@RequestBody VentaEntity ventaEntity){
        return ventaService.save(ventaEntity);
    }

   public double precioTotal(int precio,VentaEntity ventaEntity, ClienteEntity clienteEntity)
   {
        int contador=0;
        List<VentaEntity> listaVentas= this.getVentas();

        for(VentaEntity v: listaVentas)
        {
            if(v.getCliente().getCi()==clienteEntity.getCi())
            {
                contador++;
            }
        }
        if(clienteEntity instanceof ClienteVipEntity&& contador%4==0)
        {
            return precio*0.7;
        }
        else{ 
            return precio;
        }

       
   }

   @GetMapping("/VentasFecha/{fecha}")
public ResponseEntity<?> traerVentasPorFecha(@PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") Date fecha){
    return ResponseEntity.status(HttpStatus.CREATED).body(ventaService.ventaFecha(fecha));
}

 @GetMapping("/VentasCliente/{ci}")
public ResponseEntity<?> traerVentasDelCliente(@PathVariable int ci ){
    return ResponseEntity.status(HttpStatus.CREATED).body(ventaService.buscarCliente(ci));
}
    


    @PutMapping("/{ventaId}/productos/{productosCodigo}")
        VentaEntity agregarProductoaVenta(
            @PathVariable Integer ventaId,
            @PathVariable Integer productosCodigo
        ){
            
            VentaEntity ventaEntity = ventaService.findById(ventaId).get();
        
            ProductosEntity productosEntity= productosService.findById(productosCodigo).get();

            ClienteEntity clienteEntity= clienteService.findById(ventaEntity.getCliente().getCi()).get();

            int precio=productosEntity.getPrecio();
            double elPrecio=precioTotal(precio,ventaEntity,clienteEntity);
            int precioAnterior= ventaEntity.getPrecio();
            int precioObrenido=(int)Math.round(elPrecio);
            ventaEntity.setPrecio((int) precioObrenido+precioAnterior);
            ventaEntity.productos(productosEntity);
            return ventaService.save(ventaEntity);

        }

    @PutMapping("{ventaId}/cliente/{clienteCi}") 
    VentaEntity agregarClienteAVenta(
        @PathVariable Integer ventaId,
        @PathVariable int clienteCi)
        {
            VentaEntity ventaEntity= ventaService.findById(ventaId).get();
            ClienteEntity clienteEntity= clienteService.findById(clienteCi).get();
            ventaEntity.setCliente(clienteEntity);
            return ventaService.save(ventaEntity);
        }
    
    
}
