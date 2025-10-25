package br.com.fiap.LojaAgil.service;

import br.com.fiap.LojaAgil.dto.CategoriaDTO;
import br.com.fiap.LojaAgil.dto.CategoriaRequestDTO;
import br.com.fiap.LojaAgil.entity.Categoria;
import br.com.fiap.LojaAgil.repository.CategoriaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public CategoriaDTO criarCategoria(CategoriaRequestDTO request) {
        categoriaRepository.findByNomeIgnoreCase(request.getNome())
                .ifPresent(c -> {
                    throw new ResponseStatusException(
                            HttpStatus.CONFLICT,
                            "Já existe uma categoria com o nome: " + request.getNome()
                    );
                });
        Categoria categoria = new Categoria(request.getNome(), request.getDescricao());
        Categoria saved = categoriaRepository.save(categoria);

        return toDTO(saved);
    }

    public Page<CategoriaDTO> listarCategorias(Pageable pageable) {
        return categoriaRepository.findAll(pageable)
                .map(this::toDTO);
    }

    public Page<CategoriaDTO> buscarCategoriasPorNome(String nome, Pageable pageable) {
        return categoriaRepository.findByNomeContainingIgnoreCase(nome, pageable)
                .map(this::toDTO);
    }

    public Categoria buscarPorId(Long id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Categoria não encontrada com ID: " + id
                ));
    }

    private CategoriaDTO toDTO(Categoria categoria) {
        return new CategoriaDTO(
                categoria.getId(),
                categoria.getNome(),
                categoria.getDescricao(),
                categoria.getDataCriacao()
        );
    }
}
