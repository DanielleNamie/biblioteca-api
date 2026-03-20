package com.facens.biblioteca_api.controller;

import com.facens.biblioteca_api.model.Livro;
import com.facens.biblioteca_api.service.LivroService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/livros")
public class LivroController {
    
    private final LivroService service;

    public LivroController(LivroService service) {
        this.service = service;
    }
    
    @GetMapping("/teste")
    public String teste() {
        return "API funcionando!";
    }

    @GetMapping
    public List<Livro> listar() {
        return service.listaTodos();
    }

    @GetMapping("/{id}")
    public Livro buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public Livro criar(@RequestBody Livro livro) {
        return service.salvar(livro);
    }

    @PutMapping("/{id}")
    public Livro atualizar(@PathVariable Long id, @RequestBody Livro dados) {
        return service.atualizar(id, dados);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }

    @PutMapping("/{id}/emprestar")
    public Livro emprestar(@PathVariable Long id) {
        return service.emprestar(id);
    }

    @PutMapping("/{id}/devolver")
    public Livro devolver(@PathVariable Long id) {
        return service.devolver(id);
    }

}

