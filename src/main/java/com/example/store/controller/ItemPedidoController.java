package com.example.store.controller;

import com.example.store.dto.itemPedido.ItemPedidoRequest;
import com.example.store.dto.itemPedido.ItemPedidoResponse;
import com.example.store.service.ItemPedidoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/items")
@RequiredArgsConstructor
public class ItemPedidoController {

    private final ItemPedidoService service;

    @PostMapping
    public ItemPedidoResponse create(@RequestBody ItemPedidoRequest dto){
        return service.criarItemPedido(dto);
    }
}
