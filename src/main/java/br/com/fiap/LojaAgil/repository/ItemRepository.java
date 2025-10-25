package br.com.fiap.LojaAgil.repository;

import br.com.fiap.LojaAgil.entity.Item;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {

    // Filtro por texto no nome (case insensitive) e por categoria
    @Query("SELECT i FROM Item i WHERE " +
            "(:nome IS NULL OR LOWER(i.nome) LIKE LOWER(CONCAT('%', :nome, '%'))) AND " +
            "(:categoriaId IS NULL OR i.categoria.id = :categoriaId)")
    Page<Item> findByFilters(
            @Param("nome") String nome,
            @Param("categoriaId") Long categoriaId,
            Pageable pageable
    );

    boolean existsByNomeIgnoreCaseAndCategoriaId(String nome, Long categoriaId);
}
