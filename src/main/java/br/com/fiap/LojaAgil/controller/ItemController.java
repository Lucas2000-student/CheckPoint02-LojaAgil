package br.com.fiap.LojaAgil.controller;

import br.com.fiap.LojaAgil.dto.ItemDTO;
import br.com.fiap.LojaAgil.dto.ItemRequestDTO;
import br.com.fiap.LojaAgil.service.ItemService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/itens")
public class ItemController {

    private final ItemService itemService;

    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    @PostMapping
    public ResponseEntity<ItemDTO> criarItem(@Valid @RequestBody ItemRequestDTO request) {
        ItemDTO item = itemService.criarItem(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(item);
    }

    @GetMapping
    public ResponseEntity<Page<ItemDTO>> listarItens(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "nome") String sort,
            @RequestParam(defaultValue = "asc") String direction,
            @RequestParam(required = false) String nome,
            @RequestParam(required = false) Long categoriaId) {

        Sort.Direction sortDirection = direction.equalsIgnoreCase("desc") ?
                Sort.Direction.DESC : Sort.Direction.ASC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortDirection, sort));

        Page<ItemDTO> itens = itemService.listarItens(nome, categoriaId, pageable);
        return ResponseEntity.ok(itens);
    }
}
