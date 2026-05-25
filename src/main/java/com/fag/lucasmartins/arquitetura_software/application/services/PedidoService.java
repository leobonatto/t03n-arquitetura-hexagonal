package com.fag.lucasmartins.arquitetura_software.application.services;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fag.lucasmartins.arquitetura_software.application.ports.in.service.PedidoServicePort;
import com.fag.lucasmartins.arquitetura_software.application.ports.out.persistence.PedidoRepositoryPort;
import com.fag.lucasmartins.arquitetura_software.application.ports.out.persistence.PessoaRepositoryPort;
import com.fag.lucasmartins.arquitetura_software.application.ports.out.persistence.ProdutoRepositoryPort;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PedidoBO;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PedidoProdutoBO;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PessoaBO;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.ProdutoBO;
import com.fag.lucasmartins.arquitetura_software.core.domain.exceptions.DomainException;

@Service
public class PedidoService implements PedidoServicePort {

    private static final Logger log = LoggerFactory.getLogger(PedidoService.class);

    private final PedidoRepositoryPort pedidoRepositoryPort;

    private final PessoaRepositoryPort pessoaRepositoryPort;

    private final ProdutoRepositoryPort produtoRepositoryPort;

    public PedidoService(PedidoRepositoryPort pedidoRepositoryPort, PessoaRepositoryPort pessoaRepositoryPort, ProdutoRepositoryPort produtoRepositoryPort) {
        this.pedidoRepositoryPort = pedidoRepositoryPort;
        this.pessoaRepositoryPort = pessoaRepositoryPort;
        this.produtoRepositoryPort = produtoRepositoryPort;
    }

    @Override
    @Transactional
    public PedidoBO criarPedido(PedidoBO pedidoBO) {
        pedidoBO.validarCamposObrigatorios();

        final PessoaBO pessoaBO = pessoaRepositoryPort.encontrarPorId(pedidoBO.getPessoa().getId());
        pedidoBO.setPessoa(pessoaBO);
        verificarProdutos(pedidoBO);

        pedidoBO.normalizarCep();
        pedidoBO.validarCep();
        pedidoBO.calcularValorTotal();

        return pedidoRepositoryPort.salvar(pedidoBO);
    }

    private void verificarProdutos(PedidoBO pedidoBO) {
        final List<Integer> listaIdsProduto = pedidoBO.getItens().stream()
                .map(PedidoProdutoBO::getProduto)
                .map(ProdutoBO::getId)
                .collect(Collectors.toList());

        final List<ProdutoBO> produtosEncontrados = produtoRepositoryPort.encontrarPorIds(listaIdsProduto);
        final Map<Integer, ProdutoBO> mapaDeProdutos = produtosEncontrados.stream()
                .collect(Collectors.toMap(ProdutoBO::getId, produto -> produto));
        pedidoBO.getItens()
                .forEach(pedidoProdutoBO -> prepararProdutos(pedidoProdutoBO, mapaDeProdutos));

        produtoRepositoryPort.salvarTodos(produtosEncontrados);
    }

    private static void prepararProdutos(PedidoProdutoBO pedidoProdutoBO, Map<Integer, ProdutoBO> mapaDeProdutos) {
        pedidoProdutoBO.validar();
        final Integer produtoId = pedidoProdutoBO.getProduto().getId();
        final ProdutoBO produtoBO = mapaDeProdutos.get(produtoId);
        if (produtoBO == null) {
            throw new DomainException("Produto com ID " + produtoId + " não foi encontrado no catálogo.");
        }
        produtoBO.validarEstoqueDisponivel(pedidoProdutoBO.getQuantidade());
        produtoBO.diminuirEstoque(pedidoProdutoBO.getQuantidade());

        pedidoProdutoBO.setProduto(produtoBO);
        pedidoProdutoBO.calcularSubtotal();
    }

    @Override
    public void process(Object dto) {
        // Método mantido para compatibilidade, mas não é mais utilizado
        // A lógica de processamento de mensagens SQS está em SqsPedidoAdapter
        log.warn("Método process() chamado com DTO genérico - considere usar criarPedido() diretamente");
    }

}
