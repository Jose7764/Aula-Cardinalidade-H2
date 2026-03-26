package com.example.store.service;

import com.example.store.dto.pedido.PedidoRequest;
import com.example.store.dto.pedido.PedidoResponse;
import com.example.store.mapper.PedidoMapper;
import com.example.store.model.Pedido;
import com.example.store.repository.PedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PedidoService {

    private final PedidoRepository repository;
    private final PedidoMapper mapper;

    public PedidoResponse create (PedidoRequest dto)throws SQLException{
        Pedido pedido = mapper.toEntity(dto);
        return mapper.toResponse(repository.save(pedido));
    }

    public List<PedidoResponse> listAll()throws SQLException {
        return repository.findAll().stream().map(mapper::toResponse).toList();
    }

    public PedidoResponse listById(long id)throws SQLException{
        Pedido pedido = repository.findById(id).orElseThrow(()-> new RuntimeException("Pedido não Existe!!!"));
        return mapper.toResponse(pedido);
    }

    public PedidoResponse update (PedidoRequest dto, long id)throws SQLException{
        Pedido pedido = repository.findById(id).orElseThrow(()-> new RuntimeException("Pedido não Existe!!!"));

        pedido.setDataGeracao(dto.dataGeracao());
        pedido.setDataEntrega(dto.dataEntrega());

        return mapper.toResponse(repository.save(pedido));
    }

    public void delete(long id)throws SQLException{
        repository.deleteById(id);
    }
}
