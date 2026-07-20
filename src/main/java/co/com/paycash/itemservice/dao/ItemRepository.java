package co.com.paycash.itemservice.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import co.com.paycash.itemservice.model.Item;

public interface ItemRepository extends JpaRepository<Item, Long> {

    @Query("""
            SELECT i FROM Item i
            WHERE COALESCE((SELECT AVG(r.rating) FROM Review r WHERE r.item = i), 0) < :rating
            """)
    Page<Item> findItemsWithAverageRatingLowerThan(@Param("rating") Double rating, Pageable pageable);
}
