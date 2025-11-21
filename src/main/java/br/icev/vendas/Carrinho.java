package br.icev.vendas;

import br.icev.vendas.excecoes.QuantidadeInvalidaException;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class Carrinho {

    private Map<Produto, Integer> quantidadePorProduto;

    public Carrinho(){
        quantidadePorProduto = new HashMap<Produto,Integer>();
    }
    public void adicionar(Produto produto, int quantidade) throws QuantidadeInvalidaException {
        if(quantidade < 1){
            throw new QuantidadeInvalidaException("Quantidade inválida: " + quantidade);
        }
        quantidadePorProduto.merge(produto, quantidade, Integer::sum);
    }

    public BigDecimal getSubtotal() {
        BigDecimal total = BigDecimal.ZERO;
        for (Entry<Produto, Integer> entrada : quantidadePorProduto.entrySet()) {
            Produto produto = entrada.getKey();
            Integer quantidade = entrada.getValue();
            BigDecimal valorInteiroBigDecimal = BigDecimal.valueOf(quantidade);
            BigDecimal linha = produto.getPrecoUnitario().multiply(valorInteiroBigDecimal);
            total = total.add(linha);
        }
        return UtilDinheiro.arredondar2(total);
    }

    public BigDecimal getTotalCom(PoliticaDesconto politica) {
        BigDecimal subtotal = getSubtotal();
        BigDecimal total = politica.aplicar(subtotal);
        if (total == null) total = BigDecimal.ZERO;
        if (total.compareTo(BigDecimal.ZERO) < 0) {
            total = BigDecimal.ZERO;
        }
        return UtilDinheiro.arredondar2(total);
    }

    public int getTotalItens() {
        return quantidadePorProduto.values().stream().mapToInt(Integer::intValue).sum();
    }
}
