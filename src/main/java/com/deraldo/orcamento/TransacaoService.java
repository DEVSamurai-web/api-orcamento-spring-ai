package com.deraldo.orcamento;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class TransacaoService {

    private final TransacaoRepository repository;

    public TransacaoService(TransacaoRepository repository) {
        this.repository = repository;
    }

    public Transacao registrar(String descricao, BigDecimal valor, String tipo) {
        if (valor == null || valor.signum() <= 0) {
            throw new IllegalArgumentException("O valor deve ser maior que zero");
        }
        String tipoFormatado = tipo.trim().toUpperCase();
        if (!tipoFormatado.equals("RECEITA") && !tipoFormatado.equals("DESPESA")) {
            throw new IllegalArgumentException("Tipo deve ser RECEITA ou DESPESA");
        }
        return repository.save(new Transacao(descricao, valor, tipoFormatado));
    }

    public List<Transacao> listar() {
        return repository.findAll();
    }

    public BigDecimal saldo() {
        return repository.findAll().stream()
                .map(t -> t.getTipo().equals("RECEITA") ? t.getValor() : t.getValor().negate())
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
