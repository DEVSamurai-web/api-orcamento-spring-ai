package com.deraldo.orcamento;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Component
public class TransacaoTools {

    private final TransacaoService service;

    public TransacaoTools(TransacaoService service) {
        this.service = service;
    }

    @Tool(description = "Registra uma receita ou despesa no orçamento")
    public Transacao registrarTransacao(
            @ToolParam(description = "Descrição curta do lançamento") String descricao,
            @ToolParam(description = "Valor positivo em reais") BigDecimal valor,
            @ToolParam(description = "RECEITA ou DESPESA") String tipo) {
        return service.registrar(descricao, valor, tipo);
    }

    @Tool(description = "Lista todos os lançamentos do orçamento")
    public List<Transacao> listarTransacoes() {
        return service.listar();
    }

    @Tool(description = "Consulta o saldo atual do orçamento")
    public BigDecimal consultarSaldo() {
        return service.saldo();
    }
}
