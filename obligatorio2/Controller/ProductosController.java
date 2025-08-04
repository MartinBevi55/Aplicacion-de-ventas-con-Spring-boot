package com.obligatorio2.obligatorio2.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.obligatorio2.Utils.AppException;
import com.obligatorio2.obligatorio2.Entity.ProductosEntity;
import com.obligatorio2.obligatorio2.Service.ProductosService;

@Controller
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/Producto")
public class ProductosController {
    @Autowired
    private ProductosService productosService;

    @PostMapping
    public ResponseEntity<?> alataProducto(@RequestBody ProductosEntity productosEntity){
        try{
            return ResponseEntity.status(HttpStatus.CREATED).body(productosService.save(productosEntity));
        }
        catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("ERROR INTERNO DEL SERVIDOR");
        }

    }

    @PutMapping
    public ResponseEntity<?> modificarProducto(@RequestBody ProductosEntity productosEntity){
        try{
            return ResponseEntity.status(HttpStatus.CREATED).body(productosService.update(productosEntity));
        }
        catch(AppException e)
        {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
        catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("ERROR INTERNO DEL SERVIDOR");
        }
    }

    @DeleteMapping("/{codigo}")
    public ResponseEntity<?> eliminarProducto(@PathVariable int codigo){
        try{
            return ResponseEntity.status(HttpStatus.CREATED).body(productosService.delete(codigo));
        }
        catch(AppException e)
        {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
       catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("ERROR INTERNO DEL SERVIDOR");
        }
    }
   
    @GetMapping("/{codigo}")
    public ResponseEntity<?> traerProducto(@PathVariable int codigo)
    {
        try{
            return ResponseEntity.status(HttpStatus.CREATED).body(productosService.getById(codigo));
        }
        catch(AppException e)
        {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
       catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("ERROR INTERNO DEL SERVIDOR");
        }
    }

    @GetMapping("/ConsultarStock/{stock}")
public ResponseEntity<?> traerProductosStock(@PathVariable int stock){
    return ResponseEntity.status(HttpStatus.CREATED).body(productosService.productosStock(stock));
}
    @GetMapping
    public ResponseEntity<?> traerProductos(){
        try{
            return ResponseEntity.status(HttpStatus.CREATED).body(productosService.get());
        }
        
       catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("ERROR INTERNO DEL SERVIDOR");
        }
    }

}
