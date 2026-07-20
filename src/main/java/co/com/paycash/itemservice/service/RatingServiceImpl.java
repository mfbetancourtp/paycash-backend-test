package co.com.paycash.itemservice.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import co.com.paycash.itemservice.dao.ItemRepository;
import co.com.paycash.itemservice.dao.ReviewRepository;
import co.com.paycash.itemservice.dao.UserRepository;
import co.com.paycash.itemservice.exception.ItemNotFoundException;
import co.com.paycash.itemservice.model.Item;
import co.com.paycash.itemservice.model.Review;
import co.com.paycash.itemservice.model.User;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RatingServiceImpl implements RatingService {

    private final ItemRepository itemRepository;
    private final ReviewRepository reviewRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public Double rateItem(Long itemId, String externalUserId, Double rating) {
        Item item = itemRepository.findById(itemId)
                .orElseThrow(() -> new ItemNotFoundException(itemId));

        User user = userRepository.findByExternalId(externalUserId)
                .orElseGet(() -> userRepository.save(User.builder().externalId(externalUserId).build()));

        Review review = reviewRepository.findByItem_IdAndUser_Id(item.getId(), user.getId())
                .orElseGet(() -> Review.builder().item(item).user(user).build());
        review.setRating(rating);
        reviewRepository.save(review);

        return itemRepository.findAverageRatingByItemId(itemId);
    }
}
