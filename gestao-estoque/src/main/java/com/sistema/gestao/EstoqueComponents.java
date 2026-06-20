package com.sistema.gestao;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

// ==========================================
// 1. MODELO (Entidade do Banco de Dados)
// ==========================================
@Entity
class ItemEstoque {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private int quantidadeAtual;
    private int quantidadeMinima;
    private boolean solicitacaoCompraAtiva;

    public ItemEstoque() {}

    // Regra de negócio automatizada para Sistemas Distribuídos
    public void verificarNivelEstoque() {
        this.solicitacaoCompraAtiva = this.quantidadeAtual <= this.quantidadeMinima;
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public int getQuantidadeAtual() { return quantidadeAtual; }
    public void setQuantidadeAtual(int quantidadeAtual) { this.quantidadeAtual = quantidadeAtual; }
    public int getQuantidadeMinima() { return quantidadeMinima; }
    public void setQuantidadeMinima(int quantityMinima) { this.quantidadeMinima = quantityMinima; }
    public boolean isSolicitacaoCompraAtiva() { return solicitacaoCompraAtiva; }
    public void setSolicitacaoCompraAtiva(boolean solicitacaoCompraAtiva) { this.solicitacaoCompraAtiva = solicitacaoCompraAtiva; }
}

// ==========================================
// 2. REPOSITORY (Persistência)
// ==========================================
@Repository
interface EstoqueRepository extends JpaRepository<ItemEstoque, Long> {
}

// ==========================================
// 3. CONTROLLER (A API HTTP / Middleware)
// ==========================================
@RestController
@RequestMapping("/api/estoque")
class EstoqueController {

    @Autowired
    private EstoqueRepository repository;

    // Endpoint para atualizar ou inserir item (POST)
    @PostMapping
    public ItemEstoque atualizarEstoque(@RequestBody ItemEstoque item) {
        item.verificarNivelEstoque(); // Roda a lógica de compra automática
        return repository.save(item);
    }

    // Endpoint para listar a situação do estoque (GET)
    @GetMapping
    public List<ItemEstoque> listarEstoque() {
        return repository.findAll();
    }
}