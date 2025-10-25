package br.com.fiap.LojaAgil.controller;

import br.com.fiap.LojaAgil.dto.CategoriaDTO;
import br.com.fiap.LojaAgil.dto.CategoriaRequestDTO;
import br.com.fiap.LojaAgil.service.CategoriaService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @PostMapping
    public ResponseEntity<CategoriaDTO> criarCategoria(@Valid @RequestBody CategoriaRequestDTO request) {
        CategoriaDTO categoria = categoriaService.criarCategoria(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(categoria);
    }

    @GetMapping
    public ResponseEntity<Page<CategoriaDTO>> listarCategorias(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "nome") String sort,
            @RequestParam(defaultValue = "asc") String direction,
            @RequestParam(required = false) String nome) {

        Sort.Direction sortDirection = direction.equalsIgnoreCase("desc") ?
                Sort.Direction.DESC : Sort.Direction.ASC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortDirection, sort));

        Page<CategoriaDTO> categorias;
        if (nome != null && !nome.trim().isEmpty()) {
            categorias = categoriaService.buscarCategoriasPorNome(nome, pageable);
        } else {
            categorias = categoriaService.listarCategorias(pageable);
        }

        return ResponseEntity.ok(categorias);
    }
}