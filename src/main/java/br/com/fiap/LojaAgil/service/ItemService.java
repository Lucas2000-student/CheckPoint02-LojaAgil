package br.com.fiap.LojaAgil.service;

import br.com.fiap.LojaAgil.dto.CategoriaDTO;
import br.com.fiap.LojaAgil.dto.ItemDTO;
import br.com.fiap.LojaAgil.dto.ItemRequestDTO;
import br.com.fiap.LojaAgil.entity.Categoria;
import br.com.fiap.LojaAgil.entity.Item;
import br.com.fiap.LojaAgil.repository.ItemRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;

@Service
public class ItemService {

    private final ItemRepository itemRepository;
    private final CategoriaService categoriaService;

    public ItemService(ItemRepository itemRepository, CategoriaService categoriaService) {
        this.itemRepository = itemRepository;
        this.categoriaService = categoriaService;
    }

    public ItemDTO criarItem(ItemRequestDTO request) {
        // Valida se a categoria existe
        Categoria categoria = categoriaService.buscarPorId(request.getCategoriaId());

        // Valida se já existe item com o mesmo nome na mesma categoria
        if (itemRepository.existsByNomeIgnoreCaseAndCategoriaId(request.getNome(), request.getCategoriaId())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Já existe um item com o nome '" + request.getNome() + "' na categoria '" + categoria.getNome() + "'"
            );
        }

        // Valida valor unitário
        if (request.getValorUnitario().compareTo(BigDecimal.ZERO) < 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Valor unitário não pode ser negativo"
            );
        }

        // Cria e salva o item
        Item item = new Item(
                request.getNome(),
                request.getDescricao(),
                request.getValorUnitario(),
                request.getQuantidadeEstoque(),
                request.getUnidadeMedida(),
                categoria
        );

        Item saved = itemRepository.save(item);
        return toDTO(saved);
    }

    public Page<ItemDTO> listarItens(String nome, Long categoriaId, Pageable pageable) {
        Page<Item> itens = itemRepository.findByFilters(nome, categoriaId, pageable);
        return itens.map(this::toDTO);
    }

    private ItemDTO toDTO(Item item) {
        return new ItemDTO(
                item.getId(),
                item.getNome(),
                item.getDescricao(),
                item.getValorUnitario(),
                item.getQuantidadeEstoque(),
                item.getUnidadeMedida(),
                new CategoriaDTO(
                        item.getCategoria().getId(),
                        item.getCategoria().getNome(),
                        item.getCategoria().getDescricao(),
                        item.getCategoria().getDataCriacao()
                ),
                item.getDataCriacao()
        );
    }
}
