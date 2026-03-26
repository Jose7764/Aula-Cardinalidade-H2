package com.example.store.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "Pedido")
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long id;

    @Column(name = "data_geracao")
    Date dataGeracao;

    @Column(name = "data_entrega")
    Date dataEntrega;

    @OneToMany(mappedBy = "pedido")
    private List<ItemPedido> pedidos;
    public Pedido(Date dataGeracao, Date dataEntrega) {
        this.dataGeracao = dataGeracao;
        this.dataEntrega = dataEntrega;
    }
}
