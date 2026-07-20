package co.com.paycash.itemservice.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import co.com.paycash.itemservice.dto.ItemSummary;
import co.com.paycash.itemservice.model.Item;

public interface ItemRepository extends JpaRepository<Item, Long> {

    @Query("""
            SELECT i FROM Item i
            WHERE COALESCE((SELECT AVG(r.rating) FROM Review r WHERE r.item = i), 0) <= :rating
            """)
    Page<Item> findItemsWithAverageRatingLowerThan(@Param("rating") Double rating, Pageable pageable);

    @Query("""
            SELECT new co.com.paycash.itemservice.dto.ItemSummary(
                i.id, i.title, i.description, COALESCE(AVG(r.rating), 0))
            FROM Item i LEFT JOIN i.reviews r
            GROUP BY i.id, i.title, i.description
            """)
    Page<ItemSummary> findAllItemSummaries(Pageable pageable);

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
