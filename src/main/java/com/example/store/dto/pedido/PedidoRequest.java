package com.example.store.dto.pedido;

import java.util.Date;

public record PedidoRequest (
        Date dataGeracao,
        Date dataEntrega
){
}
