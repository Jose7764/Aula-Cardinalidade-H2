package com.example.store.dto.pedido;

import java.util.Date;

public record PedidoResponse (
        long id,
        Date dataGeracao,
        Date dataEntrega
){
}
