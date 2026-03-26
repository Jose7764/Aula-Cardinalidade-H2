package com.example.store.controller;

import com.example.store.dto.pedido.PedidoRequest;
import com.example.store.dto.pedido.PedidoResponse;
import com.example.store.service.PedidoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RestController
@RequestMapping("/Pedido")
@RequiredArgsConstructor
public class PedidoController {

    private final PedidoService service;

    @PostMapping
    public PedidoResponse create(@RequestBody PedidoRequest dto){
        try {
            return service.create(dto);
        }catch (SQLException e){
            throw new RuntimeException(e.getMessage());
        }
    }

    @GetMapping
    public List<PedidoResponse> listAll(){
        try {
            return service.listAll();
        }catch (SQLException e){
            throw new RuntimeException(e.getMessage());
        }

    }

    @GetMapping("/{id}")
    public PedidoResponse listById(@PathVariable long id){
        try{
            return service.listById(id);
        }catch (SQLException e){
            throw new RuntimeException(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public PedidoResponse update (@RequestBody PedidoRequest dto, @PathVariable long id){
        try{
            return service.update(dto, id);
        }catch (SQLException e){
            throw new RuntimeException(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable long id){
        try{
            service.delete(id);
        }catch (SQLException e){
            throw new RuntimeException(e.getMessage());
        }
    }
}
