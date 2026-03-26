package com.example.store.service;

import com.example.store.dto.itemPedido.ItemPedidoRequest;
import com.example.store.dto.itemPedido.ItemPedidoResponse;
import com.example.store.dto.pedido.PedidoRequest;
import com.example.store.mapper.ItemPedidoMapper;
import com.example.store.model.ItemPedido;
import com.example.store.model.Pedido;
import com.example.store.repository.ItemPedidoRepository;
import com.example.store.repository.PedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ItemPedidoService {

    private PedidoRepository repositoryPedido;
    private ItemPedidoMapper mapper;
    private ItemPedidoRepository repository;

    public ItemPedidoResponse criarItemPedido(ItemPedidoRequest dto){
      Pedido pedido = repositoryPedido.findById(dto.idpedido()).orElseThrow(()->new RuntimeException("Erro"));

      ItemPedido itemPedido = mapper.toEntity(dto);
      itemPedido.setPedido(pedido);

      return mapper.toResponse(repository.save(itemPedido));
    };
}
