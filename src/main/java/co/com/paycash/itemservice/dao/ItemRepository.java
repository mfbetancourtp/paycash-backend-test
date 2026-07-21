package co.com.paycash.itemservice.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import co.com.paycash.itemservice.dto.ItemSummary;
import co.com.paycash.itemservice.model.Item;

public interface ItemRepository extends JpaRepository<Item, Long> {

    // Subconsulta correlacionada en una sola query (un solo viaje a la BD).
    // COALESCE(..., 0) hace que los items sin reviews cuenten con rating 0,
    // en vez de quedar excluidos por el AVG (que devolvería NULL).
    @Query("""
            SELECT i FROM Item i
            WHERE COALESCE((SELECT AVG(r.rating) FROM Review r WHERE r.item = i), 0) <= :rating
            """)
    Page<Item> findItemsWithAverageRatingLowerThan(@Param("rating") Double rating, Pageable pageable);

    // LEFT JOIN + GROUP BY para traer el promedio de reviews de cada item en una
    // sola query, en lugar de N+1 consultas por item (COALESCE cubre el caso sin reviews).
    @Query("""
            SELECT new co.com.paycash.itemservice.dto.ItemSummary(
                i.id, i.title, i.description, COALESCE(AVG(r.rating), 0))
            FROM Item i LEFT JOIN i.reviews r
            GROUP BY i.id, i.title, i.description
            """)
    Page<ItemSummary> findAllItemSummaries(Pageable pageable);

    // countQuery separado porque Spring Data no puede derivar el conteo de paginación
    // a partir de una proyección con GROUP BY + HAVING; se usa la subconsulta
    // correlacionada equivalente para que el total de páginas sea correcto.
    @Query(value = """
            SELECT new co.com.paycash.itemservice.dto.ItemSummary(
                i.id, i.title, i.description, COALESCE(AVG(r.rating), 0))
            FROM Item i LEFT JOIN i.reviews r
            GROUP BY i.id, i.title, i.description
            HAVING COALESCE(AVG(r.rating), 0) >= :minRating
            ORDER BY COALESCE(AVG(r.rating), 0) DESC
            """,
            countQuery = """
            SELECT COUNT(i) FROM Item i
            WHERE COALESCE((SELECT AVG(r.rating) FROM Review r WHERE r.item = i), 0) >= :minRating
            """)
    Page<ItemSummary> findTopRatedItems(@Param("minRating") Double minRating, Pageable pageable);

    @Query("SELECT COALESCE(AVG(r.rating), 0) FROM Review r WHERE r.item.id = :itemId")
    Double findAverageRatingByItemId(@Param("itemId") Long itemId);
}
