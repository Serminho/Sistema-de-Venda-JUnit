package br.icev.vendas;
import br.icev.vendas.excecoes.QuantidadeInvalidaException;
import br.icev.vendas.excecoes.SemEstoqueException;

import java.util.HashMap;
import java.util.Map;

public class Estoque {
    private final Map<String, Integer> disponiveis = new HashMap<>();

    public void adicionarEstoque(String codigo, int quantidade) throws QuantidadeInvalidaException {
        if (quantidade <= 0) {
            throw new QuantidadeInvalidaException("Quantidade inválida: " + quantidade);
        }
        disponiveis.merge(codigo, quantidade, Integer::sum);
    }

    public int getDisponivel(String codigo) {
        return disponiveis.getOrDefault(codigo, 0);
    }

    public void reservar(String codigo, int quantidade)
            throws SemEstoqueException, QuantidadeInvalidaException {
        if (quantidade <= 0) {
            throw new QuantidadeInvalidaException("Quantidade inválida: " + quantidade);
        }
        int atual = disponiveis.getOrDefault(codigo, 0);
        if (atual < quantidade) {
            throw new SemEstoqueException("Sem estoque para " + codigo);
        }
        disponiveis.put(codigo, atual - quantidade);
    }
}
