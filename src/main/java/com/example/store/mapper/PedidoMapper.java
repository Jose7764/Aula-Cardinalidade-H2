package com.example.store.mapper;

import com.example.store.dto.pedido.PedidoRequest;
import com.example.store.dto.pedido.PedidoResponse;
import com.example.store.model.Pedido;
import org.springframework.stereotype.Component;

@Component
public class PedidoMapper {
    public Pedido toEntity(PedidoRequest dto){
        return new Pedido(
                dto.dataGeracao(),
                dto.dataEntrega()
        );
    }

    public PedidoResponse toResponse(Pedido pedido){
        return new PedidoResponse(
                pedido.getId(),
                pedido.getDataGeracao(),
                pedido.getDataEntrega()
        );
    }
}
