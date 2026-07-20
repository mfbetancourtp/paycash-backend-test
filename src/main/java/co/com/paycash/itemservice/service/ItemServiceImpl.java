package co.com.paycash.itemservice.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import co.com.paycash.itemservice.dao.ItemRepository;
import co.com.paycash.itemservice.model.Item;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ItemServiceImpl implements ItemService {

    private final ItemRepository itemRepository;

    @Override
    public Page<String> getTitles(Double rating, Pageable pageable) {
        return itemRepository.findItemsWithAverageRatingLowerThan(rating, pageable)
                .map(Item::getTitle);
    }
}
