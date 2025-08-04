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
import com.obligatorio2.obligatorio2.Entity.ClienteRegularEntity;
import com.obligatorio2.obligatorio2.Entity.ClienteVipEntity;
import com.obligatorio2.obligatorio2.Service.ClienteService;

@Controller
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/Cliente")
public class ClienteController {
    @Autowired
    private ClienteService clienteService;

    //#region cliente regular
@PostMapping("/ClienteRegular")
public ResponseEntity<?> altaCliente(@RequestBody ClienteRegularEntity clienteRegularEntity){
    try{
        return ResponseEntity.status(HttpStatus.CREATED).body(clienteService.save(clienteRegularEntity));
    }
    catch (Exception e) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Problema interno en el servidor.");
    }
}

@DeleteMapping("/ClienteRegular/{id}")
public ResponseEntity<?> eliminarClienteRegular(@PathVariable int id){
    try {
        clienteService.delete(id);
        return ResponseEntity.status(HttpStatus.OK).body("Cliente regular eliminado exitosamente");
    } catch (Exception e) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Problema interno en el servidor al intentar eliminar el cliente regular.");
    }
}


 @PutMapping("/ClienteRegular")
    public ResponseEntity<?> modificarCliente(@RequestBody ClienteRegularEntity clienteRegularEntity){
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(clienteService.update(clienteRegularEntity));

        } 
        catch (AppException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
        catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Problema interno en el servidor.");
        }
    }

    @GetMapping("/ClienteRegular")
    public ResponseEntity<?> traerClientesRegulares(){
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(clienteService.getClienteRegular());
        }
        catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Problema interno en el servidor.");
        }
    }

    //#endregion

    
    @PostMapping("/ClienteVip")
public ResponseEntity<?> altaCliente(@RequestBody ClienteVipEntity clienteVipEntity){
    try{
        return ResponseEntity.status(HttpStatus.CREATED).body(clienteService.save(clienteVipEntity));
    }
    catch (Exception e) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Problema interno en el servidor.");
    }
}

@DeleteMapping("/ClienteVip/{id}")
public ResponseEntity<?> eliminarCliente(@PathVariable int id){
    try {
        clienteService.delete(id);
        return ResponseEntity.status(HttpStatus.OK).body("Cliente VIP eliminado exitosamente");
    } catch (Exception e) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Problema interno en el servidor al intentar eliminar el cliente.");
    }
}


 @PutMapping("/ClienteVip")
    public ResponseEntity<?> modificarCliente(@RequestBody ClienteVipEntity clienteVipEntity){
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(clienteService.update(clienteVipEntity));
        } 
        catch (AppException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
        catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Problema interno en el servidor.");
        }
    }

    @GetMapping("/ClienteVip")
    public ResponseEntity<?> traerClientesVips(){
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(clienteService.getClienteVip());
        }
        catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Problema interno en el servidor.");
        }
    }
}
