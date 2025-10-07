package com.exemplo.notificacao;

import com.exemplo.notificacao.model.Pedido;

public interface Notificador {
    void notificar(Pedido pedido);
}