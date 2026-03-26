package com.example.store.mapper;

import com.example.store.dto.itemPedido.ItemPedidoRequest;
import com.example.store.dto.itemPedido.ItemPedidoResponse;
import com.example.store.model.ItemPedido;

public class ItemPedidoMapper {

    public ItemPedido toEntity(ItemPedidoRequest dto){
        return new ItemPedido(
                dto.nomeItem()
        );
    }

    public ItemPedidoResponse toResponse (ItemPedido itemPedido){
        return new ItemPedidoResponse(
                itemPedido.getId(),
                itemPedido.getNomeItem(),
                itemPedido.getPedido().getId()
        );
    }
}
