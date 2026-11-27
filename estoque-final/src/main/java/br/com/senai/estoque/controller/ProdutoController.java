package br.com.senai.estoque.controller;

import br.com.senai.estoque.model.Produto;
import br.com.senai.estoque.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Controller
public class ProdutoController {

    @Autowired
    private ProdutoRepository repository;

    @GetMapping("/")
    public String listarProdutos(@RequestParam(required = false) String nome,
                                 @RequestParam(required = false) String categoria,
                                 @RequestParam(required = false) Boolean baixo,
                                 Model model) {
        List<Produto> todos = repository.findAll();
        List<Produto> produtos = todos.stream()
                .filter(p -> nome == null || nome.isBlank() ||
                        p.getNome().toLowerCase().contains(nome.trim().toLowerCase()))
                .filter(p -> categoria == null || categoria.isBlank() ||
                        (p.getCategoria() != null && p.getCategoria().equalsIgnoreCase(categoria.trim())))
                .filter(p -> baixo == null || !baixo || p.estoqueBaixo())
                .sorted(Comparator.comparing(Produto::getId).reversed())
                .collect(Collectors.toList());

        long totalUnidades = todos.stream().mapToLong(Produto::getQuantidade).sum();
        double valorTotal = todos.stream().mapToDouble(Produto::calcularValorTotalEstoque).sum();
        long produtosBaixo = todos.stream().filter(Produto::estoqueBaixo).count();
        long categorias = todos.stream()
                .map(Produto::getCategoria)
                .filter(c -> c != null && !c.isBlank())
                .map(String::trim)
                .map(String::toLowerCase)
                .distinct()
                .count();

        model.addAttribute("produtos", produtos);
        model.addAttribute("novoProduto", new Produto());
        model.addAttribute("categorias", todos.stream()
                .map(Produto::getCategoria)
                .filter(c -> c != null && !c.isBlank())
                .map(String::trim)
                .distinct()
                .sorted(String.CASE_INSENSITIVE_ORDER)
                .collect(Collectors.toList()));
        model.addAttribute("totalProdutos", todos.size());
        model.addAttribute("totalUnidades", totalUnidades);
        model.addAttribute("valorTotal", valorTotal);
        model.addAttribute("produtosBaixo", produtosBaixo);
        model.addAttribute("totalCategorias", categorias);
        model.addAttribute("filtroNome", nome == null ? "" : nome);
        model.addAttribute("filtroCategoria", categoria == null ? "" : categoria);
        model.addAttribute("filtroBaixo", baixo != null && baixo);

        return "index";
    }

    @PostMapping("/salvar")
    public String salvarProduto(@ModelAttribute Produto produto) {
        repository.save(produto);
        return "redirect:/";
    }

    @GetMapping("/editar/{id}")
    public String editarProduto(@PathVariable Long id, Model model) {
        Produto produto = repository.findById(id).orElse(null);
        if (produto == null) {
            return "redirect:/";
        }
        model.addAttribute("produto", produto);
        return "editar";
    }

    @PostMapping("/atualizar")
    public String atualizarProduto(@ModelAttribute Produto produto) {
        repository.save(produto);
        return "redirect:/";
    }

    @GetMapping("/adicionar/{id}")
    public String adicionarUnidade(@PathVariable Long id) {
        Produto p = repository.findById(id).orElse(null);
        if (p != null) {
            p.adicionarEstoque(1);
            repository.save(p);
        }
        return "redirect:/";
    }

    @GetMapping("/remover/{id}")
    public String removerUnidade(@PathVariable Long id) {
        Produto p = repository.findById(id).orElse(null);
        if (p != null) {
            p.removerEstoque(1);
            repository.save(p);
        }
        return "redirect:/";
    }

    @GetMapping("/excluir/{id}")
    public String excluirProduto(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/";
    }
}
