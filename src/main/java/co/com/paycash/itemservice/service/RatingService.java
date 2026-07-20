package co.com.paycash.itemservice.service;

public interface RatingService {

    Double rateItem(Long itemId, String externalUserId, Double rating);
}
