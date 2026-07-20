package co.com.paycash.itemservice.dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import co.com.paycash.itemservice.model.Review;

public interface ReviewRepository extends JpaRepository<Review, Long> {

    Optional<Review> findByItem_IdAndUser_Id(Long itemId, Long userId);
}
