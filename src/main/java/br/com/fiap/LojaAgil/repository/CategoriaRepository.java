package br.com.fiap.LojaAgil.repository;

import br.com.fiap.LojaAgil.entity.Categoria;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

    Optional<Categoria> findByNomeIgnoreCase(String nome);

    Optional<Categoria> findByNomeIgnoreCaseAndIdNot(String nome, Long id);

    Page<Categoria> findAll(Pageable pageable);

    // Busca por nome (para filtros)
    @Query("SELECT c FROM Categoria c WHERE LOWER(c.nome) LIKE LOWER(CONCAT('%', :nome, '%'))")
    Page<Categoria> findByNomeContainingIgnoreCase(String nome, Pageable pageable);
}
